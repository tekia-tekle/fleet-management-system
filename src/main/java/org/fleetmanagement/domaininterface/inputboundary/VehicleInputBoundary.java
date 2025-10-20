package org.fleetmanagement.domaininterface.inputboundary;

import org.fleetmanagement.domaininterface.inputds.VehicleInputDS;
import org.fleetmanagement.domaininterface.outputds.VehicleOutPutDS;

import java.util.List;

public interface VehicleInputBoundary {
    VehicleOutPutDS addVehicle(VehicleInputDS vehicleInputDS);
    VehicleOutPutDS updateVehicle(VehicleInputDS vehicleInputDS);
    void removeVehicle(String plateNumber);
    VehicleOutPutDS getVehicleByPlateNumber(String plateNumber);
    List<VehicleOutPutDS> viewAllVehicles();
}
