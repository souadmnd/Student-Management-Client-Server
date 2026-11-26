package client;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

/**
 * Provides the graphical user interface for the Student Management System.
 * Allows users to manage student records through a client-server connection.
 */

public class StudentClientGUI extends JFrame implements ActionListener {

    // ==== GUI components ====

    // Panels
    private JPanel headerPanel;
    private JPanel studentFormPanel;
    private JPanel recordsPanel;
    private JPanel buttonPanel;

    // Header
    private JLabel titleLabel;

    // Labels and text fields
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField idField;
    private JTextField majorField;
    private JTextField gpaField;

    // Buttons
    private JButton addButton;
    private JButton deleteButton;
    private JButton viewButton;
    private JButton searchButton;
    private JButton updateButton;
    private JButton clearButton;

    // Table
    private DefaultTableModel tableModel;
    private JTable studentTable;

    // ==== Constructor ====

    public StudentClientGUI() {

        // Configure main window
        this.setTitle("Student Management System");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        // Initialize panels
        headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        studentFormPanel = new JPanel();
        JPanel formContainer = new JPanel(new GridLayout(5, 2, 10, 10));
        recordsPanel = new JPanel(new BorderLayout());
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // Add panels to the main window

        this.add(headerPanel, BorderLayout.NORTH);
        this.add(studentFormPanel, BorderLayout.WEST);
        this.add(recordsPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);

        // Configure application header
        titleLabel = new JLabel("Student Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerPanel.add(titleLabel);

        // Initialize student form
        JLabel firstNameLabel = new JLabel("First Name");
        firstNameField = new JTextField(15);

        JLabel lastNameLabel = new JLabel("Last Name");
        lastNameField = new JTextField(15);

        JLabel idLabel = new JLabel("Student ID");
        idField = new JTextField(15);

        JLabel majorLabel = new JLabel("Major");
        majorField = new JTextField(15);

        JLabel gpaLabel = new JLabel("GPA");
        gpaField = new JTextField(15);

        formContainer.add(firstNameLabel);
        formContainer.add(firstNameField);

        formContainer.add(lastNameLabel);
        formContainer.add(lastNameField);

        formContainer.add(idLabel);
        formContainer.add(idField);

        formContainer.add(majorLabel);
        formContainer.add(majorField);

        formContainer.add(gpaLabel);
        formContainer.add(gpaField);

        studentFormPanel.add(formContainer);

        // Initialize student records table
        String[] columns = { "Student ID", "First Name", "Last Name", "Major", "GPA" };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentTable = new JTable(tableModel);

        JScrollPane tableScrollPane = new JScrollPane(studentTable);
        recordsPanel.add(tableScrollPane, BorderLayout.CENTER);

        // Initialize action buttons
        addButton = new JButton("Add Student");
        searchButton = new JButton("Search");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        viewButton = new JButton("View All");
        clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(clearButton);

        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        updateButton.addActionListener(this);
        searchButton.addActionListener(this);
        viewButton.addActionListener(this);
        clearButton.addActionListener(this);

        // Display window
        this.setSize(700, 500);
        this.setLocationRelativeTo(null);
        this.setVisible(true);

    }

    // Event-Handling methods
    private void clearFields() {

        idField.setText("");
        firstNameField.setText("");
        lastNameField.setText("");
        majorField.setText("");
        gpaField.setText("");
    }

    private void addStudent() {
        // Check fields
        if (idField.getText().trim().isEmpty() ||
                firstNameField.getText().trim().isEmpty() ||
                lastNameField.getText().trim().isEmpty() ||
                majorField.getText().trim().isEmpty() ||
                gpaField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "All field must be filled.",
                    "Error message",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Retreive values
        String studentId = idField.getText().trim();
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String major = majorField.getText().trim();
        String gpa = gpaField.getText().trim();

        SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {

            @Override
            protected String doInBackground() throws Exception {
                String response = null;
                String line;

                try (Socket clientSocket = new Socket("localhost", 5000);
                        BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

                    // Send request
                    String request = String.join("|", "ADD", firstName, lastName, studentId, major, gpa);

                    out.println(request);

                    // Receive response
                    while ((line = br.readLine()) != null && !line.equals("END")) {
                        response = line;
                    }
                }
                return response;
            }

            @Override
            protected void done() {
                try {
                    String response = get();
                    if ("Student successfully added!".equals(response)) {
                        JOptionPane.showMessageDialog(
                                StudentClientGUI.this,
                                response,
                                "Information message",
                                JOptionPane.INFORMATION_MESSAGE);

                        clearFields();

                    } else {
                        JOptionPane.showMessageDialog(
                                StudentClientGUI.this,
                                response,
                                "Error message",
                                JOptionPane.ERROR_MESSAGE);
                    }

                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();

                    JOptionPane.showMessageDialog(
                            StudentClientGUI.this,
                            "Add operation interrupted.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);

                } catch (ExecutionException ex) {
                    JOptionPane.showMessageDialog(
                            StudentClientGUI.this,
                            "Connection failed: " + ex.getCause().getMessage(),
                            "Error message",
                            JOptionPane.ERROR_MESSAGE);
                }

            }
        };
        worker.execute();
    }

    private void searchStudent() {
        // ID validation
        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid ID",
                    "Error message",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        SwingWorker<ArrayList<String[]>, Void> worker = new SwingWorker<ArrayList<String[]>, Void>() {

            @Override
            protected ArrayList<String[]> doInBackground() throws Exception {

                ArrayList<String[]> searchResult = new ArrayList<>();

                try (Socket clientSocket = new Socket("localhost", 5000);
                        BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

                    // Send request
                    String studentId = idField.getText().trim();
                    out.println("SEARCH|" + studentId);

                    // Receive response
                    String response;

                    while ((response = br.readLine()) != null && !response.equals("END")) {
                        if (response.contains("|")) {
                            String[] parts = response.split("\\|");
                            searchResult.add(parts);
                        }
                    }
                }

                return searchResult;
            }

            @Override
            protected void done() {
                try {
                    ArrayList<String[]> searchResult = get();

                    tableModel.setRowCount(0);

                    if (searchResult.isEmpty()) {
                        JOptionPane.showMessageDialog(
                                StudentClientGUI.this,
                                "Student not found!",
                                "Information message",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        tableModel.addRow(searchResult.get(0));
                    }

                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();

                    JOptionPane.showMessageDialog(
                            StudentClientGUI.this,
                            "Search operation interrupted.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);

                } catch (ExecutionException ex) {
                    JOptionPane.showMessageDialog(
                            StudentClientGUI.this,
                            "Connection failed: " + ex.getCause().getMessage(),
                            "Error message",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        };

        worker.execute();
    }

    private void viewStudents() {
        SwingWorker<ArrayList<String[]>, Void> worker = new SwingWorker<>() {

            @Override
            protected ArrayList<String[]> doInBackground() throws Exception {
                ArrayList<String[]> studentRecords = new ArrayList<>();

                try (Socket clientSocket = new Socket("localhost", 5000);
                        BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

                    // Send request
                    out.println("VIEW");

                    // Receive response
                    String response;

                    while ((response = br.readLine()) != null && !response.equals("END")) {
                        if (response.contains("|")) {
                            String[] parts = response.split("\\|");
                            studentRecords.add(parts);
                        }
                    }
                }
                return studentRecords;
            }

            @Override
            protected void done() {
                try {
                    ArrayList<String[]> studentRecords = get();
                    tableModel.setRowCount(0);

                    for (String[] record : studentRecords) {
                        tableModel.addRow(record);
                    }

                    if (studentRecords.isEmpty()) {
                        JOptionPane.showMessageDialog(
                                StudentClientGUI.this,
                                "No student records found!",
                                "Message",
                                JOptionPane.INFORMATION_MESSAGE);
                    }

                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();

                    JOptionPane.showMessageDialog(
                            StudentClientGUI.this,
                            "View operation interrupted.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);

                } catch (ExecutionException ex) {
                    JOptionPane.showMessageDialog(
                            StudentClientGUI.this,
                            "Connection failed: " + ex.getCause().getMessage(),
                            "Error message",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void deleteStudent() {
        if (idField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid ID",
                    "Error message",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        SwingWorker<String, Void> worker = new SwingWorker<String, Void>() {

            @Override
            protected String doInBackground() throws Exception {
                String response = null;
                String line;

                try (Socket clientSocket = new Socket("localhost", 5000);
                        BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

                    // Send request
                    String studentId = idField.getText().trim();
                    out.println("DELETE" + "|" + studentId);

                    // Receive response
                    while ((line = br.readLine()) != null && !line.equals("END")) {
                        response = line;
                    }
                }
                return response;
            }

            @Override
            protected void done() {
                try {
                    String response = get();

                    if (response.equals("Student not found!")) {

                        JOptionPane.showMessageDialog(
                                StudentClientGUI.this,
                                response,
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    } else if (response.equals("Student removed!")) {

                        JOptionPane.showMessageDialog(
                                StudentClientGUI.this,
                                response,
                                "Information message",
                                JOptionPane.INFORMATION_MESSAGE);

                        viewStudents();
                        clearFields();
                    }

                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();

                    JOptionPane.showMessageDialog(
                            StudentClientGUI.this,
                            "View operation interrupted.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);

                } catch (ExecutionException ex) {
                    JOptionPane.showMessageDialog(
                            StudentClientGUI.this,
                            "Connection failed: " + ex.getCause().getMessage(),
                            "Error message",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void updateStudent() {
        String studentId = idField.getText().trim();
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String major = majorField.getText().trim();
        String gpa = gpaField.getText().trim();

        if (studentId.isEmpty() ||
                firstName.isEmpty() ||
                lastName.isEmpty() ||
                major.isEmpty() ||
                gpa.isEmpty()) {
                    
                    JOptionPane.showMessageDialog(
                            this,
                            "All field must be filled.",
                            "Error message",
                            JOptionPane.ERROR_MESSAGE);
        
            return;
        }

        SwingWorker<String, Void> worker = new SwingWorker<String,Void>() {
            
            @Override
            protected String doInBackground() throws Exception {
                String response = null;
                String line;

                try (Socket clientSocket = new Socket("localhost", 5000);
                        BufferedReader br = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
                    
                    // Send request
                    String request = String.join("|", studentId, firstName, lastName, major, gpa);
                    out.println("UPDATE" + "|" + request);

                    // Receive response
                    while ((line = br.readLine()) != null && !line.equals("END")) {
                        response = line;
                    }
                }
                return response;
            } 
            
            @Override
            protected void done() {
                try {
                    String response = get();

                    if ("Student not found!".equals(response)) {
                        JOptionPane.showMessageDialog(
                                StudentClientGUI.this,
                                "Student not found!",
                                "Error message",
                                JOptionPane.ERROR_MESSAGE);
            
                    } else if ("Student successfully updated!".equals(response)) {
                        JOptionPane.showMessageDialog(
                                StudentClientGUI.this,
                                "Student successfully updated!",
                                "Information message",
                                JOptionPane.INFORMATION_MESSAGE);
                        viewStudents();
                        clearFields();
                    } else {
                        JOptionPane.showMessageDialog(
                                StudentClientGUI.this,
                                response,
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();

                    JOptionPane.showMessageDialog(
                            StudentClientGUI.this,
                            "Update operation interrupted.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);

                } catch (ExecutionException ex) {
                    JOptionPane.showMessageDialog(
                            StudentClientGUI.this,
                            "Connection failed: " + ex.getCause().getMessage(),
                            "Error message",
                            JOptionPane.ERROR_MESSAGE);
                }
            }    
        };
        worker.execute();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Cear button
        if (e.getSource() == clearButton) {
            clearFields();
        }

        // Add button
        if (e.getSource() == addButton) {
            addStudent();
        }

        // Search button
        if (e.getSource() == searchButton) {
            searchStudent();
        }

        // View button
        if (e.getSource() == viewButton) {
            viewStudents();
        }

        // Delete button
        if (e.getSource() == deleteButton) {
            deleteStudent();
        }

        // Update button
        if (e.getSource() == updateButton) {
            updateStudent();
        }

    }

    // ==== Main method ====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentClientGUI());
    }
}
