/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class JobRequestPanel extends JPanel {

    JTextField jobIdField, jobFieldField;
    JComboBox<String> locationDropdown;
    JButton createBtn;

    JPanel listPanel;

    CompanyData company;
    JobRequestDAO dao;

    public JobRequestPanel(CompanyData company) {

        this.company = company;
        this.dao = new JobRequestDAO();

        setLayout(new BorderLayout());

        // TOP FORM
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        jobIdField = new JTextField();
        jobFieldField = new JTextField();
        String[] states = {
    "Andhra Pradesh", "Arunachal Pradesh", "Assam", "Bihar",
    "Chhattisgarh", "Goa", "Gujarat", "Haryana",
    "Himachal Pradesh", "Jharkhand", "Karnataka", "Kerala",
    "Madhya Pradesh", "Maharashtra", "Manipur", "Meghalaya",
    "Mizoram", "Nagaland", "Odisha", "Punjab",
    "Rajasthan", "Sikkim", "Tamil Nadu", "Telangana",
    "Tripura", "Uttar Pradesh", "Uttarakhand", "West Bengal",
    "Delhi", "Jammu & Kashmir", "Ladakh"
};

locationDropdown = new JComboBox<>(states);
        createBtn = new JButton("Create Job Request");

        formPanel.setBorder(BorderFactory.createTitledBorder("Create Job"));

        formPanel.add(new JLabel("Job ID"));
        formPanel.add(jobIdField);

        formPanel.add(new JLabel("Job Profile"));
        formPanel.add(jobFieldField);

        formPanel.add(new JLabel("Location"));
        formPanel.add(locationDropdown);

        formPanel.add(new JLabel(""));
        formPanel.add(createBtn);

        add(formPanel, BorderLayout.NORTH);

        // LIST PANEL (cards)
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(listPanel);
        add(scroll, BorderLayout.CENTER);

        // BUTTON ACTION
        createBtn.addActionListener(e -> createJob());

        loadJobs();
    }

    private void createJob() {

        String jobId = jobIdField.getText().trim();
        String field = jobFieldField.getText().trim();
        String location = (String) locationDropdown.getSelectedItem();

        if (jobId.isEmpty() || field.isEmpty() || location.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields required");
            return;
        }

        JobRequest job = new JobRequest(
                jobId,
                company.getCompanyId(),
                field,
                location,
                "PENDING"
        );

        if (dao.createJob(job)) {
JOptionPane.showMessageDialog(this, "Job Created Successfully!");
            clearFields();
            loadJobs();
        } else {
            JOptionPane.showMessageDialog(this, "Job ID must be unique");
        }
    }

    private void loadJobs() {

        listPanel.removeAll();

        List<JobRequest> jobs = dao.getJobsByCompany(company.getCompanyId());

for (JobRequest job : jobs) {

    JPanel card = createCard(job);

    // 🔴 wrapper to center card
    JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
    wrapper.setOpaque(false); // keep background clean

    wrapper.add(card);

    listPanel.add(wrapper);
    listPanel.add(Box.createRigidArea(new Dimension(0, 15)));
}
        listPanel.revalidate();
        listPanel.repaint();
    }

private JPanel createCard(JobRequest job) {

    JPanel card = new JPanel();
    card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

    card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
    ));

    card.setBackground(Color.WHITE);

    card.setMaximumSize(new Dimension(350, 150));
    card.setPreferredSize(new Dimension(350, 150));

    JLabel id = new JLabel("Job ID: " + job.getJobId());
    JLabel field = new JLabel("Field: " + job.getJobField());
    JLabel location = new JLabel("Location: " + job.getLocation());
    JLabel status = new JLabel("Status: " + job.getStatus());

    if (job.getStatus().equals("APPROVED")) {
        status.setForeground(new Color(0, 128, 0));
    } else if (job.getStatus().equals("REJECTED")) {
        status.setForeground(Color.RED);
    } else {
        status.setForeground(new Color(204, 153, 0));
    }

    // UI layout (ONLY BASIC INFO)
    card.add(id);
    card.add(Box.createRigidArea(new Dimension(0, 5)));
    card.add(field);
    card.add(Box.createRigidArea(new Dimension(0, 5)));
    card.add(location);
    card.add(Box.createRigidArea(new Dimension(0, 5)));
    card.add(status);

    return card;
}

    private void clearFields() {
        jobIdField.setText("");
        jobFieldField.setText("");
        locationDropdown.setSelectedIndex(0);
    }
}