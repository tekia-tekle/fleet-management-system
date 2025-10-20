package org.fleetmanagement.usecases;

import org.fleetmanagement.domain.model.Vehicle;
import org.fleetmanagement.domain.services.VehicleManagementServices;
import org.fleetmanagement.domaininterface.inputboundary.VehicleInputBoundary;
import org.fleetmanagement.domaininterface.inputds.VehicleInputDS;
import org.fleetmanagement.domaininterface.outputboundary.VehicleOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.VehicleOutPutDS;
import org.fleetmanagement.domaininterface.repository.VehicleRepository;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.fleetmanagement.domain.services.validationServices.*;

public class VehicleUseCase implements VehicleInputBoundary {
    private VehicleManagementServices vehicleManagementServices;
    public VehicleRepository vehicleRepository;
    public VehicleOutputBoundary vehicleOutputBoundary;
    public VehicleUseCase(VehicleManagementServices vehicleManagementServices,
                          VehicleRepository vehicleRepository,
                          VehicleOutputBoundary vehicleOutputBoundary) {
        this.vehicleManagementServices = vehicleManagementServices;
        this.vehicleRepository = vehicleRepository;
        this.vehicleOutputBoundary = vehicleOutputBoundary;
    }
    @Override
    public VehicleOutPutDS addVehicle(VehicleInputDS vehicleInputDS) {
        validateVehicleInputDS(vehicleInputDS);
        Optional<Vehicle> foundVehicle = vehicleRepository.findByPlateNumber(vehicleInputDS.getPlateNumber());
        if (foundVehicle.isPresent()) {
            throw new IllegalArgumentException("Vehicle already exists");
        }
        Vehicle vehicle = vehicleManagementServices.addVehicle(vehicleInputDS.getPlateNumber(),
                                                                vehicleInputDS.getMake(),
                                                                vehicleInputDS.getModel(),
                                                                vehicleInputDS.getSeatingCapacity());
        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        VehicleOutPutDS vehicleOutPutDS = new VehicleOutPutDS(savedVehicle.getPlateNumber(),
                                                               savedVehicle.getMake(),
                                                               savedVehicle.getModel(),
                                                               savedVehicle.getStatus(),
                                                               savedVehicle.getMileage(),
                                                               savedVehicle.getFuelLevel(),
                                                               savedVehicle.getSeatingCapacity());
        vehicleOutputBoundary.displayVehicleDetail(vehicleOutPutDS);
        return vehicleOutPutDS;
    }

    @Override
    public VehicleOutPutDS updateVehicle(VehicleInputDS vehicleInputDS) {
        validateVehicleInputDS(vehicleInputDS);
        Optional<Vehicle> vehicle = vehicleRepository.findByPlateNumber(vehicleInputDS.getPlateNumber());
        if (vehicle.isPresent()) {
            vehicleManagementServices.getVehicles().put(vehicle.get().getPlateNumber(), vehicle.get());
            Vehicle updatedVehicle = vehicleManagementServices.updateVehicle(vehicle.get().getPlateNumber(),
                                                                             vehicleInputDS.getMake(),
                                                                             vehicleInputDS.getModel(),
                                                                             vehicleInputDS.getSeatingCapacity());
            Vehicle savedVehicle = vehicleRepository.update(updatedVehicle);
            VehicleOutPutDS vehicleOutPutDS = new VehicleOutPutDS(savedVehicle.getPlateNumber(),
                                                                   savedVehicle.getMake(),
                                                                   savedVehicle.getModel(),
                                                                   savedVehicle.getStatus(),
                                                                   savedVehicle.getMileage(),
                                                                   savedVehicle.getFuelLevel(),
                                                                   savedVehicle.getSeatingCapacity());
            vehicleOutputBoundary.displayVehicleDetail(vehicleOutPutDS);
            return vehicleOutPutDS;
        }
        else{
            throw new IllegalArgumentException("Vehicle not found");
        }
    }

    @Override
    public void removeVehicle(String plateNumber) {
        validateString(plateNumber, "Plate number");
        Optional<Vehicle> vehicle = vehicleRepository.findByPlateNumber(plateNumber);
        if (vehicle.isPresent()) {
            vehicleManagementServices.getVehicles().put(vehicle.get().getPlateNumber(), vehicle.get());
            vehicleManagementServices.removeVehicle(plateNumber);
             vehicleRepository.deleteByPlateNumber(vehicle.get().getPlateNumber());
        } else {
            throw new IllegalArgumentException("Vehicle not found");
        }
    }

    @Override
    public VehicleOutPutDS getVehicleByPlateNumber(String plateNumber) {
        validateString(plateNumber, "Plate number");
            Optional<Vehicle> vehicle = vehicleRepository.findByPlateNumber(plateNumber);
            if (vehicle.isPresent()) {
                Vehicle foundVehicle = vehicle.get();
                vehicleManagementServices.getVehicles().put(foundVehicle.getPlateNumber(), foundVehicle);
                Vehicle existedVehicle = vehicleManagementServices.getVehicle(foundVehicle.getPlateNumber());
                VehicleOutPutDS vehicleOutPutDS = new VehicleOutPutDS(
                        existedVehicle.getPlateNumber(),
                        existedVehicle.getMake(),
                        existedVehicle.getModel(),
                        existedVehicle.getStatus(),
                        existedVehicle.getMileage(),
                        existedVehicle.getFuelLevel(),
                        existedVehicle.getSeatingCapacity());
                vehicleOutputBoundary.displayVehicleDetail(vehicleOutPutDS);
                return vehicleOutPutDS;
            } else {
                throw new IllegalArgumentException("Vehicle not found");
            }
    }

    @Override
    public List<VehicleOutPutDS> viewAllVehicles() {
        List<Vehicle> vehicles = vehicleRepository.findAll();
        if (vehicles.isEmpty() || vehicles == null) {
            throw new IllegalArgumentException("No vehicles found");
        }
        Map<String, Vehicle> vehiclesMap = vehicleManagementServices.getVehicles();

        // add the vehicles to the map
        vehiclesMap.putAll(vehicles.stream().collect(Collectors.toMap(Vehicle::getPlateNumber, Function.identity())));
        List<VehicleOutPutDS> vehicleOutPutDSList = new ArrayList<>();
        for (Vehicle vehicle : vehiclesMap.values()) {
            VehicleOutPutDS vehicleOutPutDS = new VehicleOutPutDS(
                    vehicle.getPlateNumber(),
                    vehicle.getMake(),
                    vehicle.getModel(),
                    vehicle.getStatus(),
                    vehicle.getMileage(),
                    vehicle.getFuelLevel(),
                    vehicle.getSeatingCapacity());
            vehicleOutPutDSList.add(vehicleOutPutDS);
        }
        vehicleOutputBoundary.displayVehicleDetailsList(vehicleOutPutDSList);
        return vehicleOutPutDSList;
    }

    public void validateVehicleInputDS(VehicleInputDS vehicleInputDS) {
        validateNotNull(vehicleInputDS, "Vehicle input data");
        validateString(vehicleInputDS.getPlateNumber(), "Plate number");
        validateString(vehicleInputDS.getMake(), "Make");
        validateString(vehicleInputDS.getModel(), "Model");
        validateInteger(vehicleInputDS.getSeatingCapacity(), "Seating capacity");
    }
}
