/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class AdminStatisticsPanel extends JPanel {

    AdminDAO dao;

    public AdminStatisticsPanel() {

        dao = new AdminDAO();

        setLayout(new FlowLayout(FlowLayout.CENTER, 40, 50));
        setBackground(new Color(245,245,245));

        int studentCount = dao.getStudentCount();
        int companyCount = dao.getCompanyCount();

        add(createCard("Students Registered", studentCount));
        add(createCard("Companies Registered", companyCount));
    }

    private JPanel createCard(String title, int count) {

        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(250,150));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(15,15,15,15)
        ));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel countLabel = new JLabel(String.valueOf(count), SwingConstants.CENTER);
        countLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        countLabel.setForeground(new Color(41,128,185));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(countLabel, BorderLayout.CENTER);

        return card;
    }
}