package common;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {
    private static ConfigManager instance;
    private static final Properties properties = new Properties();

    private ConfigManager() throws IOException {
        FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
        properties.load(fis);
    }

    public static ConfigManager getInstance() throws IOException {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
