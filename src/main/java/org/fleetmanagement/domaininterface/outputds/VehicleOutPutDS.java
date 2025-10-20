package org.fleetmanagement.domaininterface.outputds;

import org.fleetmanagement.domain.model.VehicleStatus;

public class VehicleOutPutDS {
    private String plateNumber;
    private String make;
    private String model;
    private VehicleStatus status;
    private double mileage;
    private double fuelLevel;
    private int seatingCapacity;

    public VehicleOutPutDS(
            String plateNumber,
            String make,
            String model,
            VehicleStatus status,
            double mileage,
            double fuelLevel,
            int seatingCapacity)
    {
        this.plateNumber = plateNumber;
        this.make = make;
        this.model = model;
        this.status = status;
        this.mileage = mileage;
        this.fuelLevel = fuelLevel;
        this.seatingCapacity = seatingCapacity;
    }

    //Getters and Setters
    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public void setStatus(VehicleStatus status) {
        this.status = status;
    }

    public double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    public void setSeatingCapacity(int seatingCapacity) {
        this.seatingCapacity = seatingCapacity;
    }

}
