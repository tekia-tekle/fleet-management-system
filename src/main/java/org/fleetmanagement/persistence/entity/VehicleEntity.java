package org.fleetmanagement.persistence.entity;

import jakarta.persistence.*;
import org.fleetmanagement.domain.model.VehicleStatus;
@Entity
@Table(name = "vehicle")
public class VehicleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "plate_number", unique = true, nullable = false)
    private String plateNumber;
    private String make;                 // e.g., Toyota, Hyundai
    private String model;                // e.g., Corolla, Tucson
    @Enumerated(EnumType.STRING)
    private VehicleStatus status;        // AVAILABLE, IN_USE, UNDER_MAINTENANCE
    private double mileage;              // in kilometers
    private double fuelLevel;            // in percentage (0–100)
    private int seatingCapacity;         // total passenger capacity
    public VehicleEntity() {}

    public VehicleEntity(
            Long id,
            String plateNumber,
            String make,
            String model,
            VehicleStatus status,
            double mileage,
            double fuelLevel,
            int seatingCapacity)
    {
        this.id = id;
        this.plateNumber = plateNumber;
        this.make = make;
        this.model = model;
        this.status = status;
        this.mileage = mileage;
        this.fuelLevel = fuelLevel;
        this.seatingCapacity = seatingCapacity;
    }

    // Getters and Setters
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

    //toString Method
    @Override
    public String toString() {
        return "VehicleEntity [id=" + id + ", plateNumber=" + plateNumber + ", make=" + make + ", model=" + model + ", status=" + status + ", mileage=" + mileage + ", fuelLevel=" + fuelLevel + ", seatingCapacity=" + seatingCapacity + "]";
    }
}
