/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StatusCandidateDialog extends JDialog {

    JTable table;
    DefaultTableModel model;
    ApplicationDAO dao;
    String jobId;

    public StatusCandidateDialog(String jobId) {

        this.jobId = jobId;
        dao = new ApplicationDAO();

        setTitle("Shortlisted Candidates");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        String[] cols = {"Name", "Enrollment", "Decision"};

        model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 2;
            }
        };

        table = new JTable(model);
        table.setRowHeight(40);

        loadData();

        table.getColumn("Decision").setCellRenderer(new DecisionButtonRenderer());
        table.getColumn("Decision").setCellEditor(
                new DecisionButtonEditor(jobId, table)
        );

        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    private void loadData() {

        List<StudentData> students = dao.getShortlistedByJob(jobId);

        for (StudentData s : students) {
            model.addRow(new Object[]{
                    s.getFirstName() + " " + s.getLastName(),
                    s.getEnrollment(),
                    s.getStatus() // decision
            });
        }
    }
}