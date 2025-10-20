package org.fleetmanagement.domaininterface.outputds;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.DriverStatus;
import org.fleetmanagement.domain.model.UserRole;

public class DriverOutPutDS {
    private ContactDetail contactDetail;
    private String licenseNumber;
    private DriverStatus status;
    private boolean isAvailable;
    private UserRole userRole;
    public DriverOutPutDS(
            ContactDetail contactDetail,
            String licenseNumber,
            DriverStatus status,
            boolean isAvailable,
            UserRole userRole) {
        this.contactDetail = contactDetail;
        this.licenseNumber = licenseNumber;
        this.status = status;
        this.isAvailable = isAvailable;
        this.userRole = userRole;
    }

    //Getters and Setters
    public ContactDetail getContactDetail() {
        return contactDetail;
    }
    public void setContactDetail(ContactDetail contactDetail) {
        this.contactDetail = contactDetail;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    public DriverStatus getStatus() {
        return status;
    }
    public void setStatus(DriverStatus status) {
        this.status = status;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
    public UserRole getUserRole() {
        return userRole;
    }
    public void setUserRole(UserRole userRole) {
        this.userRole = userRole;
    }
    @Override
    public String toString() {
        return "DriverOutPutDS{" +
                "contactDetail=" + contactDetail +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", status=" + status +
                ", isAvailable=" + isAvailable +
                ", userRole=" + userRole +
                '}';
    }

}
