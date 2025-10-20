package org.fleetmanagement.domain.model;

public class Driver {
    private Long id;
    private ContactDetail contactDetail;
    private String licenseNumber;
    private DriverStatus status;
    private boolean isAvailable;
    private UserRole userRole;
    public Driver() {}
    public Driver(ContactDetail contactDetail, String licenseNumber) {
        this.contactDetail = contactDetail;
        this.licenseNumber = licenseNumber;
        this.status = DriverStatus.AVAILABLE; // default status
        this.userRole = UserRole.DRIVER; // default role
        this.isAvailable = true; // default availability
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public void setAvailable(boolean available) { this.isAvailable = available; }
    public boolean isAvailable() { return isAvailable; }
    public void setContactDetail(ContactDetail contactDetail) { this.contactDetail = contactDetail; }
    public ContactDetail getContactDetail() { return contactDetail; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public String getLicenseNumber() { return licenseNumber; }
    public void setStatus(DriverStatus status) { this.status = status; }
    public DriverStatus getStatus() { return status; }
    public void setUserRole(UserRole userRole) { this.userRole = userRole; }
    public UserRole getUserRole() { return userRole; }

    // to String Method

    @Override
    public String toString() {
        return "Driver{" +
                "id=" + id +
                ", contactDetail=" + contactDetail +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", status=" + status +
                ", isAvailable=" + isAvailable +
                ", userRole=" + userRole +
                '}';
    }
}
