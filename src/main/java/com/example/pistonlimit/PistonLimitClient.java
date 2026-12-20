package com.example.pistonlimit;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class PistonLimitClient implements ClientModInitializer {
    public static volatile int LIMIT = 256;

    @Override
    public void onInitializeClient() {
        Path file = FabricLoader.getInstance().getConfigDir().resolve("pistonlimit.properties");
        Properties p = new Properties();
        try {
            if (Files.exists(file)) {
                try (Reader r = Files.newBufferedReader(file)) { p.load(r); }
            } else {
                p.setProperty("limit", Integer.toString(LIMIT));
                try (Writer w = Files.newBufferedWriter(file)) { p.store(w, "Piston push limit (vanilla = 12)"); }
            }
            LIMIT = Math.max(12, Integer.parseInt(p.getProperty("limit", "256").trim()));
        } catch (IOException | NumberFormatException ignored) {}
    }
}
