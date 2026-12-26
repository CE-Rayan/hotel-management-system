package phase_2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AdminInputFrame extends JFrame {
    private Hotel hotel;
    private JTextField roomNumField, priceField, floorField;
    private JTextField empNameField, empIdField, empSalaryField;

    public AdminInputFrame(Hotel hotel) {
        this.hotel = hotel;
        setTitle("Hotel Admin - Input");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(11, 2, 10, 10));

        add(new JLabel(" --- Room Section ---")); add(new JLabel(""));
        add(new JLabel(" Room Number:"));
        roomNumField = new JTextField(); add(roomNumField);
        add(new JLabel(" Price:"));
        priceField = new JTextField(); add(priceField);
        add(new JLabel(" Floor:"));
        floorField = new JTextField(); add(floorField);
        
        JButton addRoomBtn = new JButton("Add Room");
        add(addRoomBtn); add(new JLabel(""));

        add(new JLabel(" --- Employee Section ---")); add(new JLabel(""));
        add(new JLabel(" Employee Name:"));
        empNameField = new JTextField(); add(empNameField);
        add(new JLabel(" Employee ID:"));
        empIdField = new JTextField(); add(empIdField);
        add(new JLabel(" Salary:"));
        empSalaryField = new JTextField(); add(empSalaryField);

        JButton addEmpBtn = new JButton("Add Employee");
        add(addEmpBtn);

        JButton viewBtn = new JButton("Open Display Frame");
        add(viewBtn);

        addRoomBtn.addActionListener(e -> {
            try {
                int num = Integer.parseInt(roomNumField.getText());
                double pr = Double.parseDouble(priceField.getText());
                int fl = Integer.parseInt(floorField.getText());

                if (hotel.isRoomExists(num)) {
                    JOptionPane.showMessageDialog(null, "Room is " + num + " already exists!");
                } else {
                    hotel.InsertRoomEnd(new room(fl, pr, num, true));
                    JOptionPane.showMessageDialog(null, "Room Added Successfully!");
                    roomNumField.setText(""); priceField.setText(""); floorField.setText("");
                }
            } catch (Exception ex) { JOptionPane.showMessageDialog(null, "Error in Room Fields!"); }
        });

        addEmpBtn.addActionListener(e -> {
            try {
                String name = empNameField.getText();
                int id = Integer.parseInt(empIdField.getText());
                double sal = Double.parseDouble(empSalaryField.getText());
                hotel.InsertPerson(new employee(id, name, "N/A", "N/A", sal, 0));
                JOptionPane.showMessageDialog(null, "Employee Added!");
                empNameField.setText(""); empIdField.setText(""); empSalaryField.setText("");
            } catch (Exception ex) { JOptionPane.showMessageDialog(null, "Error in Employee Fields!"); }
        });

        viewBtn.addActionListener(e -> new AdminDisplayFrame(hotel));
        setVisible(true);
    }
}