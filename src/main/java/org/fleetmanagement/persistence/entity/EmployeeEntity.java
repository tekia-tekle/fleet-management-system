package org.fleetmanagement.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import org.fleetmanagement.domain.model.UserRole;

import java.util.List;
@Entity
@Table(name = "employee")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Embedded
    private EmbeddableContactDetail contactDetail;
    @Column(name = "department", nullable = false)
    private String department;
    @Column(name = "position", nullable = false)
    private String position;
    @Email
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    private boolean isActive;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "employee_roles",
            joinColumns = @JoinColumn(name = "employee_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private List<UserRole> userRoles;
    @Column(name = "license_number", nullable = true)
    private String licenseNumber;
    public EmployeeEntity() {}
    public EmployeeEntity(Long id,
                          EmbeddableContactDetail contactDetail,
                          String department,
                          String position,
                          String email,
                          boolean isActive,
                          List<UserRole> userRoles) {
        this.id = id;
        this.contactDetail = contactDetail;
        this.department = department;
        this.position = position;
        this.email = email;
        this.isActive = isActive;
        this.userRoles = userRoles;
    }
    // Getters and Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public EmbeddableContactDetail getContactDetail() {
        return contactDetail;
    }
    public void setContactDetail(EmbeddableContactDetail contactDetail) {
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
    public boolean getIsActive() {
        return isActive;
    }
    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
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
        return "EmployeeEntity [id=" + id + ", contactDetail=" + contactDetail + ", department=" + department + ", position=" + position + ", email=" + email + ", isActive=" + isActive + ", userRoles=" + userRoles + "]";
    }
}
