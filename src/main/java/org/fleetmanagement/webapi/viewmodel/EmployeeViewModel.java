package org.fleetmanagement.webapi.viewmodel;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.UserRole;

import java.util.List;

public class EmployeeViewModel {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String department;
    private String position;
    private String email;
    private List<String> userRoles;
    private String licenseNumber;

    public EmployeeViewModel() {
    }
    public EmployeeViewModel(String firstName, String lastName, String phoneNumber, String department, String position, String email, List<String> userRoles, String licenseNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.position = position;
        this.email = email;
        this.userRoles = userRoles;
        this.licenseNumber = licenseNumber;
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

    public List<String> getUserRoles() {
        return userRoles;
    }

    public void setUserRoles(List<String> userRoles) {
        this.userRoles = userRoles;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }
}
