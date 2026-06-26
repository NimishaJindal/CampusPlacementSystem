/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class JobsPanel extends JPanel {

    JPanel listPanel;
    JobRequestDAO jobDao;
    ApplicationDAO appDao;
    StudentData student;

    public JobsPanel(StudentData student) {
        this.student = student;
        jobDao = new JobRequestDAO();
        appDao = new ApplicationDAO();

        setLayout(new BorderLayout());

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.add(Box.createVerticalGlue());
        listPanel.setBackground(new Color(245, 245, 245));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(12);

        add(scroll, BorderLayout.CENTER);

        loadJobs();
    }

    private void loadJobs() {
        listPanel.removeAll();

        List<JobRequest> jobs = jobDao.getApprovedJobs();

        for (JobRequest job : jobs) {

            JPanel card = createCard(job);

            JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
            wrapper.setOpaque(false);
            wrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, 160));
            wrapper.add(card);

            listPanel.add(wrapper);
            listPanel.add(Box.createVerticalStrut(15));
        }

        listPanel.add(Box.createVerticalGlue());
        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel createCard(JobRequest job) {

        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setMaximumSize(new Dimension(350, 140));
        card.setPreferredSize(new Dimension(350, 140));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        // INFO PANEL
        JPanel info = new JPanel(new GridLayout(3, 1));
        info.setOpaque(false);

        info.add(new JLabel("Job ID: " + job.getJobId()));
        info.add(new JLabel("Field: " + job.getJobField()));
        info.add(new JLabel("Location: " + job.getLocation()));

        card.add(info, BorderLayout.CENTER);

        // BUTTON PANEL
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);

        JButton applyBtn = new JButton("Apply");
        applyBtn.setBackground(new Color(41, 128, 185));
        applyBtn.setForeground(Color.WHITE);
        applyBtn.setFocusPainted(false);
        applyBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        boolean alreadyApplied = appDao.hasApplied(job.getJobId(), student.getEnrollment());

if (alreadyApplied) {

    applyBtn.setText("Applied");
    applyBtn.setBackground(new Color(149,165,166)); // grey
    applyBtn.setForeground(Color.BLACK);

    applyBtn.setEnabled(true); // 🔥 KEEP ENABLED (important)

} else {

    applyBtn.setText("Apply");
    applyBtn.setBackground(new Color(41, 128, 185));
    applyBtn.setForeground(Color.WHITE);
}
applyBtn.addActionListener(e -> {

    // 🔥 BLOCK IF ALREADY APPLIED
    if (appDao.hasApplied(job.getJobId(), student.getEnrollment())) {
        return;
    }

    // 🔥 BLOCK AFTER ACCEPTING JOB
    if (!appDao.canApply(student.getEnrollment())) {

        JOptionPane.showMessageDialog(
                this,
                "You have already accepted a job offer.\nYou cannot apply anymore."
        );
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Apply for this job?",
            "Confirm",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        boolean success = appDao.apply(job.getJobId(), student.getEnrollment());

        if (success) {
            JOptionPane.showMessageDialog(this, "Applied Successfully");

            // 🔥 UPDATE UI
            applyBtn.setText("Applied");
            applyBtn.setBackground(new Color(149,165,166));
            applyBtn.setForeground(Color.BLACK);
        }
    }
});

        btnPanel.add(applyBtn);
        card.add(btnPanel, BorderLayout.SOUTH);

        return card;
    }
}