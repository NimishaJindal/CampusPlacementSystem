/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class ProjectsPanel extends JPanel {

    JTextField titleField;
    JTextArea descriptionArea, techStackArea;
    StudentData student;
    JButton submitBtn;

    public ProjectsPanel(CardLayout cardLayout, JPanel parentPanel,StudentData student) 
    {
        this.student=student;

        setLayout(null);
        setBackground(Color.WHITE);

        JLabel heading = new JLabel("Projects");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setBounds(50, 20, 300, 30);
        add(heading);

        // ===== Title =====
        addLabel("Project Title", 50, 80);
        titleField = addTextField(50, 100);

        // ===== Description =====
        addLabel("Description", 50, 150);
        descriptionArea = addTextArea(50, 170);

        // ===== Tech Stack =====
        addLabel("Tech Stack", 50, 260);
        techStackArea = addTextArea(50, 280);

        // ===== Buttons =====
        JButton prevBtn = new JButton("Previous");
        prevBtn.setBounds(400, 420, 120, 35);
        styleButton(prevBtn);
        
submitBtn = new JButton("Submit");
submitBtn.setBounds(550, 420, 120, 35);
styleButton(submitBtn);
add(submitBtn);

        add(prevBtn);
        add(submitBtn);

        // Navigation
        prevBtn.addActionListener(e -> cardLayout.show(parentPanel, "skills"));
submitBtn.addActionListener(e -> {

    // ✅ Step 1: Validation FIRST
    if (titleField.getText().trim().isEmpty() ||
        descriptionArea.getText().trim().isEmpty() ||
        techStackArea.getText().trim().isEmpty()) 
    {

        JOptionPane.showMessageDialog(this, "All fields are mandatory");
        return;
    }
    

    // Store project data
    student.setProjectTitle(titleField.getText());
    student.setProjectDescription(descriptionArea.getText());
    student.setTechStack(techStackArea.getText());

    StudentDAO dao = new StudentDAO();
    boolean result = dao.saveStudent(student);

    if (result) {
        JOptionPane.showMessageDialog(this, "Form submitted successfully"); 

    submitBtn.setEnabled(false);



        setReadOnly();
    } else {
        JOptionPane.showMessageDialog(this, "You have already submitted the form");

        // allow retry if needed
        submitBtn.setEnabled(true);
    }
});
    }

    // ---------- READ ONLY ----------
    public void setReadOnly() {
        titleField.setEditable(false);
        descriptionArea.setEditable(false);
        techStackArea.setEditable(false);
    }

    // ---------- LOAD DATA ----------
    public void loadData(StudentData s) {
        titleField.setText(s.getProjectTitle());
        descriptionArea.setText(s.getProjectDescription());
        techStackArea.setText(s.getTechStack());
            if (s.getProjectTitle() != null && !s.getProjectTitle().isEmpty()) {
        submitBtn.setEnabled(false);
    }
    }

    private void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 200, 20);
        add(label);
    }

    private JTextField addTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 300, 30);
        add(field);
        return field;
    }

    private JTextArea addTextArea(int x, int y) {
        JTextArea area = new JTextArea();
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(x, y, 300, 70);

        add(scroll);
        return area;
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(41, 128, 185));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);

}
}