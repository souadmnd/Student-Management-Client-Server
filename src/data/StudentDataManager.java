package data;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import model.Student;
import repository.StudentRepository;

public class StudentDataManager {

    // Save student into file
    public void saveStudents(StudentRepository students) throws IOException {

        try (FileOutputStream fileOut = new FileOutputStream("students.dat");
            ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            out.writeObject(students.getAll());

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    // Load students from file
    public ArrayList<Student> loadStudents(){

        try (FileInputStream fileIn = new FileInputStream("students.dat");
            ObjectInputStream in = new ObjectInputStream(fileIn)) {
            
                ArrayList<Student> students = (ArrayList<Student>)in.readObject();
                
                return students;

        } catch(FileNotFoundException e){
            return new ArrayList<>();
            
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
            return null;
        } 
    }
}
