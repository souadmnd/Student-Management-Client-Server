package repository;

import java.io.Serializable;

import model.Student;

public class StudentRepository extends Repository<Student> implements Serializable{

    // ==== Methods ====

    // Add student
    @Override

    public void add(Student newStudent) {
        for(Student existingStudent : items) {
            if(newStudent.getId().equals(existingStudent.getId())) {
                throw new IllegalArgumentException("ID exists!");
            }
        }

        super.add(newStudent);
    }

    // Search student
    public Student searchStudent(String id) {
        for(Student existingStudent : items) {

            if(id.equals(existingStudent.getId())) {
                return existingStudent;
            }
        }

        return null;
    }

    // Delete student
    public boolean deleteStudent(String id) {
        Student student = searchStudent(id);

        if (student == null) {
            return false;
        }

        return items.remove(student);
    }
}
