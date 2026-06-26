/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class CompanyDashboard extends JFrame {

    JPanel rightPanel;
    CardLayout cardLayout;
    CompanyData company; // assume you have this

    JobRequestPanel jobPanel;

    public CompanyDashboard(CompanyData company) {

        this.company = company;

        setTitle("Company Dashboard");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // LEFT PANEL (same UI)
        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(200, getHeight()));
        leftPanel.setBackground(new Color(41, 128, 185));
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("DASHBOARD");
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
// Make it look like plain text
jobBtn.setFocusPainted(false);
jobBtn.setBorderPainted(false);
jobBtn.setContentAreaFilled(false);
jobBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

JButton detailsBtn = new JButton("2. Job Details");
detailsBtn.setForeground(Color.WHITE);
detailsBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
detailsBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
detailsBtn.setFocusPainted(false);
detailsBtn.setBorderPainted(false);
detailsBtn.setContentAreaFilled(false);
detailsBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

JButton candidatesBtn = new JButton("3. Candidates");
candidatesBtn.setForeground(Color.WHITE);
candidatesBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
candidatesBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
candidatesBtn.setFocusPainted(false);
candidatesBtn.setBorderPainted(false);
candidatesBtn.setContentAreaFilled(false);
candidatesBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

JButton statusBtn = new JButton("4. Status");
statusBtn.setForeground(Color.WHITE);
statusBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
statusBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
statusBtn.setFocusPainted(false);
statusBtn.setBorderPainted(false);
statusBtn.setContentAreaFilled(false);
statusBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

JButton statsBtn = new JButton("5. Statistics");
statsBtn.setForeground(Color.WHITE);
statsBtn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
statsBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
statsBtn.setFocusPainted(false);
statsBtn.setBorderPainted(false);
statsBtn.setContentAreaFilled(false);
statsBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

// 🔴 Navigation logic
jobBtn.addActionListener(e -> {
    cardLayout.show(rightPanel, "jobs");
});


// 🔴 navigation
detailsBtn.addActionListener(e -> {
    cardLayout.show(rightPanel, "jobDetails");
});

candidatesBtn.addActionListener(e -> {
    cardLayout.show(rightPanel, "candidates");
});

statusBtn.addActionListener(e -> {
    cardLayout.show(rightPanel, "status");
});

statsBtn.addActionListener(e -> {
    cardLayout.show(rightPanel, "stats");
});

leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
leftPanel.add(jobBtn);
leftPanel.add(detailsBtn);
leftPanel.add(candidatesBtn);
leftPanel.add(statusBtn);
leftPanel.add(statsBtn);

        // RIGHT PANEL
        cardLayout = new CardLayout();
        rightPanel = new JPanel(cardLayout);

        jobPanel = new JobRequestPanel(company);

        rightPanel.add(jobPanel, "jobs");
        
        CompanyJobDetailsPanel jobDetailsPanel = new CompanyJobDetailsPanel(company);
        rightPanel.add(jobDetailsPanel, "jobDetails");
        
        CompanyCandidatesPanel candidatesPanel = new CompanyCandidatesPanel(company);
        rightPanel.add(candidatesPanel, "candidates");
        
        CompanyStatusPanel statusPanel = new CompanyStatusPanel(company.getCompanyId());
        rightPanel.add(statusPanel, "status");
        
        CompanyStatisticsPanel statsPanel = new CompanyStatisticsPanel(company.getCompanyId());
        rightPanel.add(statsPanel, "stats");
        
      

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);

        setVisible(true);
    }
}