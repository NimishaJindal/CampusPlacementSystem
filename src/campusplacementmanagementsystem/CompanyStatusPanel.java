/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;


public class CompanyStatusPanel extends JPanel {

    private ApplicationDAO dao;
    private JobRequestDAO jobDao;
    private String companyId;

    public CompanyStatusPanel(String companyId) {
        this.companyId = companyId;
        dao = new ApplicationDAO();
        jobDao = new JobRequestDAO();

        setLayout(new BorderLayout());

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(new Color(245, 245, 245));

        add(new JScrollPane(listPanel), BorderLayout.CENTER);

        loadJobs(listPanel);
    }

    private void loadJobs(JPanel listPanel) {

    List<JobRequest> jobs = jobDao.getApprovedJobs()
            .stream()
            .filter(job -> job.getCompanyId().equals(companyId))
            .toList();

    boolean hasAny = false;

    for (JobRequest job : jobs) {

        // 🔥 Check using existing method (NO COUNT)
        List<StudentData> students = dao.getShortlistedByJob(job.getJobId());

        if (students.isEmpty()) continue;

        hasAny = true;

        JPanel card = createCard(job);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setOpaque(false);
        wrapper.add(card);

        listPanel.add(wrapper);
        listPanel.add(Box.createRigidArea(new Dimension(0, 15)));
    }

    // ✅ EMPTY STATE
    if (!hasAny) {
        JLabel empty = new JLabel("No shortlisted candidates yet");
        empty.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        empty.setForeground(Color.GRAY);
        empty.setAlignmentX(Component.CENTER_ALIGNMENT);

        listPanel.add(Box.createRigidArea(new Dimension(0, 50)));
        listPanel.add(empty);
    }
}

private JPanel createCard(JobRequest job) {

    JPanel card = new JPanel(new BorderLayout());
    card.setBackground(Color.WHITE);
    card.setPreferredSize(new Dimension(350, 150));

    card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
    ));

    JPanel info = new JPanel(new GridLayout(3,1));
    info.setOpaque(false);

    info.add(new JLabel("Job ID: " + job.getJobId()));
    info.add(new JLabel("Field: " + job.getJobField()));
    info.add(new JLabel("Location: " + job.getLocation()));

    card.add(info, BorderLayout.CENTER);

    JButton viewBtn = new JButton("View Candidates");
    viewBtn.setBackground(new Color(41, 128, 185));
    viewBtn.setForeground(Color.WHITE);
    viewBtn.setFocusPainted(false);

    // 🔥 IMPORTANT
    viewBtn.addActionListener(e -> {
        new StatusCandidateDialog(job.getJobId());
    });

    JPanel btnPanel = new JPanel();
    btnPanel.setOpaque(false);
    btnPanel.add(viewBtn);

    card.add(btnPanel, BorderLayout.SOUTH);

    return card;
}
}