package framework;

import java.io.InputStream;
import java.util.Properties;

/** Reads config.properties. A -Dkey=value on the command line overrides the file. */
public class ConfigReader {

    private static final Properties props = new Properties();

    static {
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in != null) props.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Could not load config.properties", e);
        }
    }

    public static String get(String key) {
        String override = System.getProperty(key);
        // Maven passes an empty string when -Dkey isn't supplied, so ignore blanks
        if (override != null && !override.isBlank() && !override.startsWith("${")) return override;
        return props.getProperty(key);
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
