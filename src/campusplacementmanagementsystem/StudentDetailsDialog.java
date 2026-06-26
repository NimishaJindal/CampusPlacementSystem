/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class StudentDetailsDialog extends JDialog {

    public StudentDetailsDialog(StudentData s) {
        setTitle("Student Profile");
        setSize(600, 600);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // ===== BASIC =====
        panel.add(new JLabel("Enrollment: " + s.getEnrollment()));
        panel.add(new JLabel("Name: " + s.getFirstName() + " " + s.getLastName()));
        panel.add(new JLabel("Phone: " + s.getPhone()));
        panel.add(new JLabel("State: " + s.getState()));
        panel.add(new JLabel("DOB: " + s.getDob()));

        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        // ===== EDUCATION =====
        panel.add(new JLabel("X: " + s.getxBoard() + " | " + s.getxPercent()));
        panel.add(new JLabel("XII: " + s.getXiiBoard() + " | " + s.getXiiPercent()));
        panel.add(new JLabel("Grad: " + s.getGradDegree() + " - " + s.getGradCollege()));
        panel.add(new JLabel("Grad %: " + s.getGradPercent()));

        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        // ===== SKILLS =====
        panel.add(new JLabel("Languages: " + s.getLanguages()));
        panel.add(new JLabel("Tools: " + s.getTools()));
        panel.add(new JLabel("Other Skills: " + s.getOtherSkills()));

        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        // ===== PROJECT =====
        panel.add(new JLabel("Project: " + s.getProjectTitle()));
        panel.add(new JLabel("Description: " + s.getProjectDescription()));
        panel.add(new JLabel("Tech Stack: " + s.getTechStack()));

        JScrollPane scroll = new JScrollPane(panel);
        add(scroll);

        setVisible(true);
    }
}