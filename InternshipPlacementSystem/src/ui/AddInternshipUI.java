package ui;

import javax.swing.*;
import service.InternshipService;
import service.InternshipServiceImpl;
import model.Internship;

public class AddInternshipUI extends JFrame {

    public AddInternshipUI() {
        setTitle("Add Internship");
        setSize(300, 250);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextField studentIdField = new JTextField();
        JTextField companyField = new JTextField();
        JTextField durationField = new JTextField();

        JButton addBtn = new JButton("Add Internship");

        panel.add(new JLabel("Student ID"));
        panel.add(studentIdField);
        panel.add(new JLabel("Company"));
        panel.add(companyField);
        panel.add(new JLabel("Duration"));
        panel.add(durationField);
        panel.add(addBtn);

        add(panel);

        addBtn.addActionListener(e -> {
            Internship i = new Internship();
            i.setStudentId(Integer.parseInt(studentIdField.getText()));
            i.setCompany(companyField.getText());
            i.setDuration(durationField.getText());

            InternshipService service = new InternshipServiceImpl();
            service.addInternship(i);

            JOptionPane.showMessageDialog(this, "Internship Added Successfully");
            dispose();
        });
    }
}
