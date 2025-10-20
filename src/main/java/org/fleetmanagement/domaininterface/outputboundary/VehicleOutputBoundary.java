package org.fleetmanagement.domaininterface.outputboundary;

import org.fleetmanagement.domaininterface.outputds.VehicleOutPutDS;

import java.util.List;

public interface VehicleOutputBoundary {
    void displayVehicleDetail(VehicleOutPutDS vehicleOutPutDS);
    void displayVehicleDetailsList(List<VehicleOutPutDS> vehicleOutPutDSList);

}
