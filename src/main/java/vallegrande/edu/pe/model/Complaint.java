package vallegrande.edu.pe.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Complaint {
    private int id;
    private String name;
    private String lastname;
    private String docType;
    private String documentNumber;
    private String phone;
    private String email;
    private String address;
    private String goodType;
    private BigDecimal amount;
    private String goodDescription;
    private String claimType;
    private String claimDetail;
    private String consumerRequest;
    private Timestamp createdAt;
    private String status;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }

    public String getDocType() { return docType; }
    public void setDocType(String docType) { this.docType = docType; }

    public String getDocumentNumber() { return documentNumber; }
    public void setDocumentNumber(String documentNumber) { this.documentNumber = documentNumber; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getGoodType() { return goodType; }
    public void setGoodType(String goodType) { this.goodType = goodType; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getGoodDescription() { return goodDescription; }
    public void setGoodDescription(String goodDescription) { this.goodDescription = goodDescription; }

    public String getClaimType() { return claimType; }
    public void setClaimType(String claimType) { this.claimType = claimType; }

    public String getClaimDetail() { return claimDetail; }
    public void setClaimDetail(String claimDetail) { this.claimDetail = claimDetail; }

    public String getConsumerRequest() { return consumerRequest; }
    public void setConsumerRequest(String consumerRequest) { this.consumerRequest = consumerRequest; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
