package org.fleetmanagement.persistence.repositoryimplementation;

import org.fleetmanagement.domain.model.Driver;
import org.fleetmanagement.domaininterface.repository.DriverRepository;
import org.fleetmanagement.persistence.entity.DriverEntity;
import org.fleetmanagement.persistence.jparepository.SpringDataDriverRepository;
import org.fleetmanagement.persistence.mapper.DriverMapper;

import java.util.List;
import java.util.Optional;

import static org.fleetmanagement.persistence.mapper.ContactDetailMapper.toEmbeddable;
import static org.fleetmanagement.persistence.mapper.DriverMapper.toDomain;
import static org.fleetmanagement.persistence.mapper.DriverMapper.toEntity;

public class JpaDriverRepository implements DriverRepository {
    private SpringDataDriverRepository springDataDriverRepository;
    public JpaDriverRepository(SpringDataDriverRepository springDataDriverRepository) {
        this.springDataDriverRepository = springDataDriverRepository;
    }
    @Override
    public Driver save(Driver driver) {
        DriverEntity driverEntity = toEntity(driver);
        DriverEntity savedEntity = springDataDriverRepository.save(driverEntity);
        return toDomain(savedEntity);
    }

    @Override
    public Driver update(Driver driver) {
        if (driver.getLicenseNumber() == null || driver.getLicenseNumber().isEmpty()){
            throw new IllegalArgumentException("License number is required");
        }

        Optional<DriverEntity> existingEntityOpt = springDataDriverRepository.findByLicenseNumber(driver.getLicenseNumber());
        if (existingEntityOpt.isEmpty()) {
            throw new IllegalArgumentException("Driver not found");
        }
        DriverEntity existingEntity = existingEntityOpt.get();
        // update fields

        existingEntity.setContactDetail(toEmbeddable(driver.getContactDetail()));
        existingEntity.setLicenseNumber(driver.getLicenseNumber());
        existingEntity.setStatus(driver.getStatus());
        existingEntity.setIsAvailable(driver.isAvailable());
        existingEntity.setUserRole(driver.getUserRole());
        DriverEntity updatedEntity = springDataDriverRepository.save(existingEntity);
        return toDomain(updatedEntity);

    }

    @Override
    public Optional<Driver> findById(Long id) {
        return springDataDriverRepository.findById(id).map(DriverMapper::toDomain);
    }

    @Override
    public Optional<Driver> findByLicenseNumber(String licenseNumber) {
        return springDataDriverRepository.findByLicenseNumber(licenseNumber).map(DriverMapper::toDomain);
    }
    @Override
    public Optional<Driver> findByPhoneNumber(String phoneNumber) {
        return springDataDriverRepository.findByContactDetail_PhoneNumber(phoneNumber).map(DriverMapper::toDomain);
    }
    @Override
    public List<Driver> findAll() {
        return springDataDriverRepository.findAll().stream().map(DriverMapper::toDomain).toList();
    }
    @Override
    public void deleteById(String id) {
        springDataDriverRepository.deleteById(Long.parseLong(id));
    }

    @Override
    public void deleteByLicenseNumber(String licenseNumber) {
        springDataDriverRepository.deleteByLicenseNumber(licenseNumber);
    }

    @Override
    public void deleteByPhoneNumber(String phoneNumber) {
        springDataDriverRepository.deleteByContactDetail_PhoneNumber(phoneNumber);
    }

    @Override
    public void deleteAll() {
        springDataDriverRepository.deleteAll();
    }
}
