package ui;

import javax.swing.*;
import java.awt.*;

public class MainUI extends JFrame {

    JButton addStudentBtn;
    JButton viewStudentBtn;
    JButton addInternshipBtn;
    JButton viewInternshipBtn;
    JButton addPlacementBtn;
    JButton viewPlacementBtn;
    JButton exitBtn;

    public MainUI() {

        setTitle("Internship & Placement Management System");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(7, 1, 10, 10));

        // Initialize buttons
        addStudentBtn = new JButton("Add Student");
        viewStudentBtn = new JButton("View Students");
        addInternshipBtn = new JButton("Add Internship");
        viewInternshipBtn = new JButton("View Internships");
        addPlacementBtn = new JButton("Add Placement");
        viewPlacementBtn = new JButton("View Placements");
        exitBtn = new JButton("Exit");

        // Add buttons to frame
        add(addStudentBtn);
        add(viewStudentBtn);
        add(addInternshipBtn);
        add(viewInternshipBtn);
        add(addPlacementBtn);
        add(viewPlacementBtn);
        add(exitBtn);

        // ================= BUTTON ACTIONS =================

        addStudentBtn.addActionListener(e -> {
            new AddStudentUI().setVisible(true);
        });

        viewStudentBtn.addActionListener(e -> {
            new ViewStudentUI().setVisible(true);
        });

        addInternshipBtn.addActionListener(e -> {
            new AddInternshipUI().setVisible(true);
        });

        viewInternshipBtn.addActionListener(e -> {
            new ViewInternshipUI().setVisible(true);
        });

        addPlacementBtn.addActionListener(e -> {
            new AddPlacementUI().setVisible(true);
        });

        viewPlacementBtn.addActionListener(e -> {
            new ViewPlacementUI().setVisible(true);
        });

        exitBtn.addActionListener(e -> {
            System.exit(0);
        });
    }

    // ================= MAIN METHOD =================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainUI().setVisible(true);
        });
    }
}