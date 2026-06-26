/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package campusplacementmanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CompanyCandidatesPanel extends JPanel {

    JPanel listPanel;
    JobRequestDAO jobDao;
    CompanyData company;

    public CompanyCandidatesPanel(CompanyData company) {
        this.company = company;
        jobDao = new JobRequestDAO();

        setLayout(new BorderLayout());

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setAlignmentY(Component.TOP_ALIGNMENT);
        listPanel.setBackground(new Color(245, 245, 245));

        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(new Color(245, 245, 245));
        container.add(listPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(container);
        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);

        loadJobs();
    }

    private void loadJobs() {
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
    }

    private JPanel createCard(JobRequest job) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(350, 150));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));

        JPanel info = new JPanel(new GridLayout(3, 1));
        info.setOpaque(false);
        info.add(new JLabel("Job ID: " + job.getJobId()));
        info.add(new JLabel("Field: " + job.getJobField()));
        info.add(new JLabel("Location: " + job.getLocation()));

        card.add(info, BorderLayout.CENTER);

        JButton viewBtn = new JButton("View Candidates");
        viewBtn.setBackground(new Color(41, 128, 185));
        viewBtn.setForeground(Color.WHITE);
        viewBtn.setFocusPainted(false);

        viewBtn.addActionListener(e -> {
            new CandidateTableDialog(job.getJobId());
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(viewBtn);

        card.add(btnPanel, BorderLayout.SOUTH);

        return card;
    }
}