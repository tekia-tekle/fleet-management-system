package org.fleetmanagement.domain.services;

import org.fleetmanagement.domain.model.Vehicle;

import java.util.HashMap;
import java.util.Map;

import static org.fleetmanagement.domain.services.validationServices.*;

public class VehicleManagementServices {
    private Map<String, Vehicle> vehicles;
    public VehicleManagementServices() {
        this.vehicles = new HashMap<>();
    }

    public Vehicle addVehicle(
                           String plateNumber,
                           String make,
                           String model,
                           int seatingCapacity) {
        validateString(plateNumber, "Plate number");
        validateString(make, "Make");
        validateString(model, "Model");
        validateInteger(seatingCapacity, "Seating capacity");

        Vehicle vehicle = new Vehicle(plateNumber, make, model, seatingCapacity);
        vehicles.put(vehicle.getPlateNumber(), vehicle);
        return vehicle;
    }
    public Vehicle getVehicle(String plateNumber) {
        validateString(plateNumber, "Plate number");

        Vehicle vehicle = vehicles.get(plateNumber);
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle with plate number " + plateNumber + " not found.");
        }
        return vehicle;
    }
    public void removeVehicle(String plateNumber) {
        validateString(plateNumber, "Plate number");
        vehicles.remove(plateNumber);
    }
    public Vehicle updateVehicle(String plateNumber,
                              String make,
                              String model,
                              int seatingCapacity) {
        validateString(plateNumber, "Plate number");
        validateString(make, "Make");
        validateString(model, "Model");
        validateInteger(seatingCapacity, "Seating capacity");

        Vehicle vehicle = getVehicle(plateNumber);
        vehicle.setMake(make);
        vehicle.setModel(model);
        vehicle.setSeatingCapacity(seatingCapacity);
        vehicles.put(plateNumber, vehicle);
        return vehicle;
    }
    public Map<String, Vehicle> getVehicles() {
        return vehicles;
    }
}
