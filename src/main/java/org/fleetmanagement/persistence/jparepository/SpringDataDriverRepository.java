package org.fleetmanagement.persistence.jparepository;

import org.fleetmanagement.persistence.entity.DriverEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataDriverRepository extends JpaRepository<DriverEntity, Long> {
    Optional<DriverEntity> findByLicenseNumber(String licenseNumber);
    Optional<DriverEntity> findByContactDetail_PhoneNumber(String phoneNumber);
    void deleteByLicenseNumber(String licenseNumber);
    void deleteByContactDetail_PhoneNumber(String phoneNumber);
}
