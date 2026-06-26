/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import javax.swing.*;
import java.awt.*;

public class BasicInfoPanel extends JPanel {

    JTextField enrollmentField, firstNameField, lastNameField, addressField, phoneField;
    JComboBox<String> stateBox, dayBox, monthBox, yearBox;
    StudentData student;

    public BasicInfoPanel(CardLayout cardLayout, JPanel parentPanel,StudentData student) {
        this.student=student;
        
        setLayout(null);
        setBackground(Color.WHITE);

        JLabel heading = new JLabel("Basic Information");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setBounds(50, 20, 300, 30);
        add(heading);

        // Enrollment
        addLabel("Enrollment No", 50, 80);
        enrollmentField = addTextField(50, 100);

        // First Name
        addLabel("First Name", 50, 140);
        firstNameField = addTextField(50, 160);

        // Last Name
        addLabel("Last Name", 50, 200);
        lastNameField = addTextField(50, 220);

        // Address
        addLabel("Address", 50, 260);
        addressField = addTextField(50, 280);

        // State Dropdown
        addLabel("State", 400, 80);
        String[] states = {
    "Andhra Pradesh","Arunachal Pradesh","Assam","Bihar","Chhattisgarh","Goa","Gujarat",
    "Haryana","Himachal Pradesh","Jharkhand","Karnataka","Kerala","Madhya Pradesh",
    "Maharashtra","Manipur","Meghalaya","Mizoram","Nagaland","Odisha","Punjab",
    "Rajasthan","Sikkim","Tamil Nadu","Telangana","Tripura","Uttar Pradesh",
    "Uttarakhand","West Bengal",
    "Andaman and Nicobar Islands","Chandigarh","Dadra and Nagar Haveli and Daman and Diu",
    "Delhi","Jammu and Kashmir","Ladakh","Lakshadweep","Puducherry"
};
        stateBox = new JComboBox<>(states);
        stateBox.setBounds(400, 100, 200, 30);
        add(stateBox);

        // Phone
        addLabel("Phone", 400, 140);
        phoneField = addTextField(400, 160);

        // DOB
        addLabel("Date of Birth", 400, 200);

        dayBox = new JComboBox<>(generateNumbers(1, 31));
        monthBox = new JComboBox<>(generateNumbers(1, 12));
        yearBox = new JComboBox<>(generateNumbers(1990, 2025));

        dayBox.setBounds(400, 220, 60, 30);
        monthBox.setBounds(470, 220, 60, 30);
        yearBox.setBounds(540, 220, 80, 30);

        add(dayBox);
        add(monthBox);
        add(yearBox);

        // Next Button
        JButton nextBtn = new JButton("Next");
        nextBtn.setBounds(500, 350, 120, 35);
        nextBtn.setBackground(new Color(41, 128, 185));
        nextBtn.setForeground(Color.WHITE);

nextBtn.addActionListener(e -> {

    // ✅ Validation
    if (enrollmentField.getText().trim().isEmpty() ||
        firstNameField.getText().trim().isEmpty() ||
        lastNameField.getText().trim().isEmpty() ||
        addressField.getText().trim().isEmpty() ||
        phoneField.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(this, "All fields are mandatory");
        return;
    }

    // Capture data
    student.setEnrollment(enrollmentField.getText());
    student.setFirstName(firstNameField.getText());
    student.setLastName(lastNameField.getText());
    student.setAddress(addressField.getText());
    student.setState((String) stateBox.getSelectedItem());
    student.setPhone(phoneField.getText());

    String dob = dayBox.getSelectedItem() + "-" +
                 monthBox.getSelectedItem() + "-" +
                 yearBox.getSelectedItem();
    student.setDob(dob);

    cardLayout.show(parentPanel, "education");
});

        add(nextBtn);
    }
    
        public void setReadOnly() {

    enrollmentField.setEditable(false);
    firstNameField.setEditable(false);
    lastNameField.setEditable(false);
    addressField.setEditable(false);
    phoneField.setEditable(false);

    stateBox.setEnabled(false);
    dayBox.setEnabled(false);
    monthBox.setEnabled(false);
    yearBox.setEnabled(false);
}
    public void loadData(StudentData s) {

    enrollmentField.setText(s.getEnrollment());
    firstNameField.setText(s.getFirstName());
    lastNameField.setText(s.getLastName());
    addressField.setText(s.getAddress());
    phoneField.setText(s.getPhone());

    stateBox.setSelectedItem(s.getState());

    if (s.getDob() != null) {
        String[] parts = s.getDob().split("-");
        if (parts.length == 3) {
            dayBox.setSelectedItem(parts[0]);
            monthBox.setSelectedItem(parts[1]);
            yearBox.setSelectedItem(parts[2]);
        }
    }
}

    private void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 200, 20);
        add(label);
    }

    private JTextField addTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 200, 30);
        add(field);
        return field;
    }

    private String[] generateNumbers(int start, int end) {
        String[] arr = new String[end - start + 1];
        for (int i = start; i <= end; i++) {
            arr[i - start] = String.valueOf(i);
        }
        return arr;
    }

}