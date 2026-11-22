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

                            if(parts.length != 6) {
                                out.println("Invalid ADD request!");
                                out.println("END");
                                continue;
                            }

                            String firstName = parts[1];
                            String lastName = parts[2];
                            String id = parts[3];
                            String major = parts[4];
                            double gpa = Double.parseDouble(parts[5]);
                        
                            if (!Double.isFinite(gpa)) {
                                out.println("Please enter a valid GPA!");
                                out.println("END");
                                continue;
                            }

                            Student student = new Student(firstName, lastName, id, major, gpa);
                            studentRepository.addStudent(student);    
                            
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
                
                                out.println(String.join("|", result.getId(), result.getFirstName(), result.getLastName(), result.getMajor(), String.valueOf(result.getGpa())));
                                out.println("END");
                            }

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
                            out.println("END");

                        // UPDATE request
                        } else if(parts[0].equals("UPDATE")) {

                            if(parts.length != 6) {
                                out.println("Invalid UPDATE request!");
                                out.println("END");
                                continue;
                            }

                            String id = parts[1];
                            String firstName = parts[2];
                            String lastName = parts[3];
                            String major = parts[4];
                            double gpa = Double.parseDouble(parts[5]);
                        
                            if (!Double.isFinite(gpa)) {
                                out.println("Please enter a valid GPA!");
                                out.println("END");
                                continue;
                            }

                            boolean isUpdated = studentRepository.updateStudent(id, firstName, lastName, major, gpa);    

                            if (!isUpdated) {
                                out.println("Student not found!");
                                out.println("END");
                                continue;
                            }

                            studentsData.saveStudents(studentRepository);

                            out.println("Student successfully updated!");
                            out.println("END");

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
                                    out.println(String.join("|", student.getId(), student.getFirstName(), student.getLastName(), student.getMajor(), String.valueOf(student.getGpa())));
                                }
                            }
                            out.println("END");

                        // Unknown request
                        } else {
                            out.println("Unknown operation: " + parts[0]);
                            out.println("END");   

                        }
                    } catch (NumberFormatException e){
                        out.println("Please enter a valid GPA! "+ e.getMessage());
                        out.println("END");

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
