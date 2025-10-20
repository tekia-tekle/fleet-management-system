package org.fleetmanagement.persistence.jparepository;

import org.fleetmanagement.persistence.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataEmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
    Optional<EmployeeEntity> findByLicenseNumber(String licenseNumber);
    Optional<EmployeeEntity> findByContactDetail_PhoneNumber(String phoneNumber);
    Optional<EmployeeEntity> findByEmail(String email);
    List<EmployeeEntity> findByUserRoles(String userRole);
    void deleteByLicenseNumber(String licenseNumber);
    void deleteByContactDetail_PhoneNumber(String phoneNumber);
    void deleteByEmail(String email);

}
