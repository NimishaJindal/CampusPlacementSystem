/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    public boolean login(String email, String password) {

        boolean isValid = false;

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM student WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, email.trim());
            ps.setString(2, password.trim());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("STUDENT LOGIN SUCCESS");
                isValid = true;
            } else {
                System.out.println("STUDENT LOGIN FAILED");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isValid;
    }

    public boolean register(String enroll, String first, String last, String email, String password) {

        boolean isInserted = false;

        try {
            Connection con = DBConnection.getConnection();
            // 🔹 CHECK duplicate
String checkQuery = "SELECT * FROM student WHERE email=? OR enrollment=?";
PreparedStatement checkPs = con.prepareStatement(checkQuery);
checkPs.setString(1, email);
checkPs.setString(2, enroll);

ResultSet rs = checkPs.executeQuery();

if (rs.next()) {
    System.out.println("USER ALREADY EXISTS");
    return false;
}

            String query = "INSERT INTO student (enrollment, first_name, last_name, email, password) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, enroll);
            ps.setString(2, first);
            ps.setString(3, last);
            ps.setString(4, email);
            ps.setString(5, password);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("STUDENT REGISTERED");
                isInserted = true;
            }

            con.close();

        } catch (Exception e) {
            System.out.println("REGISTER ERROR: " + e.getMessage());
        }

        return isInserted;
    }
        public boolean exists(String enrollment) {

    boolean found = false;

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT 1 FROM student_full WHERE enrollment=?";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, enrollment);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            found = true;
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return found;
}
    
    public boolean saveStudent(StudentData s) {

    boolean isSaved = false;
        try {

            // 🚫 Prevent duplicate submission
            if (exists(s.getEnrollment())) {
                System.out.println("ALREADY SUBMITTED");
                return false;
            }

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO student_full VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            int i = 1;

            // ===== BASIC INFO =====
            ps.setString(i++, s.getEnrollment());
            ps.setString(i++, s.getFirstName());
            ps.setString(i++, s.getLastName());
            ps.setString(i++, s.getAddress());
            ps.setString(i++, s.getState());
            ps.setString(i++, s.getPhone());
            ps.setString(i++, s.getDob());

            // ===== CLASS X =====
            ps.setString(i++, s.getxBoard());
            ps.setString(i++, s.getxSchool());
            ps.setString(i++, s.getxYear());
            ps.setString(i++, s.getxPercent());

            // ===== CLASS XII =====
            ps.setString(i++, s.getXiiBoard());
            ps.setString(i++, s.getXiiSchool());
            ps.setString(i++, s.getXiiYear());
            ps.setString(i++, s.getXiiPercent());

            // ===== GRADUATION =====
            ps.setString(i++, s.getGradCollege());
            ps.setString(i++, s.getGradDegree());
            ps.setString(i++, s.getGradYear());
            ps.setString(i++, s.getGradPercent());

            // ===== MASTERS =====
            ps.setString(i++, s.getmCollege());
            ps.setString(i++, s.getmDegree());
            ps.setString(i++, s.getmYear());
            ps.setString(i++, s.getmPercent());

            // ===== STATUS =====
            ps.setString(i++, s.getStatus());
            ps.setBoolean(i++, s.isHasBacklogs());

            // ===== SKILLS =====
            ps.setString(i++, s.getLanguages());
            ps.setString(i++, s.getTools());
            ps.setString(i++, s.getOtherSkills());

            // ===== PROJECT =====
            ps.setString(i++, s.getProjectTitle());
            ps.setString(i++, s.getProjectDescription());
            ps.setString(i++, s.getTechStack());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                isSaved = true;
                System.out.println("STUDENT DATA SAVED");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSaved;
    }
    
    public StudentData getStudentByEnrollment(String enrollment) {

    StudentData s = null;

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM student_full WHERE enrollment=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, enrollment);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            s = new StudentData();

            // BASIC
            s.setEnrollment(rs.getString("enrollment"));
            s.setFirstName(rs.getString("first_name"));
            s.setLastName(rs.getString("last_name"));
            s.setAddress(rs.getString("address"));
            s.setState(rs.getString("state"));
            s.setPhone(rs.getString("phone"));
            s.setDob(rs.getString("dob"));

            // CLASS X
            s.setxBoard(rs.getString("x_board"));
            s.setxSchool(rs.getString("x_school"));
            s.setxYear(rs.getString("x_year"));
            s.setxPercent(rs.getString("x_percent"));

            // XII
            s.setXiiBoard(rs.getString("xii_board"));
            s.setXiiSchool(rs.getString("xii_school"));
            s.setXiiYear(rs.getString("xii_year"));
            s.setXiiPercent(rs.getString("xii_percent"));

            // GRAD
            s.setGradCollege(rs.getString("grad_college"));
            s.setGradDegree(rs.getString("grad_degree"));
            s.setGradYear(rs.getString("grad_year"));
            s.setGradPercent(rs.getString("grad_percent"));

            // MASTERS
            s.setmCollege(rs.getString("m_college"));
            s.setmDegree(rs.getString("m_degree"));
            s.setmYear(rs.getString("m_year"));
            s.setmPercent(rs.getString("m_percent"));

            // STATUS
            s.setStatus(rs.getString("status"));
            s.setHasBacklogs(rs.getBoolean("backlogs"));

            // SKILLS
            s.setLanguages(rs.getString("languages"));
            s.setTools(rs.getString("tools"));
            s.setOtherSkills(rs.getString("other_skills"));

            // PROJECT
            s.setProjectTitle(rs.getString("project_title"));
            s.setProjectDescription(rs.getString("project_description"));
            s.setTechStack(rs.getString("tech_stack"));
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return s;
}
    public String getEnrollmentByEmail(String email) {

    String enrollment = null;

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT enrollment FROM student WHERE email=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, email);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            enrollment = rs.getString("enrollment");
        }

        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return enrollment;
}
}