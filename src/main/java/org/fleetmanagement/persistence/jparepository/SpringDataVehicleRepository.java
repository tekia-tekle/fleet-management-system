package org.fleetmanagement.persistence.jparepository;

import org.fleetmanagement.domain.model.VehicleStatus;
import org.fleetmanagement.persistence.entity.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataVehicleRepository extends JpaRepository<VehicleEntity, Long> {
    Optional<VehicleEntity> findByPlateNumber(String plateNumber);
    List<VehicleEntity> findByStatus(VehicleStatus vehicleStatus);
    void deleteByPlateNumber(String plateNumber);
    void deleteByStatus(VehicleStatus vehicleStatus);
}
