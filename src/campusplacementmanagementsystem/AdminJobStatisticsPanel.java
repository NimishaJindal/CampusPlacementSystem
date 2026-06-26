/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminJobStatisticsPanel extends JPanel {

    ApplicationDAO dao;

    public AdminJobStatisticsPanel() {

        dao = new ApplicationDAO();

        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        setBackground(new Color(245,245,245));

        loadCompanies();
    }

    private void loadCompanies() {

        List<String> companies = dao.getCompaniesWithPlacements();

        for (String c : companies) {
            add(createCard(c));
        }
    }

    private JPanel createCard(String companyName) {

        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(250,120));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10,10,10,10)
        ));

        JLabel label = new JLabel(companyName, SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btn = new JButton("View Jobs");
        btn.setBackground(new Color(41,128,185));
        btn.setForeground(Color.WHITE);

        btn.addActionListener(e -> showJobs(companyName));

        card.add(label, BorderLayout.CENTER);
        card.add(btn, BorderLayout.SOUTH);

        return card;
    }

private void showJobs(String companyName) {

    List<JobRequest> jobs = dao.getJobsByCompanyName(companyName);

    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBackground(Color.WHITE);
    panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    for (JobRequest job : jobs) {

        JButton btn = new JButton(
            "Job ID: " + job.getJobId() + " | Field: " + job.getJobField()
        );

        btn.setMaximumSize(new Dimension(300, 40));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);

        btn.setBackground(new Color(236, 240, 241));
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);

        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        btn.addActionListener(e -> showStudents(job.getJobId()));

        panel.add(btn);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
    }

    JScrollPane scroll = new JScrollPane(panel);
    scroll.setPreferredSize(new Dimension(350, 250));
    scroll.setBorder(null);

    JOptionPane.showMessageDialog(
            this,
            scroll,
            "Jobs",
            JOptionPane.PLAIN_MESSAGE
    );
}

    private void showStudents(String jobId) {

        List<StudentData> students = dao.getAcceptedStudents(jobId);

        String[] cols = {"Enrollment", "Name"};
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
                "Placed Students",
                JOptionPane.PLAIN_MESSAGE);
    }
}