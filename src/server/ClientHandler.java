package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

import model.Student;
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
                    try {
                        System.out.println("Client: "+ request);  
                        
                        String[] parts = request.split("\\|");
                        
                        if (parts[0].equals("ADD")) {

                            if(parts.length != 5) {
                                out.println("Invalid ADD request!");
                                continue;
                            }

                            String name = parts[1];
                            String id = parts[2];
                            String major = parts[3];
                            double gpa = Double.parseDouble(parts[4]);
                        
                            if (!Double.isFinite(gpa)) {
                                out.println("Please enter a valid GPA!");
                                continue;
                            }

                            Student student = new Student(name, id, major, gpa);
                            studentRepository.add(student);                        

                            out.println("Student successfully added!");

                        } else if(parts[0].equals("SEARCH")) {

                            if (parts.length != 2) {
                                out.println("Invalid SEARCH request!");
                                continue;
                            }

                            String id = parts[1];

                            Student result = studentRepository.searchStudent(id);

                            if (result == null) {
                                out.println("Student not found!");
                                continue;
                            }
                            out.println("Student found!\n" + result);

                        } else if(parts[0].equals("DELETE")) {

                            if (parts.length != 2) {
                                out.println("Invalid DELETE request!");
                                continue;
                            }

                            String id = parts[1];

                            boolean result = studentRepository.deleteStudent(id);

                            if (!result ) {
                                out.println("Student not found!");
                                continue;
                            }
                            out.println("Student removed!");

                        } else if(parts[0].equals("VIEW")) {

                            if (parts.length != 1) {
                                out.println("Invalid VIEW request!");
                                continue;
                            }
                            
                            ArrayList<Student> studentRecords = studentRepository.getAll();

                            if(studentRecords.isEmpty()) {
                                out.println("No student records found.");
                                continue;
                            }
                            out.println(studentRecords);
                        } else {
                            out.println("Unknown operation: " + parts[0]);
                        }
                    } catch (IllegalArgumentException e) {
                        out.println("Error: "+ e.getMessage());
                    }
                }         
        } catch (IOException e) {
            System.out.println(e.getMessage());    
        } 

    }
    
    
}
