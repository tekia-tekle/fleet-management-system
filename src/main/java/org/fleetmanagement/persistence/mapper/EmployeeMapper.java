package org.fleetmanagement.persistence.mapper;

import org.fleetmanagement.domain.model.Employee;
import org.fleetmanagement.persistence.entity.EmployeeEntity;

import static org.fleetmanagement.persistence.mapper.ContactDetailMapper.toDomainContactDetail;
import static org.fleetmanagement.persistence.mapper.ContactDetailMapper.toEmbeddable;
public class EmployeeMapper {
    public static EmployeeEntity toEntity(Employee employee) {
        if (employee == null) {
            return null;
        }

        EmployeeEntity entity = new EmployeeEntity();
        if (employee.getId() != null) {
            entity.setId(employee.getId());
        }
        entity.setContactDetail(toEmbeddable(employee.getContactDetail()));
        entity.setDepartment(employee.getDepartment());
        entity.setPosition(employee.getPosition());
        entity.setEmail(employee.getEmail());
        entity.setUserRoles(employee.getUserRoles());
        entity.setLicenseNumber(employee.getLicenseNumber());
        return entity;
    }
    public static Employee toDomain(EmployeeEntity entity) {
        if (entity == null) {
            return null;
        }

        Employee employee = new Employee(
                toDomainContactDetail(entity.getContactDetail()),
                entity.getDepartment(),
                entity.getPosition(),
                entity.getEmail(),
                entity.getUserRoles()
        );
        employee.setId(entity.getId());
        employee.setLicenseNumber(entity.getLicenseNumber());
        return employee;
    }
}