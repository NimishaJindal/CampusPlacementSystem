/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class HomePage {

    public HomePage() {

        JFrame frame = new JFrame("Campus Placement System");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 10, 12, 10);

        JLabel heading = new JLabel("Login / Signup");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setForeground(Color.BLACK);

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(heading, gbc);

        Color btnColor = new Color(41, 128, 185);
        Color hoverColor = new Color(31, 97, 141);
        Color textColor = Color.WHITE;

        Dimension btnSize = new Dimension(180, 45);
        Font btnFont = new Font("Segoe UI", Font.BOLD, 14);

        JButton studentBtn = createButton("Student", btnSize, btnFont, btnColor, hoverColor, textColor);
        JButton companyBtn = createButton("Company", btnSize, btnFont, btnColor, hoverColor, textColor);
        JButton adminBtn = createButton("Admin", btnSize, btnFont, btnColor, hoverColor, textColor);

        // ADMIN BUTTON ACTION
        adminBtn.addActionListener(e -> {
            new AdminLoginPage();
            frame.dispose();
        });
        
        //STUDENT BUTTON ACTION
        studentBtn.addActionListener(e -> {
        new StudentLoginPage();
        frame.dispose();
        });
        
        //COMPANY BUTTON ACTION        
        companyBtn.addActionListener(e -> {
    new CompanyLoginPage();
    frame.dispose();
});
        gbc.gridy = 1;
        panel.add(studentBtn, gbc);

        gbc.gridy = 2;
        panel.add(companyBtn, gbc);

        gbc.gridy = 3;
        panel.add(adminBtn, gbc);

        frame.add(panel);
        frame.setVisible(true);
    }

    private JButton createButton(String text, Dimension size, Font font,
                                 Color bg, Color hover, Color fg) {

        JButton button = new JButton(text);
        button.setPreferredSize(size);
        button.setFont(font);
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(hover);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bg);
            }
        });
        return button;
    }
    public static void main(String[] args) {
        new HomePage();
    }
}


