/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ShortlistedJobsPanel extends JPanel {

    JPanel listPanel;
    ApplicationDAO appDao;
    StudentData student;

    public ShortlistedJobsPanel(StudentData student) {

        this.student = student;
        appDao = new ApplicationDAO();

        setLayout(new BorderLayout());

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(new Color(245, 245, 245));

        add(new JScrollPane(listPanel), BorderLayout.CENTER);

        loadJobs();
    }

private void loadJobs() {

    listPanel.removeAll();

if (student == null || student.getEnrollment() == null) {
    System.out.println("Invalid student or enrollment");
    return;
}
        List<JobRequest> jobs =
            appDao.getShortlistedJobs(student.getEnrollment());

        if (jobs.isEmpty()) {
            JLabel empty = new JLabel("No shortlisted jobs yet");
            empty.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            empty.setForeground(Color.GRAY);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);

            listPanel.add(Box.createRigidArea(new Dimension(0, 50)));
            listPanel.add(empty);
            return;
        }

        for (JobRequest job : jobs) {

            JPanel card = createCard(job);

            JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
            wrapper.setOpaque(false);
            wrapper.add(card);

            listPanel.add(wrapper);
            listPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel createCard(JobRequest job) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(350, 150));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        JPanel info = new JPanel(new GridLayout(4,1));
        info.setOpaque(false);

        info.add(new JLabel("Job ID: " + job.getJobId()));
        info.add(new JLabel("Field: " + job.getJobField()));
        info.add(new JLabel("Location: " + job.getLocation()));
        card.add(info, BorderLayout.CENTER);

        // Optional badge
        JLabel badge = new JLabel("SHORTLISTED");
        badge.setForeground(new Color(39, 174, 96));
        badge.setFont(new Font("Segoe UI", Font.BOLD, 12));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        top.setOpaque(false);
        top.add(badge);

        card.add(top, BorderLayout.NORTH);

        return card;
    }
}