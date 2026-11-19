package client;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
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
        String[] columns = { "Student ID", "First Name", "Last Name", "Major", "GPA"};

        tableModel = new DefaultTableModel(columns, 0);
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

    
    @Override
    public void actionPerformed(ActionEvent e) {
    }

    // ==== Main method ====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentClientGUI());
    }
}
