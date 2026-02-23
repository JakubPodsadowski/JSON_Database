package server;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Utility class for managing database operations involving JSON files.
 * This class provides methods for reading from, writing to, and creating JSON-based databases
 * using file system paths.
 */
public class DatabaseUtils {
    public static JsonElement readDatabase(Path path) throws IOException {
        try (Reader reader = Files.newBufferedReader(path)) {
            return JsonParser.parseReader(reader);
        }
    }

    public static void writeDatabase(JsonObject db, Path path) throws IOException {
        try (Writer writer = Files.newBufferedWriter(path)) {
            new Gson().toJson(db, writer);
        }
    }

    public static void createDatabase(Path path) throws IOException {
        if (!Files.exists(path)) {
            Files.writeString(path, "{}");
        }
    }
}
