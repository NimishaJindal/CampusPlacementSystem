/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class AdminLoginPage extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;

    public AdminLoginPage() {

        setTitle("Admin Login");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(1, 2));

        // LEFT PANEL
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(41, 128, 185));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        ImageIcon icon = new ImageIcon(
        getClass().getResource("/icons/collegelogofinal.jpeg"));
        // target height (adjust this)
        int targetHeight = 180;
        // preserve aspect ratio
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

        // RIGHT PANEL
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBackground(Color.WHITE);

        JLabel heading = new JLabel("LOGIN");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBounds(150, 80, 200, 30);

        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(50, 140, 100, 20);

        emailField = new JTextField();
        emailField.setBounds(50, 160, 250, 30);

        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(50, 210, 100, 20);

        passwordField = new JPasswordField();
        passwordField.setBounds(50, 230, 250, 30);

        JButton submitBtn = new JButton("SUBMIT");
        submitBtn.setBounds(130, 290, 120, 35);
        submitBtn.setBackground(new Color(41, 128, 185));
        submitBtn.setForeground(Color.WHITE);

        submitBtn.addActionListener(e -> login());

        rightPanel.add(heading);
        rightPanel.add(emailLabel);
        rightPanel.add(emailField);
        rightPanel.add(passLabel);
        rightPanel.add(passwordField);
        rightPanel.add(submitBtn);

        add(leftPanel);
        add(rightPanel);

        setVisible(true);
    }

private void login() {
    String email = emailField.getText().trim();
    String password = new String(passwordField.getPassword()).trim();

    System.out.println("EMAIL: " + email);
    System.out.println("PASSWORD: " + password);

    if (email.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "All fields required");
        return;
    }

    AdminDAO dao = new AdminDAO();

if (dao.login(email, password)) {

    JOptionPane.showMessageDialog(this, "Login Successful");

    new AdminDashboard();   // 🔴 open admin dashboard
    dispose();              // 🔴 close login window

} else {
    JOptionPane.showMessageDialog(this, "Invalid Credentials");
}
}
}