package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class CompanyLoginPage extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;

    public CompanyLoginPage() {

        setTitle("Company Login");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(1, 2));

        // LEFT PANEL
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(41, 128, 185));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        // BACK ARROW
        JLabel backLabel = new JLabel("←");
        backLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        backLabel.setForeground(Color.WHITE);
        backLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backLabel.setBounds(1, 10, 30, 30);

        backLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new HomePage();
                dispose();
            }
        });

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

        // ADD COMPONENTS (ORDER MATTERS)
        leftPanel.add(Box.createRigidArea(new Dimension(10, 10)));
        leftPanel.add(backLabel);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logo);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        leftPanel.add(college);
        leftPanel.add(Box.createVerticalGlue());

        // RIGHT PANEL
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBackground(Color.WHITE);

        JLabel heading = new JLabel("COMPANY LOGIN");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBounds(100, 80, 250, 30);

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

        JLabel signupLabel = new JLabel("Sign Up");
        signupLabel.setBounds(160, 340, 100, 20);
        signupLabel.setForeground(Color.BLUE);
        signupLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        signupLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new CompanySignupPage();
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

    CompanyDAO dao = new CompanyDAO();
    CompanyData company = dao.login(email, password);

    if (company != null) {

        JOptionPane.showMessageDialog(this,
                "Welcome " + company.getCompanyName());

        new CompanyDashboard(company);   // 🔴 opens dashboard
        dispose();

    } else {
        JOptionPane.showMessageDialog(this, "Invalid Credentials");
    }
}
}