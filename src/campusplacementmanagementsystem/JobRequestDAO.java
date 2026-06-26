/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import java.util.List;
import java.util.ArrayList;

public class JobRequestDAO {
    Connection conn;

    public JobRequestDAO() {
        try {
            conn = DBConnection.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // INSERT
    public boolean createJob(JobRequest job) {
        String query = "INSERT INTO job_requests (job_id, company_id, job_field, location, status) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, job.getJobId());
            ps.setString(2, job.getCompanyId());
            ps.setString(3, job.getJobField());
            ps.setString(4, job.getLocation());
            ps.setString(5, "PENDING");

            return ps.executeUpdate() > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Job ID already exists!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // GET COMPANY JOBS
    public List<JobRequest> getJobsByCompany(String companyId) {
        List<JobRequest> list = new ArrayList<>();
        String query = "SELECT * FROM job_requests WHERE company_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, companyId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new JobRequest(
                    rs.getString("job_id"),
                    rs.getString("company_id"), 
                    rs.getString("job_field"),
                    rs.getString("location"),
                    rs.getString("status")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ADMIN VIEW ALL
public List<JobRequest> getAllJobs() {

    List<JobRequest> list = new ArrayList<>();

    String query = "SELECT j.*, c.company_name FROM job_requests j JOIN company c ON j.company_id = c.company_id";

    try (PreparedStatement ps = conn.prepareStatement(query);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            JobRequest job = new JobRequest(
                    rs.getString("job_id"),
                    rs.getString("company_id"),
                    rs.getString("job_field"),
                    rs.getString("location"),
                    rs.getString("status")
            );

            // ✅ set company name correctly
            job.setCompanyName(rs.getString("company_name"));

            list.add(job);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return list;
}

    // UPDATE STATUS
    public boolean updateStatus(String jobId, String status) {
        String query = "UPDATE job_requests SET status=? WHERE job_id=?";

        try (PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, status);
            ps.setString(2, jobId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public List<JobRequest> getApprovedJobs() {

    List<JobRequest> list = new ArrayList<>();

    String query = "SELECT * FROM job_requests WHERE status='APPROVED'";

    try (PreparedStatement ps = conn.prepareStatement(query);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            list.add(new JobRequest(
                    rs.getString("job_id"),
                    rs.getString("company_id"),
                    rs.getString("job_field"),
                    rs.getString("location"),
                    rs.getString("status")
            ));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return list;
}

}