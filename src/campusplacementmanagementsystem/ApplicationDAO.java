/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ApplicationDAO {

    Connection conn;

    public ApplicationDAO() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // APPLY
    public boolean apply(String jobId, String enrollment) {

        // DEBUG: verify enrollment is not null
        System.out.println("APPLY -> jobId: " + jobId + ", enrollment: " + enrollment);

        String query = "INSERT INTO job_applications (job_id, student_enrollment) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, jobId);
            ps.setString(2, enrollment);

            return ps.executeUpdate() > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Already applied");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // COUNT
    public int getApplicationCount(String jobId) {

        String query = "SELECT COUNT(*) FROM job_applications WHERE job_id=?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, jobId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    // GET APPLICANTS
    public List<StudentData> getApplicants(String jobId) {

        List<StudentData> list = new ArrayList<>();

        // ✅ FIX: include decision column
        String query =
            "SELECT s.*, ja.shortlisted, ja.decision FROM student_full s " +
            "JOIN job_applications ja ON s.enrollment = ja.student_enrollment " +
            "WHERE ja.job_id=?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, jobId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                StudentData s = new StudentData();

                // BASIC
                s.setEnrollment(rs.getString("enrollment"));
                s.setFirstName(rs.getString("first_name"));
                s.setLastName(rs.getString("last_name"));
                s.setShortlisted(rs.getInt("shortlisted") == 1);

                // ✅ CRITICAL FIX: use decision (DO NOT overwrite later)
                s.setStatus(rs.getString("decision"));

                s.setAddress(rs.getString("address"));
                s.setState(rs.getString("state"));
                s.setPhone(rs.getString("phone"));
                s.setDob(rs.getString("dob"));

                // X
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

                // OTHER
                s.setHasBacklogs(rs.getBoolean("backlogs"));

                // SKILLS
                s.setLanguages(rs.getString("languages"));
                s.setTools(rs.getString("tools"));
                s.setOtherSkills(rs.getString("other_skills"));

                // PROJECT
                s.setProjectTitle(rs.getString("project_title"));
                s.setProjectDescription(rs.getString("project_description"));
                s.setTechStack(rs.getString("tech_stack"));

                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // CHECK IF APPLIED
    public boolean hasApplied(String jobId, String enrollment) {

        String query = "SELECT 1 FROM job_applications WHERE job_id=? AND student_enrollment=?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, jobId);
            ps.setString(2, enrollment);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // SHORTLIST
    public boolean shortlistStudent(String jobId, String enrollment) {

        String query = "UPDATE job_applications SET shortlisted=1 WHERE job_id=? AND student_enrollment=?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, jobId);
            ps.setString(2, enrollment);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // GET SHORTLISTED JOBS FOR A STUDENT
public List<JobRequest> getShortlistedJobs(String enrollment) {

    List<JobRequest> list = new ArrayList<>();

    String query =
        "SELECT j.* FROM job_requests j " +
        "JOIN job_applications ja ON j.job_id = ja.job_id " +
        "WHERE ja.student_enrollment = ? AND ja.shortlisted = 1";

    try (PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, enrollment);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            JobRequest job = new JobRequest();

            job.setJobId(rs.getString("job_id"));
            job.setJobField(rs.getString("job_field"));
            job.setLocation(rs.getString("location"));

            list.add(job);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return list;
}

    // UPDATE DECISION
    public boolean updateDecision(String jobId, String enrollment, String decision) {

        String query = "UPDATE job_applications SET decision=? WHERE job_id=? AND student_enrollment=?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, decision);
            ps.setString(2, jobId);
            ps.setString(3, enrollment);

            int rows = ps.executeUpdate();

            // DEBUG: must be 1
            System.out.println("UPDATED ROWS = " + rows);

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

public List<StudentData> getShortlistedByJob(String jobId) {

    List<StudentData> list = new ArrayList<>();

    String query =
        "SELECT s.*, ja.shortlisted, ja.decision FROM student_full s " +
        "JOIN job_applications ja ON s.enrollment = ja.student_enrollment " +
        "WHERE ja.job_id=? AND ja.shortlisted=1";

    try (PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, jobId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            StudentData s = new StudentData();

            s.setEnrollment(rs.getString("enrollment"));
            s.setFirstName(rs.getString("first_name"));
            s.setLastName(rs.getString("last_name"));

            s.setShortlisted(rs.getInt("shortlisted") == 1);
            s.setStatus(rs.getString("decision")); // 🔥 IMPORTANT

            list.add(s);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return list;
}

public List<JobRequest> getApprovedOffers(String enrollment) {

    List<JobRequest> list = new ArrayList<>();

    String query =
        "SELECT j.*, ja.offer_status FROM job_requests j " +
        "JOIN job_applications ja ON j.job_id = ja.job_id " +
        "WHERE ja.student_enrollment=? AND ja.decision='Approved'";

    try (PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, enrollment);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            JobRequest job = new JobRequest();

            job.setJobId(rs.getString("job_id"));
            job.setJobField(rs.getString("job_field"));
            job.setLocation(rs.getString("location"));
            
            job.setOfferStatus(rs.getString("offer_status"));

            list.add(job);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return list;
}
public boolean updateOfferStatus(String jobId, String enrollment, String status) {

    // 🔥 prevent multiple accepts
    if ("Accepted".equals(status) && hasAcceptedOffer(enrollment)) {
        return false;
    }

    String query = "UPDATE job_applications SET offer_status=? WHERE job_id=? AND student_enrollment=?";

    try (PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, status);
        ps.setString(2, jobId);
        ps.setString(3, enrollment);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
public boolean hasAcceptedOffer(String enrollment) {

    String query =
        "SELECT 1 FROM job_applications WHERE student_enrollment=? AND offer_status='Accepted'";

    try (PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, enrollment);
        ResultSet rs = ps.executeQuery();

        return rs.next();

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}
public boolean canApply(String enrollment) {
    return !hasAcceptedOffer(enrollment);
}
public int getAcceptedCount(String jobId) {

    String query = "SELECT COUNT(*) FROM job_applications WHERE job_id=? AND offer_status='Accepted'";

    try (PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setString(1, jobId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) return rs.getInt(1);

    } catch (Exception e) {
        e.printStackTrace();
    }
    return 0;
}
public int getRejectedCount(String jobId) {

    String query = "SELECT COUNT(*) FROM job_applications WHERE job_id=? AND offer_status='Rejected'";

    try (PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setString(1, jobId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) return rs.getInt(1);

    } catch (Exception e) {
        e.printStackTrace();
    }
    return 0;
}
public List<StudentData> getAcceptedStudents(String jobId) {

    List<StudentData> list = new ArrayList<>();

    String query =
        "SELECT s.* FROM student_full s " +
        "JOIN job_applications ja ON s.enrollment = ja.student_enrollment " +
        "WHERE ja.job_id=? AND ja.offer_status='Accepted'";

    try (PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, jobId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            StudentData s = new StudentData();
            s.setEnrollment(rs.getString("enrollment"));
            s.setFirstName(rs.getString("first_name"));
            s.setLastName(rs.getString("last_name"));

            list.add(s);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
public List<Object[]> getPlacementData() {

    List<Object[]> list = new ArrayList<>();

    String query =
        "SELECT ja.student_enrollment, s.first_name, s.last_name, " +
        "j.job_id, c.company_name " +
        "FROM job_applications ja " +
        "JOIN student_full s ON ja.student_enrollment = s.enrollment " +
        "JOIN job_requests j ON ja.job_id = j.job_id " +
        "JOIN company c ON j.company_id = c.company_id " +
        "WHERE ja.offer_status='Accepted'";

    try (PreparedStatement ps = conn.prepareStatement(query)) {

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Object[] row = new Object[4];

            row[0] = rs.getString("student_enrollment");
            row[1] = rs.getString("first_name") + " " + rs.getString("last_name");
            row[2] = rs.getString("job_id");
            row[3] = rs.getString("company_name");

            list.add(row);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
// 1. Companies having accepted offers
public List<String> getCompaniesWithPlacements() {

    List<String> list = new ArrayList<>();

    String query =
        "SELECT DISTINCT c.company_name " +
        "FROM job_applications ja " +
        "JOIN job_requests j ON ja.job_id = j.job_id " +
        "JOIN company c ON j.company_id = c.company_id " +
        "WHERE ja.offer_status='Accepted'";

    try (PreparedStatement ps = conn.prepareStatement(query)) {
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(rs.getString("company_name"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
// 2. Jobs for a company
public List<JobRequest> getJobsByCompanyName(String companyName) {

    List<JobRequest> list = new ArrayList<>();

 String query =
    "SELECT DISTINCT j.* FROM job_requests j " +
    "JOIN company c ON j.company_id = c.company_id " +
    "JOIN job_applications ja ON j.job_id = ja.job_id " +
    "WHERE c.company_name=? AND ja.offer_status='Accepted'";

    try (PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, companyName);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            JobRequest j = new JobRequest();
            j.setJobId(rs.getString("job_id"));
            j.setJobField(rs.getString("job_field"));
            list.add(j);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

}