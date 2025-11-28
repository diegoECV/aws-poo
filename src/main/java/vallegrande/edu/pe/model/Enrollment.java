package vallegrande.edu.pe.model;

import java.sql.Timestamp;

public class Enrollment {
    private int id;
    private int studentId;
    private int programId;
    private int enrollmentYear;
    private String enrollmentPeriod;
    private String status; // pending, active, inactive, rejected
    private String observations;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // Helper fields for display
    private String studentName;
    private String programName;

    public Enrollment() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getProgramId() { return programId; }
    public void setProgramId(int programId) { this.programId = programId; }

    public int getEnrollmentYear() { return enrollmentYear; }
    public void setEnrollmentYear(int enrollmentYear) { this.enrollmentYear = enrollmentYear; }

    public String getEnrollmentPeriod() { return enrollmentPeriod; }
    public void setEnrollmentPeriod(String enrollmentPeriod) { this.enrollmentPeriod = enrollmentPeriod; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getProgramName() { return programName; }
    public void setProgramName(String programName) { this.programName = programName; }
}
