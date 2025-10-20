package org.fleetmanagement.persistence.entity;

import jakarta.persistence.*;
import org.fleetmanagement.domain.model.DriverStatus;
import org.fleetmanagement.domain.model.UserRole;
@Entity
@Table(name = "driver")
public class DriverEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Embedded
    private EmbeddableContactDetail contactDetail;
    @Column(name = "license_number", unique = true, nullable = false)
    private String licenseNumber;
    @Enumerated(EnumType.STRING)
    @Column(name = "driver_status", nullable = false)
    private DriverStatus status;
    private boolean isAvailable;
    @Enumerated(EnumType.STRING)
    @Column(name = "user_role", nullable = false)
    private UserRole userRole;
    public DriverEntity() {}

    public DriverEntity(Long id,
                        EmbeddableContactDetail contactDetail,
                        String licenseNumber,
                        DriverStatus status,
                        boolean isAvailable,
                        UserRole userRole) {
        this.id = id;
        this.contactDetail = contactDetail;
        this.licenseNumber = licenseNumber;
        this.status = status;
        this.isAvailable = isAvailable;
        this.userRole = userRole;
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
    public boolean getIsAvailable() {
        return isAvailable;
    }
    public void setIsAvailable(boolean isAvailable) {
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
        return "DriverEntity [id=" + id + ", contactDetail=" + contactDetail + ", licenseNumber=" + licenseNumber + ", status=" + status + ", isAvailable=" + isAvailable + ", userRole=" + userRole + "]";
    }
}
