package org.fleetmanagement.persistence.repositoryimplementation;

import org.fleetmanagement.domain.model.Vehicle;
import org.fleetmanagement.domain.model.VehicleStatus;
import org.fleetmanagement.domaininterface.repository.VehicleRepository;
import org.fleetmanagement.persistence.entity.VehicleEntity;
import org.fleetmanagement.persistence.jparepository.SpringDataVehicleRepository;
import org.fleetmanagement.persistence.mapper.VehicleMapper;

import java.util.List;
import java.util.Optional;

import static org.fleetmanagement.persistence.mapper.VehicleMapper.toDomain;
import static org.fleetmanagement.persistence.mapper.VehicleMapper.toEntity;

public class JpaVehicleRepository implements VehicleRepository {
    private SpringDataVehicleRepository springDataVehicleRepository;
    public JpaVehicleRepository(SpringDataVehicleRepository springDataVehicleRepository) {
        this.springDataVehicleRepository = springDataVehicleRepository;
    }
    @Override
    public Vehicle save(Vehicle vehicle) {
        VehicleEntity vehicleEntity = toEntity(vehicle);
        VehicleEntity savedEntity = springDataVehicleRepository.save(vehicleEntity);
        return toDomain(savedEntity);
    }

    @Override
    public Vehicle update(Vehicle vehicle) {
            Optional<VehicleEntity> existingEntityOpt = springDataVehicleRepository.findByPlateNumber(vehicle.getPlateNumber());
            if (existingEntityOpt.isPresent()) {
                VehicleEntity existingEntity = existingEntityOpt.get();
                // Update fields
                existingEntity.setModel(vehicle.getModel());
                existingEntity.setPlateNumber(vehicle.getPlateNumber());
                existingEntity.setStatus(vehicle.getStatus());

                VehicleEntity updatedEntity = springDataVehicleRepository.save(existingEntity);
                return toDomain(updatedEntity);
            }
        return null;
    }

    @Override
    public Optional<Vehicle> findById(Long id) {
        return springDataVehicleRepository.findById(id).map(VehicleMapper::toDomain);
    }

    @Override
    public Optional<Vehicle> findByPlateNumber(String plateNumber) {
        return springDataVehicleRepository.findByPlateNumber(plateNumber).map(VehicleMapper::toDomain);
    }
    @Override
    public List<Vehicle> findByVehicleStatus(VehicleStatus vehicleStatus) {
        return springDataVehicleRepository.findByStatus(vehicleStatus)
                .stream()
                .map(VehicleMapper::toDomain)
                .toList();
    }
    @Override
    public void deleteById(Long id) {
        springDataVehicleRepository.deleteById(id);
    }

    @Override
    public void deleteByPlateNumber(String plateNumber) {
        springDataVehicleRepository.deleteByPlateNumber(plateNumber);
    }
    @Override
    public void deleteByVehicleStatus(VehicleStatus vehicleStatus) {
        springDataVehicleRepository.deleteByStatus(vehicleStatus);
    }

    @Override
    public List<Vehicle> findAll() {
        return springDataVehicleRepository.findAll()
                .stream()
                .map(VehicleMapper::toDomain)
                .toList();
    }
    @Override
    public void deleteAll() {
        springDataVehicleRepository.deleteAll();
    }
}
