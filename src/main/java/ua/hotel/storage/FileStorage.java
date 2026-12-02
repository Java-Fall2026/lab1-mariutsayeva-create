
package ua.hotel.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import ua.hotel.DataFormat;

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

        this.jsonMapper = new ObjectMapper();
        this.jsonMapper.registerModule(new JavaTimeModule());

        this.yamlMapper = new ObjectMapper(new YAMLFactory());
        this.yamlMapper.registerModule(new JavaTimeModule());
    }

    public List<T> load(String filePath, DataFormat format)
            throws IOException {

        ObjectMapper mapper = getMapper(format);

        if (!Files.exists(Path.of(filePath))) {
            throw new IOException("Файл не знайдено: " + filePath);
        }

        return mapper.readValue(
                Path.of(filePath).toFile(),
                mapper.getTypeFactory()
                        .constructCollectionType(List.class, type)
        );
    }

    public void save(List<T> data, String filePath, DataFormat format)
            throws IOException {

        ObjectMapper mapper = getMapper(format);

        Path path = Path.of(filePath);
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(path.toFile(), data);
    }

    private ObjectMapper getMapper(DataFormat format) {
        return format == DataFormat.JSON ? jsonMapper : yamlMapper;
    }
}
