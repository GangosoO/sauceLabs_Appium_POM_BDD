package reader;

import com.fasterxml.jackson.databind.ObjectMapper;
import modelos.User;

import java.io.IOException;
import java.io.InputStream;

public class JsonReader {
    private final static String userPath = "data/user.json"; // relativo a resources

    public static User leerUsuarioJson() {
        final var objectMapper = new ObjectMapper();

        try (InputStream input = JsonReader.class.getClassLoader().getResourceAsStream(userPath)) {
            if (input == null) {
                throw new RuntimeException("No se encontró el archivo en resources: " + userPath);
            }
            return objectMapper.readValue(input, User.class);
        } catch (IOException e) {
            throw new RuntimeException("Error leyendo JSON: " + userPath, e);
        }
    }
}
