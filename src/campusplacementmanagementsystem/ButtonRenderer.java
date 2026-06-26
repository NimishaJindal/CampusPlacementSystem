/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;
import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

public class ButtonRenderer extends JButton implements TableCellRenderer {

    public ButtonRenderer() {
        setOpaque(true);
    }
@Override
public Component getTableCellRendererComponent(JTable table, Object value,
                                               boolean isSelected, boolean hasFocus,
                                               int row, int column) {

    String status = value.toString();

    setOpaque(true);

    if ("Shortlisted".equals(status)) {
        setText("Shortlisted");
        setBackground(new Color(149, 165, 166)); // grey
        setForeground(Color.BLACK);              // ✅ WILL NOW WORK
        setEnabled(true);                        // 🔥 IMPORTANT CHANGE
    } else {
        setText("Shortlist");
        setBackground(new Color(39, 174, 96));
        setForeground(Color.WHITE);
        setEnabled(true);
    }

    return this;
}
}