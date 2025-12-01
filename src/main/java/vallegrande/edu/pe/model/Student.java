package vallegrande.edu.pe.model;

import java.sql.Date;
import java.sql.Timestamp;

public class Student {
    private int id;
    private int parentId;
    private String firstName;
    private String lastName;
    private Date dob;
    private String gender;
    private String allergies;
    private String medicalInfo;
    private String parentIdFront;
    private String parentIdBack;
    private String birthCertificate;
    private String studentPhoto;
    private byte[] studentPhotoData;
    private String studentPhotoType;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public Student() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getParentId() { return parentId; }
    public void setParentId(int parentId) { this.parentId = parentId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public Date getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getAllergies() { return allergies; }
    public void setAllergies(String allergies) { this.allergies = allergies; }

    public String getMedicalInfo() { return medicalInfo; }
    public void setMedicalInfo(String medicalInfo) { this.medicalInfo = medicalInfo; }

    public String getParentIdFront() { return parentIdFront; }
    public void setParentIdFront(String parentIdFront) { this.parentIdFront = parentIdFront; }

    public String getParentIdBack() { return parentIdBack; }
    public void setParentIdBack(String parentIdBack) { this.parentIdBack = parentIdBack; }

    public String getBirthCertificate() { return birthCertificate; }
    public void setBirthCertificate(String birthCertificate) { this.birthCertificate = birthCertificate; }

    public String getStudentPhoto() { return studentPhoto; }
    public void setStudentPhoto(String studentPhoto) { this.studentPhoto = studentPhoto; }

    public byte[] getStudentPhotoData() { return studentPhotoData; }
    public void setStudentPhotoData(byte[] studentPhotoData) { this.studentPhotoData = studentPhotoData; }

    public String getStudentPhotoType() { return studentPhotoType; }
    public void setStudentPhotoType(String studentPhotoType) { this.studentPhotoType = studentPhotoType; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }
    
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
