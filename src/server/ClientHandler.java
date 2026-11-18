package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;

import data.StudentDataManager;
import model.Student;
import repository.StudentRepository;

public class ClientHandler implements Runnable{
    
    // Varriables
    private final Socket clientSocket;
    private final StudentRepository studentRepository;
    private final StudentDataManager studentsData;

    // Constructor
    public ClientHandler(Socket clientSocket, StudentRepository studentRepository, StudentDataManager studentsData) {
        this.clientSocket = clientSocket;
        this.studentRepository = studentRepository;
        this.studentsData = studentsData;
    }

    // run Method
    @Override
    public void run() {

        // Client communication
        try (Socket socket = clientSocket;
            BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                
                String request;

                while ((request = br.readLine()) != null) {
                    try {
                        System.out.println("Client: "+ request);  
                        
                        String[] parts = request.split("\\|");
                        
                        // ADD request
                        if (parts[0].equals("ADD")) {

                            if(parts.length != 5) {
                                out.println("Invalid ADD request!");
                                out.println("END");
                                continue;
                            }

                            String name = parts[1];
                            String id = parts[2];
                            String major = parts[3];
                            double gpa = Double.parseDouble(parts[4]);
                        
                            if (!Double.isFinite(gpa)) {
                                out.println("Please enter a valid GPA!");
                                out.println("END");
                                continue;
                            }

                            Student student = new Student(name, id, major, gpa);
                            studentRepository.add(student);    
                            
                            studentsData.saveStudents(studentRepository);

                            out.println("Student successfully added!");
                            out.println("END");

                        // SEARCH request
                        } else if(parts[0].equals("SEARCH")) {

                            if (parts.length != 2) {
                                out.println("Invalid SEARCH request!");
                                out.println("END");
                                continue;
                            }

                            String id = parts[1];

                            Student result = studentRepository.searchStudent(id);

                            if (result == null) {
                                out.println("Student not found!");
                                out.println("END");

                            } else {
                                out.println("Student found! ");
                                out.println(result);
                                out.println("END");
                            }

                            out.println("END");

                        // DELETE request

                        } else if(parts[0].equals("DELETE")) {

                            if (parts.length != 2) {
                                out.println("Invalid DELETE request!");
                                out.println("END");
                                continue;
                            }

                            String id = parts[1];

                            boolean result = studentRepository.deleteStudent(id);

                            if (!result ) {
                                out.println("Student not found!");
                                out.println("END");
                                continue;
                            }

                            studentsData.saveStudents(studentRepository);

                            out.println("Student removed!");

                        // VIEW request
                        } else if(parts[0].equals("VIEW")) {

                            if (parts.length != 1) {
                                out.println("Invalid VIEW request!");
                                out.println("END");
                                continue;
                            }
                            
                            ArrayList<Student> studentRecords = studentRepository.getAll();

                            if(studentRecords.isEmpty()) {
                                out.println("No student records found.");

                            } else {
                                for (Student student : studentRecords) {
                                    out.println(student);
                                }

                            }
                            out.println("END");

                        // Unknown request
                        } else {
                            out.println("Unknown operation: " + parts[0]);
                            out.println("END");   

                        }
                    } catch (IllegalArgumentException e) {
                        out.println("Error: "+ e.getMessage());
                        out.println("END");
                        
                    } catch(IOException e){
                        out.println("Error saving student records. "+ e.getMessage() );
                        out.println("END");
                    }
                }         
        } catch (IOException e) {
            System.out.println(e.getMessage());    
        } 

    }
    
    
}
