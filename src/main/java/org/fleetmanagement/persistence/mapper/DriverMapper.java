package org.fleetmanagement.persistence.mapper;

import org.fleetmanagement.domain.model.Driver;
import org.fleetmanagement.persistence.entity.DriverEntity;

import static org.fleetmanagement.persistence.mapper.ContactDetailMapper.toDomainContactDetail;
import static org.fleetmanagement.persistence.mapper.ContactDetailMapper.toEmbeddable;

public class DriverMapper {
    public static DriverEntity toEntity(Driver driver) {
        if (driver == null) {
            return null;
        }
        DriverEntity entity = new DriverEntity();
        if (driver.getId() != null) {
            entity.setId(driver.getId());
        }
        entity.setContactDetail(toEmbeddable(driver.getContactDetail()));
        entity.setLicenseNumber(driver.getLicenseNumber());
        entity.setStatus(driver.getStatus());
        entity.setIsAvailable(driver.isAvailable());
        entity.setUserRole(driver.getUserRole());

        return entity;
    }
    public static Driver toDomain(DriverEntity entity) {
        if (entity == null) {
            return null;
        }

        Driver driver = new Driver(
                toDomainContactDetail(entity.getContactDetail()),
                entity.getLicenseNumber()
        );

        driver.setId(entity.getId());
        driver.setStatus(entity.getStatus());
        driver.setAvailable(entity.getIsAvailable());
        driver.setUserRole(entity.getUserRole());

        return driver;
    }
}
