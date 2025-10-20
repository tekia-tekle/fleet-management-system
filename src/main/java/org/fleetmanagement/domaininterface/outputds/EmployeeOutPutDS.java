package org.fleetmanagement.domaininterface.outputds;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.UserRole;

import java.util.List;

public class EmployeeOutPutDS {
    private ContactDetail contactDetail;
    private String department;
    private String position;
    private String email;
    private List<UserRole> userRoles;
    private String licenseNumber;
    public EmployeeOutPutDS(
            ContactDetail contactDetail,
            String department,
            String position,
            String email,
            List<UserRole> userRoles,
            String licenseNumber){
        this.contactDetail = contactDetail;
        this.department = department;
        this.position = position;
        this.email = email;
        this.userRoles = userRoles;
        this.licenseNumber = licenseNumber;
    }
    public ContactDetail getContactDetail() {
        return contactDetail;
    }
    public void setContactDetail(ContactDetail contactDetail) {
        this.contactDetail = contactDetail;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getPosition() {
        return position;
    }
    public void setPosition(String position) {
        this.position = position;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public List<UserRole> getUserRoles() {
        return userRoles;
    }
    public void setUserRoles(List<UserRole> userRoles) {
        this.userRoles = userRoles;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    @Override
    public String toString() {
        return "EmployeeOutPutDS{" +
                "contactDetail=" + contactDetail +
                ", department='" + department + '\'' +
                ", position='" + position + '\'' +
                ", email='" + email + '\'' +
                ", userRoles=" + userRoles +
                ", licenseNumber='" + licenseNumber + '\'' +
                '}';
    }


}
