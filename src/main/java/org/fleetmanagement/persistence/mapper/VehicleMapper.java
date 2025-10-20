package org.fleetmanagement.persistence.mapper;

import org.fleetmanagement.domain.model.Vehicle;
import org.fleetmanagement.persistence.entity.VehicleEntity;

public class VehicleMapper {
    public static VehicleEntity toEntity(Vehicle vehicle) {
        if (vehicle == null) {
            return null;
        }

        VehicleEntity entity = new VehicleEntity();
        if (vehicle.getId() != null) {
            entity.setId(vehicle.getId());
        }
        entity.setPlateNumber(vehicle.getPlateNumber());
        entity.setMake(vehicle.getMake());
        entity.setModel(vehicle.getModel());
        entity.setStatus(vehicle.getStatus());
        entity.setMileage(vehicle.getMileage());
        entity.setFuelLevel(vehicle.getFuelLevel());
        entity.setSeatingCapacity(vehicle.getSeatingCapacity());

        return entity;
    }
    public static Vehicle toDomain(VehicleEntity entity) {
        if (entity == null) {
            return null;
        }

        Vehicle vehicle = new Vehicle(
                entity.getPlateNumber(),
                entity.getMake(),
                entity.getModel(),
                entity.getSeatingCapacity()
        );

        vehicle.setId(entity.getId());
        vehicle.setStatus(entity.getStatus());
        vehicle.setMileage(entity.getMileage());
        vehicle.setFuelLevel(entity.getFuelLevel());

        return vehicle;
    }
}
