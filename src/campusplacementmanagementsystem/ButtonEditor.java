/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.TableCellEditor;

class ButtonEditor extends AbstractCellEditor implements TableCellEditor {

    private JButton button;
    private String status;
    private boolean clicked;

    private ApplicationDAO dao;
    private String jobId;
    private JTable table;

    public ButtonEditor(JCheckBox checkBox, String jobId, JTable table) {

        this.jobId = jobId;
        this.table = table;
        this.dao = new ApplicationDAO();

        button = new JButton();
        button.setOpaque(true);

        button.addActionListener(e -> {

    clicked = true;

    // 🔥 DO UPDATE FIRST, THEN STOP EDITING
    fireEditingStopped();
});
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
                                                 boolean isSelected, int row, int column) {

        status = value.toString();

        if ("Shortlisted".equals(status)) {
            button.setText("Shortlisted");
            button.setEnabled(false);
            button.setBackground(new Color(149, 165, 166));
        } else {
            button.setText("Shortlist");
            button.setEnabled(true);
            button.setBackground(new Color(39, 174, 96));
        }

        clicked = true;
        return button;
    }

    @Override
public Object getCellEditorValue() {

    if (clicked && !"Shortlisted".equals(status)) {

        int viewRow = table.getEditingRow();
        int row = table.convertRowIndexToModel(viewRow);

        String enrollment = table.getModel().getValueAt(row, 0).toString();

        boolean updated = dao.shortlistStudent(jobId, enrollment);

        if (updated) {
            status = "Shortlisted";

            table.getModel().setValueAt("Shortlisted", row, 3);

            // 🔥 FORCE UI REFRESH
            table.revalidate();
            table.repaint();
        }
    }

    clicked = false;
    return status;
}
}