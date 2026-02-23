package client;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;

/**
 * Represents a client that connects to a server and communicates by sending and receiving messages.
 * This class is responsible for establishing a socket connection to a given host and port,
 * sending a specified message to the server, and receiving the server's response.
 */
public class Client {
    public void run(String host, int port, String message) {
        try (Socket socket = new Socket(InetAddress.getByName(host), port);
             DataInputStream input = new DataInputStream(socket.getInputStream());
             DataOutputStream output = new DataOutputStream(socket.getOutputStream())) {
            System.out.println("Client started!");

            output.writeUTF(message);
            System.out.println("Sent: " + message);
            System.out.println("Received: " + input.readUTF());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
