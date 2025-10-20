package org.fleetmanagement.domaininterface.outputboundary;

import org.fleetmanagement.domaininterface.outputds.VehicleRequestOutPutDS;

import java.util.List;

public interface AddVehicleRequestOutputBoundary {
    void displayAddedVehicleRequest(VehicleRequestOutPutDS vehicleRequestOutPutDS);
    void displayAllVehicleRequests(List<VehicleRequestOutPutDS> vehicleRequestOutPutDSList);
}
