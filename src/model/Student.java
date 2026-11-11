package model;

import java.io.Serializable;

public class Student implements Serializable{
    //Version ID
    private static final long serialVersionUID = 1L ;

    // Variables
    private String name;
    private String id;
    private String major;
    private double gpa;

    //Constructor
    public Student(String name, String id, String major, double gpa) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = gpa;
    }

    //Encapsulation
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
        if(gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("Enter a number between 0.0 and 4.0");
        }

        this.gpa = gpa;
    }

    // toString method
    @Override
    public String toString() {
        return "Student [Name: " + name + ", ID: " + id + ", Major: " + major + ", GPA: " + gpa + "]";
    }
}