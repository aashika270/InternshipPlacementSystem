package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import service.StudentService;
import service.StudentServiceImpl;
import model.Student;
import java.util.List;

public class ViewStudentUI extends JFrame {

    public ViewStudentUI() {
        setTitle("View Students");
        setSize(600, 300);
        setLocationRelativeTo(null);

        String[] columns = { "ID", "Name", "Branch", "Email", "Phone" };
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        StudentService service = new StudentServiceImpl();
        List<Student> students = service.getAllStudents();

        for (Student s : students) {
            model.addRow(new Object[] {
                    s.getId(), s.getName(), s.getBranch(),
                    s.getEmail(), s.getPhone()
            });
        }

        add(new JScrollPane(table));
    }
}
