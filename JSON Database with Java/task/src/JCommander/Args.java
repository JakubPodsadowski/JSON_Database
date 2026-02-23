package JCommander;

import com.beust.jcommander.Parameter;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Represents the command line arguments provided to the application.
 * This class is responsible for parsing and holding the values of command line parameters
 * such as request type, key, value, and file name.
 *
 * The {@code toString} method handles the generation of a JSON representation of the
 * arguments. If a file name is specified, it attempts to read and parse the content
 * of the file as a JSON object. If no file name is provided, it converts the arguments
 * directly into a JSON string.
 *
 * Fields:
 * - {@code type}: Specifies the type of the request.
 * - {@code key}: Represents the key to be used in the request.
 * - {@code value}: Represents the value associated with the key in the request.
 * - {@code fileName}: The name of the file from which additional data is parsed.
 */
public class Args {
    @Parameter(names = "-t", description = "Type of the request")
    private String type;

    @Parameter(names = "-k", description = "Key")
    private String key;

    @Parameter(names = "-v", description = "Value")
    private String value;

    @Parameter(names = "-in", description = "File name")
    private String fileName;

    @Override
    public String toString() {
        if (fileName != null) {
            try (Reader reader = Files.newBufferedReader(Path.of(System.getProperty("user.dir") + "/src/client/data/" + fileName))) {
                return JsonParser.parseReader(reader).getAsJsonObject().toString();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return new Gson().toJson(this);
    }
}
