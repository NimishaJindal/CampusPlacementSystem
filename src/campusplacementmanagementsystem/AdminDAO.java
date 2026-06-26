/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class AdminDAO {

    public boolean login(String email, String password) {

        boolean isValid = false;

        try {
            Connection con = DBConnection.getConnection();

            // DEBUG: print what user entered
            System.out.println("Entered Email: " + email);
            System.out.println("Entered Password: " + password);

            String query = "SELECT * FROM admin WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email.trim());
            ps.setString(2, password.trim());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("LOGIN SUCCESS (DB MATCH FOUND)");
                isValid = true;
            } else {
                System.out.println("LOGIN FAILED (NO MATCH)");
            }

            // OPTIONAL DEBUG: print all DB records
            System.out.println("\n--- DATABASE CONTENT ---");
            PreparedStatement ps2 = con.prepareStatement("SELECT * FROM admin");
            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {
                System.out.println(
                    rs2.getString("email") + " | " + rs2.getString("password")
                );
            }
            System.out.println("------------------------\n");
            con.close();
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
        return isValid;
    }
    // 🔴 COUNT STUDENTS
public int getStudentCount() {

    int count = 0;

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT COUNT(*) FROM student_full"; // ✅ your table
        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            count = rs.getInt(1);
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return count;
}

// 🔴 COUNT COMPANIES
public int getCompanyCount() {

    int count = 0;

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT COUNT(*) FROM company"; // ⚠️ verify table name
        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            count = rs.getInt(1);
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return count;
}
}
