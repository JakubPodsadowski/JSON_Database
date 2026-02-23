package server;

import com.google.gson.*;

import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import static server.DatabaseUtils.*;

/**
 * The Database class provides a thread-safe mechanism for interacting with a JSON-based key-value
 * store. It supports operations such as setting, getting, and deleting keys, as well as handling
 * specific JSON-based operation messages.
 *
 * All operations are synchronized using read-write locks to ensure thread-safe access and modification
 * of the underlying database.
 */
public class Database {
    private final Path DB_PATH;
    private final JsonObject db;

    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock(true);
    private final ReentrantReadWriteLock.ReadLock read = lock.readLock();
    private final ReentrantReadWriteLock.WriteLock write = lock.writeLock();

    public Database(String dbPath) throws IOException {
        this.DB_PATH = Path.of(dbPath);
        createDatabase(DB_PATH);
        this.db = readDatabase(DB_PATH).getAsJsonObject();
    }

    private JsonArray normalizeKey(JsonElement key) {
        if (key.isJsonArray()) {
            return key.getAsJsonArray();
        }
        JsonArray array = new JsonArray();
        array.add(key);
        return array;
    }

    public JsonObject set(JsonElement keyElement, JsonElement value) throws IOException {
        JsonObject response = new JsonObject();
        JsonArray keys = normalizeKey(keyElement);

        write.lock();
        try {
            JsonObject current = db;

            for (int i = 0; i < keys.size() - 1; i++) {
                String keyPart = keys.get(i).getAsString();

                if (!current.has(keyPart) || !current.get(keyPart).isJsonObject()) {
                    current.add(keyPart, new JsonObject());
                }
                current = current.getAsJsonObject(keyPart);
            }
            current.add(keys.get(keys.size() - 1).getAsString(), value);

            writeDatabase(db, DB_PATH);
            response.addProperty("response", "OK");
        } finally {
            write.unlock();
        }
        return response;
    }

    public JsonObject get(JsonElement keyElement) {
        JsonObject response = new JsonObject();
        JsonArray keys = normalizeKey(keyElement);

        read.lock();
        try {
            JsonElement current = db;

            for (int i = 0; i < keys.size(); i++) {
                String keyPart = keys.get(i).getAsString();
                if (current.isJsonObject() && current.getAsJsonObject().has(keyPart)) {
                    current = current.getAsJsonObject().get(keyPart);
                } else {
                    response.addProperty("response", "ERROR");
                    response.addProperty("reason", "No such key");
                    return response;
                }
            }
            response.addProperty("response", "OK");
            response.add("value", current);
        } finally {
            read.unlock();
        }
        return response;
    }

    public JsonObject delete(JsonElement keyElement) throws IOException {
        JsonObject response = new JsonObject();
        JsonArray keys = normalizeKey(keyElement);

        write.lock();
        try {
            JsonObject current = db;
            String targetKey = keys.get(keys.size() - 1).getAsString();

            for (int i = 0; i < keys.size() - 1; i++) {
                String keyPart = keys.get(i).getAsString();
                if (current.has(keyPart) && current.get(keyPart).isJsonObject()) {
                    current = current.getAsJsonObject(keyPart);
                } else {
                    response.addProperty("response", "ERROR");
                    response.addProperty("reason", "No such key");
                    return response;
                }
            }
            if (current.has(targetKey)) {
                current.remove(targetKey);
                writeDatabase(db, DB_PATH);
                response.addProperty("response", "OK");
            } else {
                response.addProperty("response", "ERROR");
                response.addProperty("reason", "No such key");
            }
        } finally {
            write.unlock();
        }
        return response;
    }

    public JsonObject handleOperation(String message) throws IOException {
        JsonObject jsonMessage = JsonParser.parseString(message).getAsJsonObject();
        String type = jsonMessage.get("type").getAsString();

        JsonElement key = jsonMessage.get("key");
        JsonElement value = jsonMessage.get("value");

        switch (type) {
            case "set" -> {
                return set(key, value);
            }
            case "get" -> {
                return get(key);
            }
            case "delete" -> {
                return delete(key);
            }
            default -> {
                JsonObject response = new JsonObject();
                response.addProperty("response", "ERROR");
                response.addProperty("reason", "Invalid JSON");
                return response;
            }
        }
    }
}
