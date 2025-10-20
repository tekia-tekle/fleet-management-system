package org.fleetmanagement.domaininterface.repository;

import org.fleetmanagement.domain.model.Vehicle;
import org.fleetmanagement.domain.model.VehicleStatus;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository {
    Vehicle save(Vehicle vehicle);
    Vehicle update(Vehicle vehicle);
    Optional<Vehicle> findById(Long id);
    Optional<Vehicle> findByPlateNumber(String plateNumber);
    List<Vehicle> findByVehicleStatus(VehicleStatus vehicleStatus);
    void deleteById(Long id);
    void deleteByPlateNumber(String plateNumber);
    void deleteByVehicleStatus(VehicleStatus vehicleStatus);
    void deleteAll();
    List<Vehicle> findAll();

}
