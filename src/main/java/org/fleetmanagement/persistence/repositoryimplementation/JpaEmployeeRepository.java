package org.fleetmanagement.persistence.repositoryimplementation;

import org.fleetmanagement.domain.model.Employee;
import org.fleetmanagement.domain.model.UserRole;
import org.fleetmanagement.domaininterface.repository.EmployeeRepository;
import org.fleetmanagement.persistence.entity.EmployeeEntity;
import org.fleetmanagement.persistence.jparepository.SpringDataEmployeeRepository;
import org.fleetmanagement.persistence.mapper.EmployeeMapper;

import java.util.List;
import java.util.Optional;

import static org.fleetmanagement.persistence.mapper.ContactDetailMapper.toEmbeddable;
import static org.fleetmanagement.persistence.mapper.EmployeeMapper.toDomain;
import static org.fleetmanagement.persistence.mapper.EmployeeMapper.toEntity;

public class JpaEmployeeRepository implements EmployeeRepository {
    private SpringDataEmployeeRepository springDataEmployeeRepository;
    public JpaEmployeeRepository(SpringDataEmployeeRepository springDataEmployeeRepository) {
        this.springDataEmployeeRepository = springDataEmployeeRepository;
    }
    @Override
    public Employee save(Employee employee) {
        EmployeeEntity employeeEntity = toEntity(employee);
        EmployeeEntity savedEntity = springDataEmployeeRepository.save(employeeEntity);

        return toDomain(savedEntity);
    }

    @Override
    public Employee update(Employee employee) {
        Optional<EmployeeEntity> optionalEmployeeEntity = springDataEmployeeRepository.findByContactDetail_PhoneNumber(employee.getContactDetail().getPhoneNumber());
        if (optionalEmployeeEntity.isPresent()) {
            EmployeeEntity employeeEntity = optionalEmployeeEntity.get();
            employeeEntity.setDepartment(employee.getDepartment());
            employeeEntity.setPosition(employee.getPosition());
            employeeEntity.setContactDetail(toEmbeddable(employee.getContactDetail()));
            employeeEntity.setUserRoles(employee.getUserRoles());

            EmployeeEntity updatedEntity = springDataEmployeeRepository.save(employeeEntity);
            return toDomain(updatedEntity);
        }
        return null;
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return springDataEmployeeRepository.findById(id).map(EmployeeMapper::toDomain);
    }

    @Override
    public Optional<Employee> findByEmail(String email) {
        return springDataEmployeeRepository.findByEmail(email).map(EmployeeMapper::toDomain);
    }

    @Override
    public Optional<Employee> findByPhoneNumber(String phoneNumber) {
        return springDataEmployeeRepository.findByContactDetail_PhoneNumber(phoneNumber).map(EmployeeMapper::toDomain);
    }

    @Override
    public List<Employee> findByUserRole(UserRole userRole) {
        return springDataEmployeeRepository.findByUserRoles(userRole.name())
                .stream()
                .map(EmployeeMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        springDataEmployeeRepository.deleteById(id);
    }

    @Override
    public void deleteByEmail(String email) {
        springDataEmployeeRepository.deleteByEmail(email);
    }

    @Override
    public void deleteByPhoneNumber(String phoneNumber) {
        springDataEmployeeRepository.deleteByContactDetail_PhoneNumber(phoneNumber);
    }

    @Override
    public void deleteByUserRole(UserRole userRole) {
        List<EmployeeEntity> employees = springDataEmployeeRepository.findByUserRoles(userRole.name());
        springDataEmployeeRepository.deleteAll(employees);
    }

    @Override
    public List<Employee> findAll() {
        return springDataEmployeeRepository.findAll().stream().map(EmployeeMapper::toDomain).toList();
    }

    @Override
    public void deleteAll() {
        springDataEmployeeRepository.deleteAll();
    }
}
