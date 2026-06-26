/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CompanyDAO {

    // ================= LOGIN =================
    public CompanyData login(String email, String password) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM company WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                CompanyData company = new CompanyData(
                        rs.getString("company_id"),
                        rs.getString("company_name")
                );

                con.close();
                return company;
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // ================= REGISTER =================
public boolean register(String id, String name, String email, String password) {

    try {
        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO company (company_id, company_name, email, password) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, id.trim());
        ps.setString(2, name.trim());
        ps.setString(3, email.trim());
        ps.setString(4, password.trim());

        int rows = ps.executeUpdate();

        con.close();

        return rows > 0;

    } catch (java.sql.SQLIntegrityConstraintViolationException e) {
        javax.swing.JOptionPane.showMessageDialog(null,
                "Company ID or Email already exists");
    } catch (Exception e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(null,
                "Database Error: " + e.getMessage());
    }

    return false;
}
}