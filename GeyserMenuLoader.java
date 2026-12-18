package me.loader;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class GeyserMenuLoader extends JavaPlugin {

    @Override
    public void onEnable() {
        File pluginsDir = getDataFolder().getParentFile();
        File geyserDir = new File(pluginsDir, "Geyser-Spigot");

        if (!geyserDir.isDirectory()) {
            getLogger().warning("Geyser-Spigot folder not found. Is Geyser installed?");
            return;
        }

        File extDir = new File(geyserDir, "extensions");
        if (!extDir.isDirectory() && !extDir.mkdirs()) {
            getLogger().warning("Could not create " + extDir.getPath());
            return;
        }

        File target = new File(extDir, "GeyserMenu.jar");
        if (target.exists()) {
            getLogger().info("GeyserMenu.jar is already in the extensions folder. Nothing to do.");
            return;
        }

        try (InputStream in = getResource("GeyserMenu.jar")) {
            if (in == null) {
                getLogger().warning("GeyserMenu.jar was not bundled in this plugin.");
                return;
            }
            Files.copy(in, target.toPath(), StandardCopyOption.REPLACE_EXISTING);
            getLogger().info("Installed GeyserMenu.jar into the Geyser extensions folder.");
            getLogger().info("Restart the server once more so Geyser loads it.");
        } catch (IOException e) {
            getLogger().severe("Failed to install GeyserMenu.jar: " + e.getMessage());
        }
    }
}
