package client;

import com.beust.jcommander.JCommander;
import JCommander.Args;

public class Main {
    /**
     * The main method serves as the entry point for the application.
     * It parses the command line arguments, initializes configurations,
     * and establishes a connection to the server for communication.
     *
     * @param args the command line arguments provided to the program.
     *             These arguments are parsed to extract parameters for executing the client request,
     *             such as request type, key-value pairs, or file name for input data.
     */
    public static void main(String[] args) {
        int port = 8888;

        Args arguments = new Args();
        JCommander jCommander = JCommander.newBuilder()
                .addObject(arguments)
                .build();
        jCommander.parse(args);

        new Client().run("localhost", port, arguments.toString());
    }
}