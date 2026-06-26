/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

public class DecisionButtonRenderer extends JPanel implements TableCellRenderer {

    JButton approveBtn = new JButton();
    JButton rejectBtn = new JButton();

    public DecisionButtonRenderer() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
        approveBtn.setOpaque(true);
        rejectBtn.setOpaque(true);
        add(approveBtn);
        add(rejectBtn);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {

        String status = value == null ? "" : value.toString();

        // DEFAULT
        approveBtn.setText("Approve");
        rejectBtn.setText("Reject");

        approveBtn.setBackground(new Color(39, 174, 96));
        rejectBtn.setBackground(new Color(231, 76, 60));

        approveBtn.setForeground(Color.BLACK);
        rejectBtn.setForeground(Color.BLACK);

        // STATE
        if ("Approved".equals(status)) {

            approveBtn.setText("Approved");
            approveBtn.setBackground(new Color(149, 165, 166));

        } else if ("Rejected".equals(status)) {

            rejectBtn.setText("Rejected");
            rejectBtn.setBackground(new Color(149, 165, 166));
        }

        return this;
    }
}