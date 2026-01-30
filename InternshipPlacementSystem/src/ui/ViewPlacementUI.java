package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import service.PlacementService;
import service.PlacementServiceImpl;
import model.Placement;
import java.util.List;

public class ViewPlacementUI extends JFrame {

    public ViewPlacementUI() {
        setTitle("View Placements");
        setSize(600, 300);
        setLocationRelativeTo(null);

        String[] cols = { "ID", "Student ID", "Company", "Package" };
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        PlacementService service = new PlacementServiceImpl();
        List<Placement> list = service.getAllPlacements();

        for (Placement p : list) {
            model.addRow(new Object[] {
                    p.getId(), p.getStudentId(),
                    p.getCompany(), p.getPackageAmount()
            });
        }

        add(new JScrollPane(table));
    }
}
