
package ua.hotel.storage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class AppConfig {

    private final Properties properties = new Properties();

    public AppConfig() throws IOException {
        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("app.properties")) {

            if (input == null) {
                throw new IOException("Файл app.properties не знайдено");
            }

            properties.load(input);
        }
    }

    public String getGuestsFile() {
        return getRequiredProperty("data.guests.file");
    }

    public String getRoomsFile() {
        return getRequiredProperty("data.rooms.file");
    }

    public String getBrokenFile() {
        return getRequiredProperty("data.broken.file");
    }

    private String getRequiredProperty(String key) {
        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Не вказано налаштування: " + key
            );
        }

        return value.trim();
    }
}
