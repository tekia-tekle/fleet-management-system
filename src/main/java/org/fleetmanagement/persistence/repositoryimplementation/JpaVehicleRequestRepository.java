package org.fleetmanagement.persistence.repositoryimplementation;

import org.fleetmanagement.domain.model.*;
import org.fleetmanagement.domaininterface.repository.DriverRepository;
import org.fleetmanagement.domaininterface.repository.VehicleRepository;
import org.fleetmanagement.domaininterface.repository.VehicleRequestRepository;
import org.fleetmanagement.persistence.entity.VehicleRequestEntity;
import org.fleetmanagement.persistence.jparepository.SpringDataVehicleRequestRepository;
import org.fleetmanagement.persistence.mapper.VehicleRequestMapper;

import java.util.List;
import java.util.Optional;

import static org.fleetmanagement.persistence.mapper.VehicleRequestMapper.toDomain;
import static org.fleetmanagement.persistence.mapper.VehicleRequestMapper.toEntity;

public class JpaVehicleRequestRepository implements VehicleRequestRepository {
    private SpringDataVehicleRequestRepository springDataVehicleRequestRepository;
    private VehicleRepository vehicleRepository;
    private DriverRepository driverRepository;
    public JpaVehicleRequestRepository(SpringDataVehicleRequestRepository springDataVehicleRequestRepository) {
        this.springDataVehicleRequestRepository = springDataVehicleRequestRepository;
    }
    @Override
    public VehicleRequest save(VehicleRequest vehicleRequest) {
        VehicleRequestEntity vehicleRequestEntity = toEntity(vehicleRequest);
        VehicleRequestEntity savedEntity = springDataVehicleRequestRepository.save(vehicleRequestEntity);
        return toDomain(savedEntity);
    }
    @Override
    public VehicleRequest update(VehicleRequest vehicleRequest) {
        if(vehicleRequest.getDriver()!= null){
            Driver driver = driverRepository.findByLicenseNumber(vehicleRequest.getDriver().getLicenseNumber()).get();
            vehicleRequest.setDriver(driver);
        }
        if (vehicleRequest.getVehicle() != null){
            Vehicle vehicle = vehicleRepository.findByPlateNumber(vehicleRequest.getVehicle().getPlateNumber()).get();

        }
        return null;
    }
    @Override
    public Optional<VehicleRequest> findById(Long id) {
        return springDataVehicleRequestRepository.findById(id).map(VehicleRequestMapper::toDomain);
    }
    @Override
    public Optional<VehicleRequest> findByRequestNumber(String requestNumber) {
        return springDataVehicleRequestRepository.findByRequestNumber(requestNumber).map(VehicleRequestMapper::toDomain);
    }
    @Override
    public List<VehicleRequest> findByRequesterContactDetail(ContactDetail contactDetail) {
        return springDataVehicleRequestRepository.findByRequesterContactDetail(contactDetail)
                .stream()
                .map(VehicleRequestMapper::toDomain)
                .toList();
    }
    @Override
    public List<VehicleRequest> findVehicleRequestsByStatus(RequestStatus status) {
        return springDataVehicleRequestRepository.findByStatus(status)
                .stream()
                .map(VehicleRequestMapper::toDomain)
                .toList();
    }
    @Override
    public void deleteByRequestNumber(String requestNumber) {
        springDataVehicleRequestRepository.deleteByRequestNumber(requestNumber);
    }
    @Override
    public void deleteByStatus(RequestStatus status) {
        springDataVehicleRequestRepository.deleteByStatus(status);
    }
    @Override
    public void deleteById(Long id) {
        springDataVehicleRequestRepository.deleteById(id);
    }
    @Override
    public void deleteAll() {
        springDataVehicleRequestRepository.deleteAll();
    }
    @Override
    public List<VehicleRequest> findAll() {
        return springDataVehicleRequestRepository.findAll()
                .stream()
                .map(VehicleRequestMapper::toDomain)
                .toList();
    }
}
