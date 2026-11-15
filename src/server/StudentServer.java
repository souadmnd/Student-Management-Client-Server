package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import repository.StudentRepository;

public class StudentServer {

    // Variables
    private final StudentRepository studentRepository = new StudentRepository();

    // Start server
    public void startServer() { 

        try (ServerSocket serverSocket = new ServerSocket(5000)) {

            while (true) {
                Socket clientSocket = serverSocket.accept();

                Thread thread = new Thread( new ClientHandler(clientSocket, studentRepository));
                thread.start();
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    // Main method
    public static void main(String[] args) {
        StudentServer server = new StudentServer();
        server.startServer();
    }
}
