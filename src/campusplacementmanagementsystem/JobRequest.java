/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

public class JobRequest {
    private String jobId;
    private String companyId;
    private String jobField;
    private String location;
    private String status;
    private String companyName;
    private String offerStatus;

    public JobRequest() {
    }

    

    // Constructor
    public JobRequest(String jobId, String companyId, String jobField, String location, String status) {
        this.jobId = jobId;
        this.companyId = companyId;
        this.jobField = jobField;
        this.location = location;
        this.status = status;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getJobField() {
        return jobField;
    }

    public void setJobField(String jobField) {
        this.jobField = jobField;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
        public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    public String getOfferStatus() {
    return offerStatus;
}

public void setOfferStatus(String offerStatus) {
    this.offerStatus = offerStatus;
}
    
}
