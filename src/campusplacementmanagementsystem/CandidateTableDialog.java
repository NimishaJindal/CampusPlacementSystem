/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class CandidateTableDialog extends JDialog {
    JTable table;
    DefaultTableModel model;
    List<StudentData> students;
    ApplicationDAO dao;
    String jobId;

    public CandidateTableDialog(String jobId) {
        this.jobId = jobId;

        setTitle("Candidates");
        setSize(1000, 550);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        dao = new ApplicationDAO();
        students = dao.getApplicants(jobId);

        JPanel topPanel = new JPanel();
        JTextField minMarksField = new JTextField(5);
        JButton filterBtn = new JButton("Filter");

        topPanel.add(new JLabel("Min Grad %:"));
        topPanel.add(minMarksField);
        topPanel.add(filterBtn);

        add(topPanel, BorderLayout.NORTH);

        String[] cols = {"Enrollment", "Name", "Grad %", "Action"};
        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                if (column != 3) return false;

                String status = (String) getValueAt(row, 3);
                return !"Shortlisted".equals(status); // 🔴 key fix
            }
        };

        table = new JTable(model);
        table.setRowHeight(25);

        loadTable(students); // ✅ Correct setup
table.getColumnModel().getColumn(3)
    .setCellRenderer(new ButtonRenderer());

table.getColumnModel().getColumn(3)
    .setCellEditor(new ButtonEditor(new JCheckBox(), jobId, table));

        add(new JScrollPane(table), BorderLayout.CENTER);

        filterBtn.addActionListener(e -> {
            try {
                double min = Double.parseDouble(minMarksField.getText());

                List<StudentData> filtered = students.stream()
                        .filter(s -> {
                            try {
                                return Double.parseDouble(s.getGradPercent()) >= min;
                            } catch (Exception ex) {
                                return false;
                            }
                        }).toList();

                loadTable(filtered);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input");
            }
        });

        setVisible(true);
    }
private void loadTable(List<StudentData> list) {
    model.setRowCount(0);

    for (StudentData s : list) {
        model.addRow(new Object[]{
                s.getEnrollment(),
                s.getFirstName() + " " + s.getLastName(),
                s.getGradPercent(),
                s.isShortlisted() ? "Shortlisted" : "Shortlist"
        });
    }

    // ✅ IMPORTANT: reapply after reload
    table.getColumnModel().getColumn(3)
        .setCellRenderer(new ButtonRenderer());

    table.getColumnModel().getColumn(3)
        .setCellEditor(new ButtonEditor(new JCheckBox(), jobId, table));
}
}