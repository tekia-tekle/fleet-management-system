package org.fleetmanagement.webapi.viewmodel;

import org.fleetmanagement.domain.model.VehicleStatus;

public class VehicleViewModel {
    private String plateNumber;
    private String make;
    private String model;
    private String status;
    private double mileage;
    private double fuelLevel;
    private int seatingCapacity;
    public VehicleViewModel() {
    }
    public VehicleViewModel(String plateNumber, String make, String model, String status, double mileage, double fuelLevel, int seatingCapacity) {
        this.plateNumber = plateNumber;
        this.make = make;
        this.model = model;
        this.status = status;
        this.mileage = mileage;
        this.fuelLevel = fuelLevel;
        this.seatingCapacity = seatingCapacity;
    }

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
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
