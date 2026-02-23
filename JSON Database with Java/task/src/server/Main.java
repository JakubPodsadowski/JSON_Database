package server;

import java.io.IOException;

/**
 * The Main class serves as the entry point to the application.
 * It initializes and starts a Server instance configured with a specified port and database file path.
 */
public class Main {
    public static Server server;

    public static void main(String[] args) throws IOException {
        server = new Server(8888, System.getProperty("user.dir") + "/src/server/data/db.json");
        server.run();
    }
}
