/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CompanyJobDetailsPanel extends JPanel {

    JPanel listPanel;
    JobRequestDAO jobDao;
    ApplicationDAO appDao;
    CompanyData company;

    public CompanyJobDetailsPanel(CompanyData company) {
        this.company = company;
        jobDao = new JobRequestDAO();
        appDao = new ApplicationDAO();

        setLayout(new BorderLayout());

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(new Color(245, 245, 245));

        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(new Color(245, 245, 245));
        container.add(listPanel, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(container);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(new Color(245, 245, 245));

        add(scroll, BorderLayout.CENTER);

        loadJobs();
    }

    private void loadJobs() {
        listPanel.removeAll();

        List<JobRequest> jobs = jobDao.getApprovedJobs()
                .stream()
                .filter(j -> j.getCompanyId().equals(company.getCompanyId()))
                .toList();

        for (JobRequest job : jobs) {
            JPanel card = createCard(job);

            JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
            wrapper.setOpaque(false);
            wrapper.add(card);

            listPanel.add(wrapper);
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel createCard(JobRequest job) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setMaximumSize(new Dimension(350, 150));
        card.setPreferredSize(new Dimension(350, 150));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        // INFO
        JPanel info = new JPanel(new GridLayout(4, 1));
        info.setOpaque(false);
        info.add(new JLabel("Job ID: " + job.getJobId()));
        info.add(new JLabel("Field: " + job.getJobField()));
        info.add(new JLabel("Location: " + job.getLocation()));

        int count = appDao.getApplicationCount(job.getJobId());
        info.add(new JLabel("Applicants: " + count));

        card.add(info, BorderLayout.CENTER);

        // BUTTON
        JButton viewBtn = new JButton("View Details");
        viewBtn.setBackground(new Color(41, 128, 185));
        viewBtn.setForeground(Color.WHITE);
        viewBtn.setFocusPainted(false);
        viewBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        viewBtn.addActionListener(e -> {
            new StudentTableDialog(job.getJobId());
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(viewBtn);

        card.add(btnPanel, BorderLayout.SOUTH);

        return card;
    }
}