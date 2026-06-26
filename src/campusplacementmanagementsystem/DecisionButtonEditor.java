/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import javax.swing.table.TableCellEditor;
import java.awt.*;

public class DecisionButtonEditor extends AbstractCellEditor implements TableCellEditor {

    JPanel panel;
    JButton approveBtn;
    JButton rejectBtn;

    String status;
    JTable table;
    String jobId;
    ApplicationDAO dao;
    boolean clicked;

    public DecisionButtonEditor(String jobId, JTable table) {

        this.jobId = jobId;
        this.table = table;
        this.dao = new ApplicationDAO();

        panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));

        approveBtn = new JButton("Approve");
        rejectBtn = new JButton("Reject");

        panel.add(approveBtn);
        panel.add(rejectBtn);

        // 🔥 APPROVE CLICK
        approveBtn.addActionListener(e -> {

            int row = table.convertRowIndexToModel(table.getEditingRow());
            String currentStatus = (String) table.getModel().getValueAt(row, 2);

            if (currentStatus != null && !currentStatus.isEmpty()) {
                fireEditingStopped();
                return;
            }

            clicked = true;
            status = "Approved";
            fireEditingStopped();
        });

        // 🔥 REJECT CLICK
        rejectBtn.addActionListener(e -> {

            int row = table.convertRowIndexToModel(table.getEditingRow());
            String currentStatus = (String) table.getModel().getValueAt(row, 2);

            if (currentStatus != null && !currentStatus.isEmpty()) {
                fireEditingStopped();
                return;
            }

            clicked = true;
            status = "Rejected";
            fireEditingStopped();
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
                                                 boolean isSelected, int row, int column) {

        status = value == null ? "" : value.toString();

        approveBtn.setForeground(Color.BLACK);
        rejectBtn.setForeground(Color.BLACK);

        if ("Approved".equals(status)) {

            approveBtn.setText("Approved");
            approveBtn.setBackground(new Color(149,165,166));

            rejectBtn.setText("Reject");
            rejectBtn.setBackground(new Color(231,76,60));

        } else if ("Rejected".equals(status)) {

            rejectBtn.setText("Rejected");
            rejectBtn.setBackground(new Color(149,165,166));

            approveBtn.setText("Approve");
            approveBtn.setBackground(new Color(39,174,96));

        } else {

            approveBtn.setText("Approve");
            rejectBtn.setText("Reject");

            approveBtn.setBackground(new Color(39,174,96));
            rejectBtn.setBackground(new Color(231,76,60));
        }

        return panel;
    }

    @Override
    public Object getCellEditorValue() {

        int viewRow = table.getEditingRow();
        int row = table.convertRowIndexToModel(viewRow);

        String currentStatus = (String) table.getModel().getValueAt(row, 2);

        // 🔥 BLOCK RE-CLICK
        if (currentStatus != null && !currentStatus.isEmpty()) {
            clicked = false;
            return currentStatus;
        }

        if (clicked && !status.isEmpty()) {

            String enrollment = table.getModel().getValueAt(row, 1).toString();

            boolean updated = dao.updateDecision(jobId, enrollment, status);

            if (updated) {
                table.getModel().setValueAt(status, row, 2);
                table.revalidate();
                table.repaint();
            }
        }

        clicked = false;
        return status;
    }
}