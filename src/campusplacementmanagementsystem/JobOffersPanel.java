/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.List;



public class JobOffersPanel extends JPanel {

    JPanel listPanel;
    ApplicationDAO dao;
    StudentData student;

    public JobOffersPanel(StudentData student) {

        this.student = student;
        dao = new ApplicationDAO();

        setLayout(new BorderLayout());

        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(new Color(245,245,245));

        add(new JScrollPane(listPanel), BorderLayout.CENTER);

        loadJobs();
    }

    private void loadJobs() {

        listPanel.removeAll();

        List<JobRequest> jobs = dao.getApprovedOffers(student.getEnrollment());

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
    card.setPreferredSize(new Dimension(350,150));

    card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(10,15,10,15)
    ));

    JPanel info = new JPanel(new GridLayout(3,1));
    info.setOpaque(false);

    info.add(new JLabel("Job ID: " + job.getJobId()));
    info.add(new JLabel("Field: " + job.getJobField()));
    info.add(new JLabel("Location: " + job.getLocation()));

    card.add(info, BorderLayout.CENTER);

    JButton acceptBtn = new JButton("Accept");
    JButton rejectBtn = new JButton("Reject");

    acceptBtn.setBackground(new Color(39,174,96));
    rejectBtn.setBackground(new Color(231,76,60));

    acceptBtn.setForeground(Color.BLACK);
    rejectBtn.setForeground(Color.BLACK);

    // ✅ STEP A — GET STATUS
    String status = job.getOfferStatus();
    if (status == null) status = "";

    // ✅ STEP B — APPLY UI STATE
    if ("Accepted".equals(status)) {

acceptBtn.setText("Accepted");
acceptBtn.setBackground(new Color(149,165,166));
acceptBtn.setForeground(Color.BLACK);

        rejectBtn.setEnabled(true);

    } else if ("Rejected".equals(status)) {

        rejectBtn.setText("Rejected");
        rejectBtn.setBackground(new Color(149,165,166));
        rejectBtn.setForeground(Color.BLACK);

        acceptBtn.setEnabled(true);
    }

    // ✅ STEP C — ACCEPT BUTTON
    acceptBtn.addActionListener(e -> {

        String currentStatus = job.getOfferStatus();
        if (currentStatus != null && !currentStatus.isEmpty()) return;

        if (dao.hasAcceptedOffer(student.getEnrollment())) {
            JOptionPane.showMessageDialog(this,
                    "You already accepted a job!");
            return;
        }

        boolean updated = dao.updateOfferStatus(
                job.getJobId(),
                student.getEnrollment(),
                "Accepted"
        );

        if (updated) {
            job.setOfferStatus("Accepted"); // 🔥 update object
            loadJobs(); // 🔥 refresh UI
        }
    });

    // ✅ STEP D — REJECT BUTTON
    rejectBtn.addActionListener(e -> {

        String currentStatus = job.getOfferStatus();
        if (currentStatus != null && !currentStatus.isEmpty()) return;

        boolean updated = dao.updateOfferStatus(
                job.getJobId(),
                student.getEnrollment(),
                "Rejected"
        );

        if (updated) {
            job.setOfferStatus("Rejected"); // 🔥 update object
            loadJobs(); // 🔥 refresh UI
        }
    });

    JPanel btnPanel = new JPanel();
    btnPanel.setOpaque(false);
    btnPanel.add(acceptBtn);
    btnPanel.add(rejectBtn);

    card.add(btnPanel, BorderLayout.SOUTH);

    return card;
}
}