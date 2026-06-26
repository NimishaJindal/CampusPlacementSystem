/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package campusplacementmanagementsystem;

public class StudentData {
        // ===== BASIC INFO =====
    private String enrollment;
    private String firstName;
    private String lastName;
    private String address;
    private String state;
    private String phone;
    private String dob;

    // ===== EDUCATION =====
    private String xBoard, xSchool, xYear, xPercent;
    private String xiiBoard, xiiSchool, xiiYear, xiiPercent;
    private String gradCollege, gradDegree, gradYear, gradPercent;
    private String mCollege, mDegree, mYear, mPercent;
    private String status;
    private boolean hasBacklogs;

    // ===== SKILLS =====
    private String languages;
    private String tools;
    private String otherSkills;

    // ===== PROJECT =====
    private String projectTitle;
    private String projectDescription;
    private String techStack;
    
    private boolean shortlisted;
    
    private boolean hasOffer;

    public String getEnrollment() {
        return enrollment;
    }

    public void setEnrollment(String enrollment) {
        this.enrollment = enrollment;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getxBoard() {
        return xBoard;
    }

    public void setxBoard(String xBoard) {
        this.xBoard = xBoard;
    }

    public String getxSchool() {
        return xSchool;
    }

    public void setxSchool(String xSchool) {
        this.xSchool = xSchool;
    }

    public String getxYear() {
        return xYear;
    }

    public void setxYear(String xYear) {
        this.xYear = xYear;
    }

    public String getxPercent() {
        return xPercent;
    }

    public void setxPercent(String xPercent) {
        this.xPercent = xPercent;
    }

    public String getXiiBoard() {
        return xiiBoard;
    }

    public void setXiiBoard(String xiiBoard) {
        this.xiiBoard = xiiBoard;
    }

    public String getXiiSchool() {
        return xiiSchool;
    }

    public void setXiiSchool(String xiiSchool) {
        this.xiiSchool = xiiSchool;
    }

    public String getXiiYear() {
        return xiiYear;
    }

    public void setXiiYear(String xiiYear) {
        this.xiiYear = xiiYear;
    }

    public String getXiiPercent() {
        return xiiPercent;
    }

    public void setXiiPercent(String xiiPercent) {
        this.xiiPercent = xiiPercent;
    }

    public String getGradCollege() {
        return gradCollege;
    }

    public void setGradCollege(String gradCollege) {
        this.gradCollege = gradCollege;
    }

    public String getGradDegree() {
        return gradDegree;
    }

    public void setGradDegree(String gradDegree) {
        this.gradDegree = gradDegree;
    }

    public String getGradYear() {
        return gradYear;
    }

    public void setGradYear(String gradYear) {
        this.gradYear = gradYear;
    }

    public String getGradPercent() {
        return gradPercent;
    }

    public void setGradPercent(String gradPercent) {
        this.gradPercent = gradPercent;
    }

    public String getmCollege() {
        return mCollege;
    }

    public void setmCollege(String mCollege) {
        this.mCollege = mCollege;
    }

    public String getmDegree() {
        return mDegree;
    }

    public void setmDegree(String mDegree) {
        this.mDegree = mDegree;
    }

    public String getmYear() {
        return mYear;
    }

    public void setmYear(String mYear) {
        this.mYear = mYear;
    }

    public String getmPercent() {
        return mPercent;
    }

    public void setmPercent(String mPercent) {
        this.mPercent = mPercent;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isHasBacklogs() {
        return hasBacklogs;
    }

    public void setHasBacklogs(boolean hasBacklogs) {
        this.hasBacklogs = hasBacklogs;
    }

    public String getLanguages() {
        return languages;
    }

    public void setLanguages(String languages) {
        this.languages = languages;
    }

    public String getTools() {
        return tools;
    }

    public void setTools(String tools) {
        this.tools = tools;
    }

    public String getOtherSkills() {
        return otherSkills;
    }

    public void setOtherSkills(String otherSkills) {
        this.otherSkills = otherSkills;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public String getProjectDescription() {
        return projectDescription;
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    public String getTechStack() {
        return techStack;
    }

    public void setTechStack(String techStack) {
        this.techStack = techStack;
    }
    
    public boolean isShortlisted() {
    return shortlisted;
}

public void setShortlisted(boolean shortlisted) {
    this.shortlisted = shortlisted;
}

public boolean isHasOffer() {
    return hasOffer;
}

public void setHasOffer(boolean hasOffer) {
    this.hasOffer = hasOffer;
}
}