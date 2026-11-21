package model;

import java.io.Serializable;

public class Student implements Serializable{
    //Version ID
    private static final long serialVersionUID = 1L ;

    // Variables
    private String firstName;
    private String lastName;
    private String id;
    private String major;
    private double gpa;

    //Constructor
    public Student(String firstName, String lastName, String id, String major, double gpa) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.major = major;
        setGpa(gpa);
    }

    //Encapsulation
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
        
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if(!Double.isFinite(gpa) || gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("Enter a number between 0.0 and 4.0");
        }

        this.gpa = gpa;
    }

    // toString method
    @Override
    public String toString() {
        return "Student [First Name: " + firstName 
                + ", Last Name: "+ lastName 
                + ", ID: " + id 
                + ", Major: " + major 
                + ", GPA: " + gpa + "]";
    }
}