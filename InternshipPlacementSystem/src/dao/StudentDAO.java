package dao;

import model.Student;
import java.util.List;

public interface StudentDAO {

    boolean addStudent(Student student);

    Student getStudentById(int id);

    List<Student> getAllStudents();

    boolean updateStudent(Student student);

    boolean deleteStudent(int id);
}
