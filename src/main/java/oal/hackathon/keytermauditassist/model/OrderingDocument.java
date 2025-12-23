package oal.hackathon.keytermauditassist.model;

public class OrderingDocument {
    private String odNumber;
    private String classifiedValue;
    private String updatedBy;
    private String keytermName;
    private String status;
    private String createdDate;
    private String lastModified;

    // Constructors
    public OrderingDocument() {}

    public OrderingDocument(String odNumber, String classifiedValue, String updatedBy,
                            String keytermName, String status, String createdDate, String lastModified) {
        this.odNumber = odNumber;
        this.classifiedValue = classifiedValue;
        this.updatedBy = updatedBy;
        this.keytermName = keytermName;
        this.status = status;
        this.createdDate = createdDate;
        this.lastModified = lastModified;
    }

    // Getters and Setters
    public String getOdNumber() { return odNumber; }
    public void setOdNumber(String odNumber) { this.odNumber = odNumber; }

    public String getClassifiedValue() { return classifiedValue; }
    public void setClassifiedValue(String classifiedValue) { this.classifiedValue = classifiedValue; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }

    public String getKeytermName() { return keytermName; }
    public void setKeytermName(String keytermName) { this.keytermName = keytermName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }

    public String getLastModified() { return lastModified; }
    public void setLastModified(String lastModified) { this.lastModified = lastModified; }
}
