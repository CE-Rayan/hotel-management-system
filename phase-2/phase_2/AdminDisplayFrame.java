package phase_2;

import javax.swing.*;
import java.awt.*;

public class AdminDisplayFrame extends JFrame {
    public AdminDisplayFrame(Hotel hotel) {
        setTitle("Admin - Records Display");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));

        StringBuilder sb = new StringBuilder();
        sb.append("========== HOTEL ROOMS ==========\n");
        node curR = hotel.getHeadRo();
        while (curR != null) {
            room r = curR.getDataRo();
            sb.append("Room: ").append(r.getRoomNumber()).append(" | Price: $").append(r.getPricePerNight()).append("\n");
            curR = curR.getNextRo();
        }

        sb.append("\n========== STAFF MEMBERS ==========\n");
        node curP = hotel.getHeadP();
        while (curP != null) {
            person p = curP.getDataP();
            sb.append("ID: ").append(p.getId()).append(" | Name: ").append(p.getName()).append("\n");
            curP = curP.getNextP();
        }

        area.setText(sb.toString());
        add(new JScrollPane(area));
        setVisible(true);
    }
}