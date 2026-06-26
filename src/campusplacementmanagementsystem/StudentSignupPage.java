/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class StudentSignupPage extends JFrame {

    JTextField enrollField, firstNameField, lastNameField, emailField;
    JPasswordField passwordField;

    public StudentSignupPage() {

        setTitle("Student Signup");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(1, 2));

        // LEFT PANEL (UNCHANGED UI)
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(41, 128, 185));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        ImageIcon icon = new ImageIcon(
            getClass().getResource("/icons/collegelogofinal.jpeg"));

        int targetHeight = 180;
        int newWidth = (icon.getIconWidth() * targetHeight) / icon.getIconHeight();
        Image img = icon.getImage().getScaledInstance(newWidth, targetHeight, Image.SCALE_SMOOTH);
        JLabel logo = new JLabel(new ImageIcon(img));

        JLabel college = new JLabel("Borcelle University");

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        college.setFont(new Font("Segoe UI", Font.BOLD, 16));
        college.setForeground(Color.WHITE);
        college.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logo);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        leftPanel.add(college);
        leftPanel.add(Box.createVerticalGlue());

        // RIGHT PANEL (MODIFIED)
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBackground(Color.WHITE);

        JLabel heading = new JLabel("SIGN UP");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBounds(135, 40, 200, 30);

        // Enrollment No
        JLabel enrollLabel = new JLabel("Enrollment No.");
        enrollLabel.setBounds(50, 90, 150, 20);

        enrollField = new JTextField();
        enrollField.setBounds(50, 110, 250, 30);

        // First Name
        JLabel firstNameLabel = new JLabel("First Name");
        firstNameLabel.setBounds(50, 150, 150, 20);

        firstNameField = new JTextField();
        firstNameField.setBounds(50, 170, 250, 30);

        // Last Name
        JLabel lastNameLabel = new JLabel("Last Name");
        lastNameLabel.setBounds(50, 210, 150, 20);

        lastNameField = new JTextField();
        lastNameField.setBounds(50, 230, 250, 30);

        // Email
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(50, 270, 150, 20);

        emailField = new JTextField();
        emailField.setBounds(50, 290, 250, 30);

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(50, 330, 150, 20);

        passwordField = new JPasswordField();
        passwordField.setBounds(50, 350, 250, 30);

        // Confirm Button
        JButton confirmBtn = new JButton("CONFIRM");
        confirmBtn.setBounds(120, 400, 140, 35);
        confirmBtn.setBackground(new Color(41, 128, 185));
        confirmBtn.setForeground(Color.WHITE);

        confirmBtn.addActionListener(e -> register());

        // ADD COMPONENTS
        rightPanel.add(heading);
        rightPanel.add(enrollLabel);
        rightPanel.add(enrollField);
        rightPanel.add(firstNameLabel);
        rightPanel.add(firstNameField);
        rightPanel.add(lastNameLabel);
        rightPanel.add(lastNameField);
        rightPanel.add(emailLabel);
        rightPanel.add(emailField);
        rightPanel.add(passLabel);
        rightPanel.add(passwordField);
        rightPanel.add(confirmBtn);

        add(leftPanel);
        add(rightPanel);

        setVisible(true);
    }

    private void register() {

        String enroll = enrollField.getText().trim();
        String first = firstNameField.getText().trim();
        String last = lastNameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (enroll.isEmpty() || first.isEmpty() || last.isEmpty() ||
            email.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(this, "All fields required");
            return;
        }

        StudentDAO dao = new StudentDAO();

        boolean success = dao.register(enroll, first, last, email, password);

        if (success) {
            JOptionPane.showMessageDialog(this, "Account Created Successfully");
            dispose(); // go back to login
        } else {
            JOptionPane.showMessageDialog(this, "Error creating account");
        }
    }
}