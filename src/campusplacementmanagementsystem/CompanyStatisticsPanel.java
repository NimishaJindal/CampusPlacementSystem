/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CompanyStatisticsPanel extends JPanel {

    JPanel listPanel;
    JobRequestDAO jobDao;
    ApplicationDAO appDao;
    String companyId;

    public CompanyStatisticsPanel(String companyId) {

        this.companyId = companyId;

        jobDao = new JobRequestDAO();
        appDao = new ApplicationDAO();

        setLayout(new BorderLayout());

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(new Color(245,245,245));

        add(new JScrollPane(listPanel), BorderLayout.CENTER);

        loadJobs();
    }

    private void loadJobs() {

        listPanel.removeAll();

        List<JobRequest> jobs = jobDao.getApprovedJobs()
                .stream()
                .filter(j -> j.getCompanyId().equals(companyId))
                .toList();

        for (JobRequest job : jobs) {

            int accepted = appDao.getAcceptedCount(job.getJobId());
            int rejected = appDao.getRejectedCount(job.getJobId());

            // 🔥 SHOW ONLY IF COMPANY HAS TAKEN DECISION
            if (accepted == 0 && rejected == 0) continue;

            JPanel card = createCard(job, accepted, rejected);

            JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
            wrapper.setOpaque(false);
            wrapper.add(card);

            listPanel.add(wrapper);
            listPanel.add(Box.createRigidArea(new Dimension(0,15)));
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel createCard(JobRequest job, int accepted, int rejected) {

        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(400,180));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10,15,10,15)
        ));

        JPanel info = new JPanel(new GridLayout(4,1));
        info.setOpaque(false);

        info.add(new JLabel("Job ID: " + job.getJobId()));
        info.add(new JLabel("Accepted: " + accepted));
        info.add(new JLabel("Rejected: " + rejected));

        card.add(info, BorderLayout.CENTER);

        JButton viewBtn = new JButton("View Accepted Students");
        viewBtn.setBackground(new Color(41,128,185));
        viewBtn.setForeground(Color.WHITE);

        viewBtn.addActionListener(e -> {
            showAcceptedStudents(job.getJobId());
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.add(viewBtn);

        card.add(btnPanel, BorderLayout.SOUTH);

        return card;
    }

    private void showAcceptedStudents(String jobId) {

        List<StudentData> students = appDao.getAcceptedStudents(jobId);

        String[] cols = {"Enrollment","Name"};
        Object[][] data = new Object[students.size()][2];

        for (int i = 0; i < students.size(); i++) {
            StudentData s = students.get(i);
            data[i][0] = s.getEnrollment();
            data[i][1] = s.getFirstName() + " " + s.getLastName();
          
        }

        JTable table = new JTable(data, cols);
        table.setRowHeight(30);

        JOptionPane.showMessageDialog(this,
                new JScrollPane(table),
                "Accepted Students",
                JOptionPane.PLAIN_MESSAGE);
    }
}