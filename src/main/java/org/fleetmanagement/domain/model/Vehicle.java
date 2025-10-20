package org.fleetmanagement.domain.model;

import java.util.Objects;
public class Vehicle {

    private Long id;
    private String plateNumber;
    private String make;                 // e.g., Toyota, Hyundai
    private String model;                // e.g., Corolla, Tucson
    private VehicleStatus status;        // AVAILABLE, IN_USE, UNDER_MAINTENANCE
    private double mileage;              // in kilometers
    private double fuelLevel;            // in percentage (0–100)
    private int seatingCapacity;         // total passenger capacity

    public Vehicle() {
    }

    public Vehicle(
            String plateNumber,
            String make,
            String model,
            int seatingCapacity) {
        this.plateNumber = Objects.requireNonNull(plateNumber, "Plate number is required");
        this.make = make;
        this.model = model;
        this.seatingCapacity = seatingCapacity;
        this.status = VehicleStatus.AVAILABLE;
        this.fuelLevel = 100; // assume full tank by default
  }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    // to String Method

    @Override
    public String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", plateNumber='" + plateNumber + '\'' +
                ", make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", status=" + status +
                ", mileage=" + mileage +
                ", fuelLevel=" + fuelLevel +
                ", seatingCapacity=" + seatingCapacity +
                '}';
    }
}