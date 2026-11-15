package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import repository.StudentRepository;

public class ClientHandler implements Runnable{
    
    // Varriables
    private final Socket clientSocket;
    private final StudentRepository studentRepository;

    // Constructor
    public ClientHandler(Socket clientSocket, StudentRepository studentRepository) {
        this.clientSocket = clientSocket;
        this.studentRepository = studentRepository;
    }

    // run Method
    @Override
    public void run() {

        // Client communication
        try (BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
                
                String request;

                while ((request = br.readLine()) != null) {
                    System.out.println("Client: "+ request);  
                    out.println("Request received");

                    String[] parts = request.split("\\|");

                    if (parts[0].equals("ADD")) {
                        .add();
                    } else if(parts[0].equals("SEARCH")) {
                        StudentRepository.searchStudent();
                    } else if(parts[0].equals("DELETE")) {
                        StudentRepository.deleteStudent();
                    } else if(parts[0].equals("VIEW")) {
                        StudentRepository.getAll();
                    }
                }
               
              
            
        } catch (IOException e) {
            System.out.println(e.getMessage());    
        }

    }
    
    
}
