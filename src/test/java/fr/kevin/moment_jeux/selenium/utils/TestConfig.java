package fr.kevin.moment_jeux.selenium.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public final class TestConfig {

    private static final String FILE = "application-test.properties";
    private static final Properties PROPERTIES = load();

    private TestConfig() {
    }

    public static String get(String key) {
        String value = find(key);
        if (value == null) {
            throw new IllegalStateException("Clé de configuration manquante : " + key
                    + " (ni dans " + FILE + ", ni en propriété système, ni en variable " + toEnvName(key) + ")");
        }
        return value;
    }

    public static String get(String key, String defaultValue) {
        String value = find(key);
        return value != null ? value : defaultValue;
    }

    private static String find(String key) {
        String value = System.getProperty(key);
        if (value == null) {
            value = System.getenv(toEnvName(key));
        }
        if (value == null) {
            value = PROPERTIES.getProperty(key);
        }
        return value;
    }

    private static String toEnvName(String key) {
        return key.replace('.', '_').replace('-', '_').toUpperCase();
    }

    private static Properties load() {
        Properties properties = new Properties();
        try (InputStream in = TestConfig.class.getClassLoader().getResourceAsStream(FILE)) {
            if (in == null) {
                throw new IllegalStateException(FILE + " introuvable dans le classpath de test");
            }
            properties.load(new InputStreamReader(in, StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new IllegalStateException("Impossible de lire " + FILE, e);
        }
        return properties;
    }

}
