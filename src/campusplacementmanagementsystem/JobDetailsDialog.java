/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class JobDetailsDialog extends JDialog {

    ApplicationDAO appDao;

    public JobDetailsDialog(JobRequest job) {
        setTitle("Job Details");
        setSize(650, 600);
        setLocationRelativeTo(null);

        appDao = new ApplicationDAO();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // 🔴 JOB INFO
        JPanel jobPanel = new JPanel(new GridLayout(4, 1));
        jobPanel.setBorder(BorderFactory.createTitledBorder("Job Info"));
        jobPanel.add(new JLabel("Job ID: " + job.getJobId()));
        jobPanel.add(new JLabel("Field: " + job.getJobField()));
        jobPanel.add(new JLabel("Location: " + job.getLocation()));
        jobPanel.add(new JLabel("Status: " + job.getStatus()));

        mainPanel.add(jobPanel);

        // 🔴 STUDENT LIST
        List<StudentData> students = appDao.getApplicants(job.getJobId());

        for (StudentData s : students) {
            JPanel card = createStudentCard(s);
            mainPanel.add(card);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        JScrollPane scroll = new JScrollPane(mainPanel);
        add(scroll);

        setVisible(true);
    }

    private JPanel createStudentCard(StudentData s) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        // BASIC
        card.add(new JLabel("Name: " + s.getFirstName() + " " + s.getLastName()));
        card.add(new JLabel("Phone: " + s.getPhone()));
        card.add(new JLabel("State: " + s.getState()));
        card.add(new JLabel("DOB: " + s.getDob()));

        // EDUCATION
        card.add(new JLabel("Grad: " + s.getGradDegree() + " - " + s.getGradCollege()));
        card.add(new JLabel("Grad %: " + s.getGradPercent()));

        // SKILLS
        card.add(new JLabel("Languages: " + s.getLanguages()));
        card.add(new JLabel("Tools: " + s.getTools()));

        // PROJECT
        card.add(new JLabel("Project: " + s.getProjectTitle()));
        card.add(new JLabel("Tech: " + s.getTechStack()));

        return card;
    }
}