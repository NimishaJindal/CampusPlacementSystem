/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class SkillsPanel extends JPanel {

    JTextArea languagesArea, toolsArea, skillsArea;
    StudentData student;

    public SkillsPanel(CardLayout cardLayout, JPanel parentPanel,StudentData student) {
        this.student=student;

        setLayout(null);
        setBackground(Color.WHITE);

        JLabel heading = new JLabel("Skills");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setBounds(50, 20, 300, 30);
        add(heading);

        // ===== Languages =====
        addLabel("Languages", 50, 80);
        languagesArea = addTextArea(50, 100);

        // ===== Tools =====
        addLabel("Tools", 50, 180);
        toolsArea = addTextArea(50, 200);

        // ===== Other Skills =====
        addLabel("Other Skills", 50, 280);
        skillsArea = addTextArea(50, 300);

        // ===== Buttons =====
        JButton prevBtn = new JButton("Previous");
        prevBtn.setBounds(400, 420, 120, 35);
        styleButton(prevBtn);

        JButton nextBtn = new JButton("Next");
        nextBtn.setBounds(550, 420, 120, 35);
        styleButton(nextBtn);

        add(prevBtn);
        add(nextBtn);

        // Navigation
        prevBtn.addActionListener(e -> cardLayout.show(parentPanel, "education"));
        nextBtn.addActionListener(e -> {
            
        if (languagesArea.getText().trim().isEmpty() ||
                toolsArea.getText().trim().isEmpty() ||
                skillsArea.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "All fields are mandatory");
                return;
            }

    student.setLanguages(languagesArea.getText());
    student.setTools(toolsArea.getText());
    student.setOtherSkills(skillsArea.getText());

    cardLayout.show(parentPanel, "projects");
});
    }

        // ---------- READ ONLY ----------
    public void setReadOnly() {
        languagesArea.setEditable(false);
        toolsArea.setEditable(false);
        skillsArea.setEditable(false);
    }

    // ---------- LOAD DATA ----------
    public void loadData(StudentData s) {
        languagesArea.setText(s.getLanguages());
        toolsArea.setText(s.getTools());
        skillsArea.setText(s.getOtherSkills());
    }
    private void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 200, 20);
        add(label);
    }

    private JTextArea addTextArea(int x, int y) {
        JTextArea area = new JTextArea();
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(x, y, 300, 60);

        add(scroll);
        return area;
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(41, 128, 185));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
    }
}
