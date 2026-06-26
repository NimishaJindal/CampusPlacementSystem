package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class CompanySignupPage extends JFrame {

    JTextField companyIdField, companyNameField, emailField;
    JPasswordField passwordField;

    public CompanySignupPage() {

        setTitle("Company Signup");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(1, 2));

        // LEFT PANEL (EXACT COPY)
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

        // RIGHT PANEL (MATCHED STYLE)
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(null);
        rightPanel.setBackground(Color.WHITE);

        JLabel heading = new JLabel("SIGN UP");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setBounds(135, 40, 200, 30);

        // Company ID
        JLabel idLabel = new JLabel("Company ID");
        idLabel.setBounds(50, 90, 150, 20);

        companyIdField = new JTextField();
        companyIdField.setBounds(50, 110, 250, 30);

        // Company Name
        JLabel nameLabel = new JLabel("Company Name");
        nameLabel.setBounds(50, 150, 150, 20);

        companyNameField = new JTextField();
        companyNameField.setBounds(50, 170, 250, 30);

        // Email
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(50, 210, 150, 20);

        emailField = new JTextField();
        emailField.setBounds(50, 230, 250, 30);

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(50, 270, 150, 20);

        passwordField = new JPasswordField();
        passwordField.setBounds(50, 290, 250, 30);

        JButton confirmBtn = new JButton("CONFIRM");
        confirmBtn.setBounds(120, 350, 140, 35);
        confirmBtn.setBackground(new Color(41, 128, 185));
        confirmBtn.setForeground(Color.WHITE);

        confirmBtn.addActionListener(e -> register());

        rightPanel.add(heading);
        rightPanel.add(idLabel);
        rightPanel.add(companyIdField);
        rightPanel.add(nameLabel);
        rightPanel.add(companyNameField);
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

        String id = companyIdField.getText().trim();
        String name = companyNameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields required");
            return;
        }

        CompanyDAO dao = new CompanyDAO();

        if (dao.register(id, name, email, password)) {
            JOptionPane.showMessageDialog(this, "Account Created Successfully");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error creating account");
        }
    }
}