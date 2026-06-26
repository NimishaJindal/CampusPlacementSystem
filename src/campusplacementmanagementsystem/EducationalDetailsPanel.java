/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class EducationalDetailsPanel extends JPanel {
    StudentData student;
    JTextField xBoard, xSchool, xPercent;
JComboBox<String> xYear;

JTextField xiiBoard, xiiSchool, xiiPercent;
JComboBox<String> xiiYear;

JTextField gradCollege, gradDegree, gradPercent;
JComboBox<String> gradYear;

JTextField mCollege, mDegree, mPercent;
JComboBox<String> mYear;

JComboBox<String> statusBox;
JRadioButton yes, no;

    public EducationalDetailsPanel(CardLayout cardLayout, JPanel parentPanel,StudentData student) {
        this.student=student;

        setLayout(null);
        setBackground(Color.WHITE);

        JLabel heading = new JLabel("Educational Details");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setBounds(50, 20, 300, 30);
        add(heading);

        int y = 70;

        // ---------- CLASS X ----------
        addSection("Class X", y);
        y += 30;

        addLabel("Board", 50, y);
        xBoard = addTextField(50, y + 20);

        addLabel("School Name", 250, y);
         xSchool = addTextField(250, y + 20);

        addLabel("Year", 450, y);
        xYear = new JComboBox<>(generateYears());
        xYear.setBounds(450, y + 20, 120, 30);
        add(xYear);

        addLabel("Percentage", 600, y);
        xPercent = addTextField(600, y + 20);

        y += 80;

        // ---------- CLASS XII ----------
        addSection("Class XII", y);
        y += 30;

        xiiBoard = addTextField(50, y + 20);
        addLabel("Board", 50, y);

        xiiSchool = addTextField(250, y + 20);
        addLabel("School Name", 250, y);

         xiiYear = new JComboBox<>(generateYears());
        xiiYear.setBounds(450, y + 20, 120, 30);
        add(xiiYear);
        addLabel("Year", 450, y);

        xiiPercent = addTextField(600, y + 20);
        addLabel("Percentage", 600, y);

        y += 80;

        // ---------- GRADUATION ----------
        addSection("Graduation", y);
        y += 30;

        gradCollege = addTextField(50, y + 20);
        addLabel("College", 50, y);

        gradDegree = addTextField(250, y + 20);
        addLabel("Degree", 250, y);

        gradYear = new JComboBox<>(generateYears());
        gradYear.setBounds(450, y + 20, 120, 30);
        add(gradYear);
        addLabel("Year", 450, y);

        gradPercent = addTextField(600, y + 20);
        addLabel("Percentage", 600, y);

        y += 80;

        // ---------- MASTERS ----------
        addSection("Masters", y);
        y += 30;

        mCollege = addTextField(50, y + 20);
        addLabel("College", 50, y);

        mDegree = addTextField(250, y + 20);
        addLabel("Degree", 250, y);

        mYear = new JComboBox<>(generateYears());
        mYear.setBounds(450, y + 20, 120, 30);
        add(mYear);
        addLabel("Year", 450, y);

        mPercent = addTextField(600, y + 20);
        addLabel("Percentage", 600, y);

        y += 60;

        // Status Dropdown
        addLabel("Status", 50, y);
        String[] statusOptions = {"Completed", "Pursuing"};
        statusBox = new JComboBox<>(statusOptions);
        statusBox.setBounds(50, y + 20, 150, 30);
        add(statusBox);

        // Backlog Toggle
        addLabel("Any Active Backlogs?", 250, y);
         yes = new JRadioButton("Yes");
        no = new JRadioButton("No");

        ButtonGroup group = new ButtonGroup();
        group.add(yes);
        group.add(no);

        yes.setBounds(250, y + 20, 60, 30);
        no.setBounds(320, y + 20, 60, 30);

        add(yes);
        add(no);

        // ---------- BUTTONS ----------
        JButton prevBtn = new JButton("Previous");
        prevBtn.setBounds(450, 500, 120, 35);
        prevBtn.setBackground(new Color(41, 128, 185));
        prevBtn.setForeground(Color.WHITE);

        JButton nextBtn = new JButton("Next");
        nextBtn.setBounds(600, 500, 120, 35);
        nextBtn.setBackground(new Color(41, 128, 185));
        nextBtn.setForeground(Color.WHITE);

        prevBtn.addActionListener(e -> cardLayout.show(parentPanel, "basic"));
        nextBtn.addActionListener(e -> {
           

            // ✅ Validation
            if (xBoard.getText().trim().isEmpty() ||
                xSchool.getText().trim().isEmpty() ||
                xPercent.getText().trim().isEmpty() ||

                xiiBoard.getText().trim().isEmpty() ||
                xiiSchool.getText().trim().isEmpty() ||
                xiiPercent.getText().trim().isEmpty() ||

                gradCollege.getText().trim().isEmpty() ||
                gradDegree.getText().trim().isEmpty() ||
                gradPercent.getText().trim().isEmpty() ||

                mCollege.getText().trim().isEmpty() ||
                mDegree.getText().trim().isEmpty() ||
                mPercent.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this, "All fields are mandatory");
                return;
            }

    // Class X
    student.setxBoard(xBoard.getText());
    student.setxSchool(xSchool.getText());
    student.setxYear((String) xYear.getSelectedItem());
    student.setxPercent(xPercent.getText());

    // Class XII
    student.setXiiBoard(xiiBoard.getText());
    student.setXiiSchool(xiiSchool.getText());
    student.setXiiYear((String) xiiYear.getSelectedItem());
    student.setXiiPercent(xiiPercent.getText());

    // Graduation
    student.setGradCollege(gradCollege.getText());
    student.setGradDegree(gradDegree.getText());
    student.setGradYear((String) gradYear.getSelectedItem());
    student.setGradPercent(gradPercent.getText());

    // Masters
    student.setmCollege(mCollege.getText());
    student.setmDegree(mDegree.getText());
    student.setmYear((String) mYear.getSelectedItem());
    student.setmPercent(mPercent.getText());

    // Status
    student.setStatus((String) statusBox.getSelectedItem());

    // Backlogs
    student.setHasBacklogs(yes.isSelected());

    // Navigate
    cardLayout.show(parentPanel, "skills");
});

        add(prevBtn);
        add(nextBtn);
    }
    public void setReadOnly() {

        xBoard.setEditable(false);
        xSchool.setEditable(false);
        xPercent.setEditable(false);
        xYear.setEnabled(false);

        xiiBoard.setEditable(false);
        xiiSchool.setEditable(false);
        xiiPercent.setEditable(false);
        xiiYear.setEnabled(false);

        gradCollege.setEditable(false);
        gradDegree.setEditable(false);
        gradPercent.setEditable(false);
        gradYear.setEnabled(false);

        mCollege.setEditable(false);
        mDegree.setEditable(false);
        mPercent.setEditable(false);
        mYear.setEnabled(false);

        statusBox.setEnabled(false);
        yes.setEnabled(false);
        no.setEnabled(false);
    }

    // ---------- LOAD DATA ----------
    public void loadData(StudentData s) {

        xBoard.setText(s.getxBoard());
        xSchool.setText(s.getxSchool());
        xPercent.setText(s.getxPercent());
        xYear.setSelectedItem(s.getxYear());

        xiiBoard.setText(s.getXiiBoard());
        xiiSchool.setText(s.getXiiSchool());
        xiiPercent.setText(s.getXiiPercent());
        xiiYear.setSelectedItem(s.getXiiYear());

        gradCollege.setText(s.getGradCollege());
        gradDegree.setText(s.getGradDegree());
        gradPercent.setText(s.getGradPercent());
        gradYear.setSelectedItem(s.getGradYear());

        mCollege.setText(s.getmCollege());
        mDegree.setText(s.getmDegree());
        mPercent.setText(s.getmPercent());
        mYear.setSelectedItem(s.getmYear());

        statusBox.setSelectedItem(s.getStatus());

        if (s.isHasBacklogs()) {
            yes.setSelected(true);
        } else {
            no.setSelected(true);
        }
    }

    private void addSection(String text, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lbl.setBounds(50, y, 200, 20);
        add(lbl);
    }

    private void addLabel(String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(x, y, 150, 20);
        add(lbl);
    }

    private JTextField addTextField(int x, int y) {
        JTextField tf = new JTextField();
        tf.setBounds(x, y, 150, 30);
        add(tf);
        return tf;
    }

private String[] generateYears() {

    int currentYear = 2025; // you can make this dynamic later
    int range = 15;        // 15 past + 15 future

    String[] years = new String[range * 2 + 1];

    int index = 0;

    for (int i = currentYear + range; i >= currentYear - range; i--) {
        years[index++] = String.valueOf(i);
    }

    return years;
}
}
