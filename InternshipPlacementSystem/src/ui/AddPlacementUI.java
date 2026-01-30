package ui;

import javax.swing.*;
import service.PlacementService;
import service.PlacementServiceImpl;
import model.Placement;

public class AddPlacementUI extends JFrame {

    public AddPlacementUI() {
        setTitle("Add Placement");
        setSize(300, 250);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextField studentIdField = new JTextField();
        JTextField companyField = new JTextField();
        JTextField packageField = new JTextField();

        JButton addBtn = new JButton("Add Placement");

        panel.add(new JLabel("Student ID"));
        panel.add(studentIdField);
        panel.add(new JLabel("Company"));
        panel.add(companyField);
        panel.add(new JLabel("Package Amount"));
        panel.add(packageField);
        panel.add(addBtn);

        add(panel);

        addBtn.addActionListener(e -> {
            Placement p = new Placement();
            p.setStudentId(Integer.parseInt(studentIdField.getText()));
            p.setCompany(companyField.getText());
            p.setPackageAmount(Double.parseDouble(packageField.getText()));

            PlacementService service = new PlacementServiceImpl();
            service.addPlacement(p);

            JOptionPane.showMessageDialog(this, "Placement Added Successfully");
            dispose();
        });
    }
}
