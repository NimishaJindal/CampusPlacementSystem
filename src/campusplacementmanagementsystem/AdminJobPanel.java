/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminJobPanel extends JPanel {

    JPanel listPanel;
    JobRequestDAO dao;

    public AdminJobPanel() {

        dao = new JobRequestDAO();

        setLayout(new BorderLayout());

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(new Color(245, 245, 245));

        JScrollPane scroll = new JScrollPane(listPanel);
        add(scroll, BorderLayout.CENTER);

        loadJobs();
    }

    private void loadJobs() {

        listPanel.removeAll();

        List<JobRequest> jobs = dao.getAllJobs();

        for (JobRequest job : jobs) {

            JPanel card = createCard(job);

            // 🔴 CENTER WRAPPER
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

        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);

        // 🔴 SMALL SIZE
        card.setMaximumSize(new Dimension(350, 140));
        card.setPreferredSize(new Dimension(350, 140));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        // INFO PANEL
        JPanel info = new JPanel(new GridLayout(5, 1));
        info.setOpaque(false);

        info.add(new JLabel("Job ID: " + job.getJobId()));
        info.add(new JLabel("Company: " + job.getCompanyName()));
        info.add(new JLabel("Field: " + job.getJobField()));
        info.add(new JLabel("Location: " + job.getLocation()));

        // 🔴 STATUS COLOR
        JLabel statusLabel = new JLabel("Status: " + job.getStatus());

        if (job.getStatus().equals("APPROVED")) {
            statusLabel.setForeground(new Color(0, 153, 0));
        } else if (job.getStatus().equals("REJECTED")) {
            statusLabel.setForeground(Color.RED);
        } else {
            statusLabel.setForeground(new Color(204, 153, 0));
        }

        info.add(statusLabel);

        card.add(info, BorderLayout.CENTER);

        // BUTTON PANEL
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);

        JButton approveBtn = new JButton("Approve");
        JButton rejectBtn = new JButton("Reject");

        // disable if already processed
  if ("APPROVED".equals(job.getStatus())) {
    approveBtn.setEnabled(false);
} else if ("REJECTED".equals(job.getStatus())) {
    rejectBtn.setEnabled(false);
}
        

        // APPROVE
approveBtn.addActionListener(e -> {

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Approve this job?",
            "Confirm",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        dao.updateStatus(job.getJobId(), "APPROVED");

        // ✅ Immediate UI update
        approveBtn.setEnabled(false);
        rejectBtn.setEnabled(true);

        approveBtn.setBackground(new Color(0, 200, 0));
        approveBtn.setForeground(Color.BLACK);

        // reload (optional but keeps consistency)
        loadJobs();
    }
});
        // REJECT
rejectBtn.addActionListener(e -> {

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Reject this job?",
            "Confirm",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        dao.updateStatus(job.getJobId(), "REJECTED");

        // ✅ Immediate UI update
        rejectBtn.setEnabled(false);
        approveBtn.setEnabled(true);

        rejectBtn.setBackground(new Color(220, 0, 0));
        rejectBtn.setForeground(Color.BLACK);

        loadJobs();
    }
});
        btnPanel.add(approveBtn);
        btnPanel.add(rejectBtn);

        card.add(btnPanel, BorderLayout.SOUTH);

        return card;
    }
}