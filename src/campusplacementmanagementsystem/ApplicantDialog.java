/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ApplicantDialog extends JDialog {

    public ApplicantDialog(List<StudentData> students) {

        setTitle("Applicants");
        setSize(400, 500);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        for (StudentData s : students) {

            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(Color.WHITE);

            card.setMaximumSize(new Dimension(320, 120));
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));

            card.add(new JLabel("Name: " + s.getFirstName() + " " + s.getLastName()));
            card.add(new JLabel("Phone: " + s.getPhone()));
            card.add(new JLabel("Degree: " + s.getGradDegree()));
            card.add(new JLabel("Skills: " + s.getLanguages()));

            panel.add(card);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        JScrollPane scroll = new JScrollPane(panel);
        add(scroll);

        setVisible(true);
    }
}