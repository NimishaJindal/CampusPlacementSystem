/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;


import javax.swing.*;
import java.awt.*;

public class StudentLoginPage extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;

    public StudentLoginPage() {

        setTitle("Student Login");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(1, 2));

        // LEFT PANEL (same as admin)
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

        // RIGHT PANEL
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBackground(Color.WHITE);

        JLabel heading = new JLabel("STUDENT LOGIN");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBounds(110, 80, 250, 30);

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

        // SIGN UP TEXT (new addition)
        JLabel signupLabel = new JLabel("Sign Up");
        signupLabel.setBounds(160, 340, 100, 20);
        signupLabel.setForeground(Color.BLUE);
        signupLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        signupLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new StudentSignupPage();
            }
        });

        rightPanel.add(heading);
        rightPanel.add(emailLabel);
        rightPanel.add(emailField);
        rightPanel.add(passLabel);
        rightPanel.add(passwordField);
        rightPanel.add(submitBtn);
        rightPanel.add(signupLabel);

        add(leftPanel);
        add(rightPanel);

        setVisible(true);
    }

   private void login() {

    String email = emailField.getText().trim();
    String password = new String(passwordField.getPassword()).trim();

    if (email.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this, "All fields required");
        return;
    }

    StudentDAO dao = new StudentDAO();

    // ✅ Only ONE login check
    if (dao.login(email, password)) {

        JOptionPane.showMessageDialog(this, "Login Successful");

        // 🔹 Step 1: get enrollment from email
        String enrollment = dao.getEnrollmentByEmail(email);

        // 🔹 Step 2: fetch full student data
        StudentData student = dao.getStudentByEnrollment(enrollment);

        // 🔹 Step 3: handle first-time login (no data yet)
        if (student == null) {
            student = new StudentData();
            student.setEnrollment(enrollment);
        }

        // 🔹 Step 4: open dashboard
        new StudentDashboard(student);

        // 🔹 Step 5: close login window
        dispose();

    } else {
        JOptionPane.showMessageDialog(this, "Invalid Credentials");
    }
}
    }
