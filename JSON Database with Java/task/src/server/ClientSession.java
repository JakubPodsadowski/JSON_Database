package server;

import com.google.gson.JsonObject;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

/**
 * Represents a client session in a server-client architecture.
 * Handles communication with a client through a socket and processes
 * requests for database operations.
 *
 * Implements the Runnable interface, enabling execution within a thread.
 */
public class ClientSession implements Runnable {
    private final Socket socket;
    private final Database database;

    public ClientSession(Socket socket, Database database) {
        this.socket = socket;
        this.database = database;
    }

    @Override
    public void run() {
        try (DataInputStream input = new DataInputStream(socket.getInputStream());
             DataOutputStream output = new DataOutputStream(socket.getOutputStream())) {

            String request = input.readUTF();
            System.out.println("Received: " + request);
            if(request.contains("exit")) {
                JsonObject response = new JsonObject();
                response.addProperty("response", "OK");
                System.out.println("Sent: " + response);
                Main.server.stop();
                return;
            }
            JsonObject response = database.handleOperation(request);
            output.writeUTF(response.toString());
            System.out.println("Sent: " + response);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
