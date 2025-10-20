package org.fleetmanagement.domaininterface.repository;

import org.fleetmanagement.domain.model.Driver;
import org.fleetmanagement.domain.model.UserRole;

import java.util.List;
import java.util.Optional;

public interface DriverRepository {
    Driver save(Driver driver);
    Driver update(Driver driver);
    Optional<Driver> findById(Long id);
    Optional<Driver> findByLicenseNumber(String licenseNumber);
    Optional<Driver> findByPhoneNumber(String phoneNumber);
    List<Driver> findAll();
    void deleteById(String id);
    void deleteByLicenseNumber(String licenseNumber);
    void deleteByPhoneNumber(String phoneNumber);
    void deleteAll();
}
