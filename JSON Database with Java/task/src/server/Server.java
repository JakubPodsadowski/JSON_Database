package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * The Server class is responsible for managing client-server communication.
 * It listens on a specified port, accepts client connections, and delegates
 * tasks to a thread pool for concurrent handling of client requests. The server
 * interacts with a database to perform operations as requested by clients.
 */
public class Server {
    public final int port;
    private Database database;
    private ServerSocket serverSocket;
    private ExecutorService executorService;

    public Server(int port, String databasePath) throws IOException {
        this.port = port;
        this.database = new Database(databasePath);
        this.serverSocket = new ServerSocket(port);
        executorService = Executors.newFixedThreadPool(5);
    }

    public void run() {
        System.out.println("Server started!");
        try {
            while(true) {
                executorService.submit(new ClientSession(serverSocket.accept(), database));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void stop() throws IOException {
        try {
            serverSocket.close();
        } finally {
            executorService.shutdown();
        }
    }
}
