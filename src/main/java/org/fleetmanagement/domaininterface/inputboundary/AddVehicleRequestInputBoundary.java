package org.fleetmanagement.domaininterface.inputboundary;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domaininterface.inputds.CreateVehicleRequestInputDS;
import org.fleetmanagement.domaininterface.outputds.VehicleRequestOutPutDS;

import java.util.List;

public interface AddVehicleRequestInputBoundary {
    VehicleRequestOutPutDS createVehicleRequest(CreateVehicleRequestInputDS vehicleRequestInputDS);
    VehicleRequestOutPutDS updateVehicleRequest(CreateVehicleRequestInputDS vehicleRequestInputDS);
    VehicleRequestOutPutDS cancelVehicleRequest(ContactDetail requesterContactDetail);
    List<VehicleRequestOutPutDS>getVehicleRequestsByContactDetail(ContactDetail contactDetail);
    List<VehicleRequestOutPutDS> getAllVehicleRequests();
    VehicleRequestOutPutDS getVehicleRequestByRequestNumber(String requestNumber);
}
