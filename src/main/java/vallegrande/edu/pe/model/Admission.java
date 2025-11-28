package vallegrande.edu.pe.model;

import java.sql.Date;
import java.sql.Timestamp;

public class Admission {
    private int id;
    private String parentName;
    private String parentLastname;
    private String email;
    private String docType;
    private String docNumber;
    private String phone;
    private Date parentDob;
    private String program;
    private String message;
    private String childName;
    private String childLastname;
    private Date childDob;
    private String childGender;
    private String allergies;
    private String medicalObservations;
    private Timestamp createdAt;
    private String status;
    private Integer userId;

    public Admission() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getParentName() { return parentName; }
    public void setParentName(String parentName) { this.parentName = parentName; }

    public String getParentLastname() { return parentLastname; }
    public void setParentLastname(String parentLastname) { this.parentLastname = parentLastname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDocType() { return docType; }
    public void setDocType(String docType) { this.docType = docType; }

    public String getDocNumber() { return docNumber; }
    public void setDocNumber(String docNumber) { this.docNumber = docNumber; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Date getParentDob() { return parentDob; }
    public void setParentDob(Date parentDob) { this.parentDob = parentDob; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getChildName() { return childName; }
    public void setChildName(String childName) { this.childName = childName; }

    public String getChildLastname() { return childLastname; }
    public void setChildLastname(String childLastname) { this.childLastname = childLastname; }

    public Date getChildDob() { return childDob; }
    public void setChildDob(Date childDob) { this.childDob = childDob; }

    public String getChildGender() { return childGender; }
    public void setChildGender(String childGender) { this.childGender = childGender; }

    public String getAllergies() { return allergies; }
    public void setAllergies(String allergies) { this.allergies = allergies; }

    public String getMedicalObservations() { return medicalObservations; }
    public void setMedicalObservations(String medicalObservations) { this.medicalObservations = medicalObservations; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    @Override
    public String toString() {
        return childName + " " + childLastname;
    }
}
