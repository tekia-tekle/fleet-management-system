package org.fleetmanagement.domaininterface.repository;

import org.fleetmanagement.domain.model.Employee;
import org.fleetmanagement.domain.model.UserRole;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository {
    Employee save(Employee employee);
    Employee update(Employee employee);
    Optional<Employee> findById(Long id);
    Optional<Employee> findByEmail(String email);
    Optional<Employee> findByPhoneNumber(String phoneNumber);
    List<Employee> findByUserRole(UserRole userRole);
    void deleteById(Long id);
    void deleteByEmail(String email);
    void deleteByPhoneNumber(String phoneNumber);
    void deleteByUserRole(UserRole userRole);
    List<Employee> findAll();
    void deleteAll();
}
