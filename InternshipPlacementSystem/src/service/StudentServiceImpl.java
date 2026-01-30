package service;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import model.Student;
import java.util.List;

public class StudentServiceImpl implements StudentService {

    StudentDAO studentDAO = new StudentDAOImpl();

    @Override
    public void addStudent(Student s) {
        studentDAO.addStudent(s);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    @Override
    public Student getStudentById(int id) {
        return studentDAO.getStudentById(id);
    }

    @Override
    public void updateStudent(Student s) {
        studentDAO.updateStudent(s);
    }

    @Override
    public void deleteStudent(int id) {
        studentDAO.deleteStudent(id);
    }
}
