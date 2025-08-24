package com.renan.game.eng.core;

import org.tinylog.Logger;

import java.io.InputStream;
import java.util.Properties;

public class Configuration {
    private static final int DEFAULT_UPS = 30;
    private static final String FILENAME = "eng.properties";
    private static Configuration instance;
    private int ups;
    private boolean vkValidate;
    private String physicalDeviceName;

    private Configuration() {
        Properties properties = new Properties();

        try {
            InputStream stream = Configuration.class.getResourceAsStream("/" + FILENAME);
            properties.load(stream);

            ups = Integer.parseInt(properties.getOrDefault("ups", DEFAULT_UPS).toString());
            vkValidate = Boolean.parseBoolean(properties.getOrDefault("vkValidate", Boolean.FALSE.toString()).toString());
        } catch (Exception e) {
            Logger.error("Could not read [{}] properties file", FILENAME, e);
        }
    }

    public static synchronized Configuration getInstance() {
        if (instance == null) {
            instance = new Configuration();
        }
        return instance;
    }

    public int getUps() {
        return ups;
    }

    public boolean getVkValidate() {
        return vkValidate;
    }

    public String getPhysicalDeviceName() {
        return physicalDeviceName;
    }
}
