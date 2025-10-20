package org.fleetmanagement.webapi.viewmodel;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.DriverStatus;
import org.fleetmanagement.domain.model.UserRole;

public class DriverViewModel {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String licenseNumber;
    private String status;
    private boolean isAvailable;
    private String userRole;
    public DriverViewModel() {
    }
    public DriverViewModel(String firstName, String lastName, String phoneNumber, String licenseNumber, String status, boolean isAvailable, String userRole) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.licenseNumber = licenseNumber;
        this.status = status;
        this.isAvailable = isAvailable;
        this.userRole = userRole;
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
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    public String getUserRole() {
        return userRole;
    }
    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }
    @Override
    public String toString() {
        return "DriverViewModel [ firstName=" + firstName + ", lastName=" + lastName + ", phoneNumber="
                + phoneNumber + ", licenseNumber=" + licenseNumber + ", status=" + status + ", isAvailable="
                + isAvailable + ", userRole=" + userRole + "]";
    }
}
