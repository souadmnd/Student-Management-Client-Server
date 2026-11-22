package client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class StudentClient {
    public static void main(String[] args) {
        try (Socket clientSocket = new Socket("localhost", 5000);
            BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

                Scanner scanner = new Scanner(System.in);

                // send the request
                while (true) {

                    System.out.println("Enter an operation: (ADD), (SEARCH), (DELETE), (VIEW), (UPDATE) or (exit)");
                    String operation = scanner.nextLine();

                    if(operation.equalsIgnoreCase("exit")){
                        break;
                    }

                    String id;
                    String firstName;
                    String lastName;
                    String major;
                    String gpa;

                    operation = operation.toUpperCase();

                    switch (operation) {

                        case "ADD":
                            System.out.println("Enter student first name: ");
                            firstName = scanner.nextLine();

                            System.out.println("Enter student last name: ");
                            lastName = scanner.nextLine();

                            System.out.println("Enter student ID");
                            id = scanner.nextLine();

                            System.out.println("Enter student major: ");
                            major = scanner.nextLine();

                            System.out.println("Enter student GPA: ");
                            gpa = scanner.nextLine();

                            out.println(operation + "|" + firstName + "|" + lastName + "|" + id+ "|" + major + "|" + gpa);
                            break;

                        case "SEARCH":
                            System.out.println("Enter student ID");
                            id = scanner.nextLine();

                            out.println(operation + "|"+ id);
                            break;

                        case "DELETE":
                            System.out.println("Enter student ID");
                            id = scanner.nextLine();

                            out.println(operation + "|"+ id);
                            break;

                        case "VIEW":
                            out.println(operation);
                            break;

                        case "UPDATE":
                            System.out.println("Enter student ID");
                            id = scanner.nextLine();

                            System.out.println("Enter student first name: ");
                            firstName = scanner.nextLine();

                            System.out.println("Enter student last name: ");
                            lastName = scanner.nextLine();

                            System.out.println("Enter student major: ");
                            major = scanner.nextLine();

                            System.out.println("Enter student GPA: ");
                            gpa = scanner.nextLine();

                            out.println(operation + "|" + id + "|" + firstName + "|" + lastName + "|" + major + "|" + gpa);
                            break;

                        default:
                            System.out.println("Invalid operation!");
                            continue;
                    }
                
                // receive the response

                    String response = br.readLine();

                    
                    while (response != null && !response.equals("END")  ) {
                        System.out.println(response);
                        response = br.readLine();
                    }

                    if( response == null){
                            System.out.println("Server disconnected!");
                    }
                }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
