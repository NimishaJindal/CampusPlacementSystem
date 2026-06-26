/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {

    JPanel rightPanel;
    CardLayout cardLayout;

    StudentData student;

    // 🔴 IMPORTANT: store panel references
    BasicInfoPanel basicPanel;
    EducationalDetailsPanel eduPanel;
    SkillsPanel skillsPanel;
    ProjectsPanel projectsPanel;

    public StudentDashboard(StudentData student) {

        this.student = student;

        setTitle("Student Dashboard");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // LEFT PANEL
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

        String[] steps = {"1. Basic Info", "2. Educational Details", "3. Skills", "4. Projects","5. Jobs", "6. Shortlisted", "7. Job Offers"};

for (String step : steps) {

    final String currentStep = step; 

    JButton btn = new JButton(step);

    btn.setForeground(Color.WHITE);
    btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    btn.setAlignmentX(Component.CENTER_ALIGNMENT);

    btn.setFocusPainted(false);
    btn.setBorderPainted(false);
    btn.setContentAreaFilled(false);
    btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

    btn.addActionListener(e -> {

        switch (currentStep) {

            case "1. Basic Info":
                cardLayout.show(rightPanel, "basic");
                break;

            case "2. Educational Details":
                cardLayout.show(rightPanel, "education");
                break;

            case "3. Skills":
                cardLayout.show(rightPanel, "skills");
                break;

            case "4. Projects":
                cardLayout.show(rightPanel, "projects");
                break;

            case "5. Jobs":
                cardLayout.show(rightPanel, "jobs");
                break;
                
            case "6. Shortlisted":
                cardLayout.show(rightPanel, "shortlisted");
                break;    
                
            case "7. Job Offers":
                cardLayout.show(rightPanel, "offers");
                break;    
                  
        }
    });

    leftPanel.add(btn);
    leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
}

        // RIGHT PANEL
        cardLayout = new CardLayout();
        rightPanel = new JPanel(cardLayout);

        // 🔴 CREATE PANELS (store them)
        basicPanel = new BasicInfoPanel(cardLayout, rightPanel, student);

        eduPanel = new EducationalDetailsPanel(cardLayout, rightPanel, student);
        JScrollPane scrollPane = new JScrollPane(eduPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        skillsPanel = new SkillsPanel(cardLayout, rightPanel, student);
        projectsPanel = new ProjectsPanel(cardLayout, rightPanel, student);

        // 🔴 ADD PANELS
        rightPanel.add(basicPanel, "basic");
        rightPanel.add(scrollPane, "education");
        rightPanel.add(skillsPanel, "skills");
        rightPanel.add(projectsPanel, "projects");
        JobsPanel jobsPanel = new JobsPanel(student);
        rightPanel.add(jobsPanel, "jobs");
        
        ShortlistedJobsPanel shortlistedPanel = new ShortlistedJobsPanel(student);
        rightPanel.add(shortlistedPanel, "shortlisted");
        
        JobOffersPanel offersPanel = new JobOffersPanel(student);
        rightPanel.add(offersPanel, "offers");
    

        // ================= LOAD DATA =================
        StudentDAO dao = new StudentDAO();

        System.out.println("ENROLLMENT IN DASHBOARD: " + student.getEnrollment());

        if (student != null &&
            student.getEnrollment() != null &&
            dao.exists(student.getEnrollment())) {

            System.out.println("LOADING DATA INTO UI");

            basicPanel.loadData(student);
            eduPanel.loadData(student);
            skillsPanel.loadData(student);
            projectsPanel.loadData(student);

            basicPanel.setReadOnly();
            eduPanel.setReadOnly();
            skillsPanel.setReadOnly();
            projectsPanel.setReadOnly();
        }

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
        
        

        setVisible(true);
    }
}