package com.yaru.tooltipscaler.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class TooltipConfigManager {

    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    private static final File CONFIG_FILE =
            new File("config/tooltip-scaler.json");

    public static TooltipConfig CONFIG = new TooltipConfig();


    public static void load() {

        if (!CONFIG_FILE.exists()) {
            save();
            return;
        }

        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            CONFIG = GSON.fromJson(reader, TooltipConfig.class);

            if (!CONFIG_FILE.exists()) {
                CONFIG = new TooltipConfig();
                CONFIG.scale = Math.max(0.1f, Math.min(CONFIG.scale, 3.0f));
                save();
                return;
            }
            CONFIG.scale = Math.max(0.1f, Math.min(CONFIG.scale, 3.0f));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void save() {

        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(CONFIG, writer);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}