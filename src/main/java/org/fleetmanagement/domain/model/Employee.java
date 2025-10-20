package org.fleetmanagement.domain.model;

import java.util.List;

public class Employee {
    private Long id;
    private ContactDetail contactDetail;
    private String department;
    private String position;
    private String email;
    private String licenseNumber;
    private List<UserRole> userRoles;
    public Employee() {}
    public Employee(
            ContactDetail contactDetail,
            String department,
            String position,
            String email,
            List<UserRole> userRoles) {
        this.contactDetail = contactDetail;
        this.department = department;
        this.position = position;
        this.email = email;
        this.userRoles = userRoles;
        validateRoles(userRoles);
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public void setContactDetail(ContactDetail contactDetail) { this.contactDetail = contactDetail; }
    public ContactDetail getContactDetail() { return contactDetail; }
    public void setDepartment(String department) { this.department = department; }
    public String getDepartment() { return department; }
    public void setPosition(String position) { this.position = position; }
    public String getPosition() { return position; }
    public void setEmail(String email) { this.email = email; }
    public String getEmail() { return email; }
    public void setUserRoles(List<UserRole> userRoles) { this.userRoles = userRoles; }
    public List<UserRole> getUserRoles() { return userRoles; }
    public void validateRoles(List<UserRole> userRoles) {
        if (userRoles == null || userRoles.isEmpty()) {
            throw new IllegalArgumentException("A user must have at least one role assigned.");
        }

        boolean isAdmin = userRoles.contains(UserRole.ADMIN);
        boolean isReceptionist = userRoles.contains(UserRole.RECEPTIONIST);
        boolean isDriver = userRoles.contains(UserRole.DRIVER);
        boolean isEmployee = userRoles.contains(UserRole.EMPLOYEE);

        // Rule 1: Admin cannot be combined with any other role
        if (isAdmin && userRoles.size() > 1) {
            throw new IllegalArgumentException("Admin role cannot be combined with other roles.");
        }

        // Rule 2: Receptionist cannot be combined with any other role
        if (isReceptionist && userRoles.size() > 1) {
            throw new IllegalArgumentException("Receptionist role cannot be combined with other roles.");
        }

        // Rule 3: If user has more than two roles or invalid mix
        if (userRoles.size() > 2) {
            throw new IllegalArgumentException("User cannot have more than two roles.");
        }
        // Rule 4: Only Driver + Employee combo is allowed (if two roles)
        if (userRoles.size() == 2 && !(isDriver && isEmployee)) {
            throw new IllegalArgumentException("Only Driver and Employee roles can be combined.");
        }
    }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public String getLicenseNumber() { return licenseNumber; }

    // to String Method

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", contactDetail=" + contactDetail +
                ", department='" + department + '\'' +
                ", position='" + position + '\'' +
                ", email='" + email + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", userRoles=" + userRoles +
                '}';
    }
}
