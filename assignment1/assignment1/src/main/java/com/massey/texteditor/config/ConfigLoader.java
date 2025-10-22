package com.massey.texteditor.config;

import org.yaml.snakeyaml.Yaml;
import java.io.InputStream;
import java.util.Map;

public class ConfigLoader {
    private static Map<String, Object> config;

    static {
        Yaml yaml = new Yaml();
        try (InputStream inputStream = ConfigLoader.class.getClassLoader().getResourceAsStream("config.yaml")) {
            config = yaml.load(inputStream);
        } catch (Exception e) {
            throw new RuntimeException("加载config.yaml失败！", e);
        }
    }

    public static Map<String, Object> getDefaultConfig() {
        return (Map<String, Object>) config.get("default");
    }

    public static String getFontName() {
        Map<String, Object> fontConfig = (Map<String, Object>) getDefaultConfig().get("font");
        return (String) fontConfig.get("name");
    }

    public static int getFontSize() {
        Map<String, Object> fontConfig = (Map<String, Object>) getDefaultConfig().get("font");
        return (int) fontConfig.get("size");
    }

    public static int getWindowWidth() {
        Map<String, Object> windowConfig = (Map<String, Object>) getDefaultConfig().get("window");
        return (int) windowConfig.get("width");
    }

    public static int getWindowHeight() {
        Map<String, Object> windowConfig = (Map<String, Object>) getDefaultConfig().get("window");
        return (int) windowConfig.get("height");
    }
}