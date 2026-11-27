# Student Management Client/Server Application

## Overview

The **Student Management Client/Server Application** is a Java project developed to learn and practice building a client-server application from scratch.

The application allows users to manage student records through a graphical user interface (GUI). Users can add new students, search for existing records, view all students, update student information, and delete records.

The project uses Java sockets to enable communication between the client and server, multithreading to handle multiple client connections, and serialization to store student data.

## Features

- **Add Student:** Register new students with their first name, last name, ID, major, and GPA.
- **Search Student:** Find a student using their unique ID.
- **View Students:** Display all registered students in a table.
- **Update Student:** Modify existing student information.
- **Delete Student:** Remove a student record using their ID.

### Input Validation

- Prevents submission when required fields are empty.
- Ensures that GPA is between 0.0 and 4.0.
- Prevents duplicate student IDs.
- Displays error messages when invalid data is entered.

## Technologies and Concepts

- **Java 17:** Main programming language.
- **Java Swing:** Used to build the graphical user interface (GUI).
- **Java Socket Programming:** Enables communication between the client and server.
- **Client-Server Architecture:** Separates the user interface from the server-side application logic.
- **Multithreading:** Allows the server to handle multiple client connections simultaneously.
- **SwingWorker:** Executes network operations in the background without freezing the GUI.
- **ArrayList:** Stores and manages student records.
- **Java Serialization:** Saves and loads student data using object serialization.
- **Object-Oriented Programming (OOP):** Uses classes, objects, encapsulation, inheritance, and generics.
- **Exception Handling:** Handles invalid input and communication errors.

## Architecture

The application follows a client-server architecture.

### Client

The client provides a graphical user interface built with Java Swing. It collects user input, sends requests to the server using Java sockets, receives responses, and updates the interface accordingly.

### Server

The server listens for incoming connections and creates a separate thread for each connected client. Each client handler processes incoming requests and interacts with the student repository to perform the requested operations.

### Data Persistence

Student records are stored locally using Java serialization, allowing the application to save and load data between executions.

## Project Structure

```text
Client-Server student management application/
│
├── src/
│   ├── client/
│   │   ├── StudentClient.java
│   │   └── StudentClientGUI.java
│   │
│   ├── data/
│   │   └── StudentDataManager.java
│   │
│   ├── model/
│   │   └── Student.java
│   │
│   ├── repository/
│   │   ├── Repository.java
│   │   └── StudentRepository.java
│   │
│   └── server/
│       ├── ClientHandler.java
│       └── StudentServer.java
│
├── .vscode/
│   └── launch.json
│
├── .gitignore
└── README.md
```

## Prerequisites

- Java Development Kit (JDK) 17 or later.
- An IDE such as Visual Studio Code with Java support.

## How to Run

1. Clone or download this repository.
2. Open the project in your IDE.
3. Run `StudentServer.java` first to start the server.
4. Once the server is running, execute `StudentClientGUI.java` to launch the graphical interface.
5. Use the GUI to manage student records.

**Note:** The server must remain running while using the client application. The application uses port `5000` for client-server communication.

## Future Improvements

- Add confirmation dialogs before deleting student records.
- Improve the graphical user interface.
- Add user authentication and access control.
- Improve error handling and application feedback.