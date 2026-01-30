package ui;

import javax.swing.*;
import service.StudentService;
import service.StudentServiceImpl;
import model.Student;

public class AddStudentUI extends JFrame {

    public AddStudentUI() {
        setTitle("Add Student");
        setSize(300, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextField nameField = new JTextField();
        JTextField branchField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();

        JButton addBtn = new JButton("Add Student");

        panel.add(new JLabel("Name"));
        panel.add(nameField);
        panel.add(new JLabel("Branch"));
        panel.add(branchField);
        panel.add(new JLabel("Email"));
        panel.add(emailField);
        panel.add(new JLabel("Phone"));
        panel.add(phoneField);
        panel.add(addBtn);

        add(panel);

        addBtn.addActionListener(e -> {
            Student s = new Student();
            s.setName(nameField.getText());
            s.setBranch(branchField.getText());
            s.setEmail(emailField.getText());
            s.setPhone(phoneField.getText());

            StudentService service = new StudentServiceImpl();
            service.addStudent(s);

            JOptionPane.showMessageDialog(this, "Student Added Successfully");
            dispose();
        });
    }
}
