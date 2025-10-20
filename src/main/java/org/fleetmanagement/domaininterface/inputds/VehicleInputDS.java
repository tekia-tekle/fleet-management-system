package org.fleetmanagement.domaininterface.inputds;

public class VehicleInputDS {
    private String plateNumber;
    private String make;                 // e.g., Toyota, Hyundai
    private String model;                // e.g., Corolla, Tucson
    private int seatingCapacity;
    public VehicleInputDS(String plateNumber,
                          String make,
                          String model,
                          int seatingCapacity){
        this.plateNumber = plateNumber;
        this.make = make;
        this.model = model;
        this.seatingCapacity = seatingCapacity;
    }

    public String getPlateNumber(){
        return plateNumber;
    }
    public String getMake(){
        return make;
    }
    public String getModel(){
        return model;
    }
    public int getSeatingCapacity(){
        return seatingCapacity;
    }
    public void setPlateNumber(String plateNumber){
        this.plateNumber = plateNumber;
    }
    public void setMake(String make){
        this.make = make;
    }
    public void setModel(String model){
        this.model = model;
    }
    public void setSeatingCapacity(int seatingCapacity){
        this.seatingCapacity = seatingCapacity;
    }
}
