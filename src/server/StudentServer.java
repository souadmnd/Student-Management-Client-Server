package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

import data.StudentDataManager;
import model.Student;
import repository.StudentRepository;

public class StudentServer {

    // Variables
    private final StudentRepository studentRepository = new StudentRepository();
    private final StudentDataManager studentsData = new StudentDataManager();
    // Start server
    public void startServer() { 

        try (ServerSocket serverSocket = new ServerSocket(5000)) {

            ArrayList<Student> savedStudents = studentsData.loadStudents();

            for (Student student : savedStudents) {
                studentRepository.addStudent(student);
            }

            while (true) {
                Socket clientSocket = serverSocket.accept();

                Thread thread = new Thread( new ClientHandler(clientSocket, studentRepository, studentsData));
                thread.start();
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        
    }
    public static void main(String[] args) {
            StudentServer server = new StudentServer();
            server.startServer();
        }
}
