/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    JPanel rightPanel;
    CardLayout cardLayout;

    AdminJobPanel jobPanel;

    public AdminDashboard() {

        setTitle("Admin Dashboard");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // LEFT PANEL
        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(200, getHeight()));
        leftPanel.setBackground(new Color(41, 128, 185));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("ADMIN");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        leftPanel.add(title);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 30)));
JButton jobBtn = new JButton("1. Job Requests");
jobBtn.setForeground(Color.WHITE);
jobBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
jobBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
jobBtn.setFocusPainted(false);
jobBtn.setBorderPainted(false);
jobBtn.setContentAreaFilled(false);
jobBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

JButton statsBtn = new JButton("2. Statistics");
statsBtn.setForeground(Color.WHITE);
statsBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
statsBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
statsBtn.setFocusPainted(false);
statsBtn.setBorderPainted(false);
statsBtn.setContentAreaFilled(false);
statsBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

JButton jobStatsBtn = new JButton("3. Job Statistics");
jobStatsBtn.setForeground(Color.WHITE);
jobStatsBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
jobStatsBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
jobStatsBtn.setFocusPainted(false);
jobStatsBtn.setBorderPainted(false);
jobStatsBtn.setContentAreaFilled(false);
jobStatsBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

jobBtn.addActionListener(e -> {
    cardLayout.show(rightPanel, "jobs");
});

statsBtn.addActionListener(e -> {
    cardLayout.show(rightPanel, "stats");
});

jobStatsBtn.addActionListener(e -> {
    cardLayout.show(rightPanel, "jobStats");
});

leftPanel.add(jobBtn);
leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
leftPanel.add(statsBtn);
leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
leftPanel.add(jobStatsBtn);



        // RIGHT PANEL
        cardLayout = new CardLayout();
        rightPanel = new JPanel(cardLayout);

        jobPanel = new AdminJobPanel();

        rightPanel.add(jobPanel, "jobs");
        AdminStatisticsPanel statsPanel = new AdminStatisticsPanel();
        rightPanel.add(statsPanel, "stats");
        
        
        AdminJobStatisticsPanel jobStatsPanel = new AdminJobStatisticsPanel();
        rightPanel.add(jobStatsPanel, "jobStats");

        cardLayout.show(rightPanel, "jobs");
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}