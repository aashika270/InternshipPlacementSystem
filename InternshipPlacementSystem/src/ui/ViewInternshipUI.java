package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import service.InternshipService;
import service.InternshipServiceImpl;
import model.Internship;
import java.util.List;

public class ViewInternshipUI extends JFrame {

    public ViewInternshipUI() {
        setTitle("View Internships");
        setSize(600, 300);
        setLocationRelativeTo(null);

        String[] cols = { "ID", "Student ID", "Company", "Duration" };
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        InternshipService service = new InternshipServiceImpl();
        List<Internship> list = service.getAllInternships();

        for (Internship i : list) {
            model.addRow(new Object[] {
                    i.getId(), i.getStudentId(),
                    i.getCompany(), i.getDuration()
            });
        }

        add(new JScrollPane(table));
    }
}
