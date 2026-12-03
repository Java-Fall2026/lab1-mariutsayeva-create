
package ua.hotel.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileStorage<T> {

    private final Class<T> type;
    private final ObjectMapper jsonMapper;
    private final ObjectMapper yamlMapper;

    public FileStorage(Class<T> type) {
        this.type = type;

        jsonMapper = new ObjectMapper();
        jsonMapper.registerModule(new JavaTimeModule());

        yamlMapper = new ObjectMapper(new YAMLFactory());
        yamlMapper.registerModule(new JavaTimeModule());
    }

    public List<T> load(Path file) throws IOException {
        ObjectMapper mapper = getMapper(file);

        return mapper.readValue(
                file.toFile(),
                mapper.getTypeFactory()
                        .constructCollectionType(List.class, type)
        );
    }

    public void save(Path file, List<T> items) throws IOException {
        ObjectMapper mapper = getMapper(file);

        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }

        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(file.toFile(), items);
    }

    private ObjectMapper getMapper(Path file) {
        String name = file.getFileName().toString().toLowerCase();

        if (name.endsWith(".json")) {
            return jsonMapper;
        }

        if (name.endsWith(".yaml") || name.endsWith(".yml")) {
            return yamlMapper;
        }

        throw new IllegalArgumentException(
                "Непідтримуваний формат файлу: " + name
        );
    }
}
