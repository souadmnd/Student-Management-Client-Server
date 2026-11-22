package repository;

import model.Student;

public class StudentRepository extends Repository<Student> {

    // ==== Methods ====

    // Add student
    @Override

    public synchronized void addStudent(Student newStudent) {
        for(Student existingStudent : items) {
            if(newStudent.getId().equals(existingStudent.getId())) {
                throw new IllegalArgumentException("ID exists!");
            }
        }

        super.addStudent(newStudent);
    }

    // Search student
    public synchronized Student searchStudent(String id) {
        for(Student existingStudent : items) {

            if(id.equals(existingStudent.getId())) {
                return existingStudent;
            }
        }

        return null;
    }

    // Delete student
    public synchronized boolean deleteStudent(String id) {
        Student student = searchStudent(id);

        if (student == null) {
            return false;
        }

        return items.remove(student);
    }

    // Update student
    public synchronized boolean updateStudent(String id, String newFirstName, String newLastName, String newMajor, double newGpa) {

        for(Student existingStudent : items) {

            if (id.equals(existingStudent.getId())) {

                existingStudent.setGpa(newGpa);
                existingStudent.setFirstName(newFirstName);
                existingStudent.setLastName(newLastName);
                existingStudent.setMajor(newMajor);

                return true;
            }
        }
        return false;
    }
}
