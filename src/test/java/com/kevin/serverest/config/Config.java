package com.kevin.serverest.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) {
                PROPS.load(is);
            }
        } catch (IOException e) {
            throw new RuntimeException("Falha ao carregar config.properties", e);
        }
    }

    private static String get(String key) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) return sys;
        return PROPS.getProperty(key);
    }

    public static String baseUrl() { return get("baseUrl"); }
    public static String browser() { return get("browser"); }
    public static boolean headless() { return Boolean.parseBoolean(get("headless")); }
    public static int implicitWaitSeconds() { return Integer.parseInt(get("implicitWaitSeconds")); }
    public static int pageLoadTimeoutSeconds() { return Integer.parseInt(get("pageLoadTimeoutSeconds")); }
    public static int explicitWaitSeconds() { return Integer.parseInt(get("explicitWaitSeconds")); }
}