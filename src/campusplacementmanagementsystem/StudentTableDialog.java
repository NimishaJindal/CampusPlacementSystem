/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class StudentTableDialog extends JDialog {

    public StudentTableDialog(String jobId) {

        setTitle("Student Details");
        setSize(900, 500);
        setLocationRelativeTo(null);

        ApplicationDAO dao = new ApplicationDAO();
        List<StudentData> students = dao.getApplicants(jobId);

        String[] columns = {
                "Enrollment", "Name"
        };

        String[][] data = new String[students.size()][columns.length];

        for (int i = 0; i < students.size(); i++) {

            StudentData s = students.get(i);

            data[i][0] = s.getEnrollment();
            data[i][1] = s.getFirstName() + " " + s.getLastName();
        }

        JTable table = new JTable(data, columns);
        table.setRowHeight(25);

        // 🔴 CLICK LISTENER (IMPORTANT)
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                int row = table.getSelectedRow();

                if (row != -1) {
                    StudentData selectedStudent = students.get(row);

                    new StudentDetailsDialog(selectedStudent);
                }
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        add(scroll);

        setVisible(true);
    }
}