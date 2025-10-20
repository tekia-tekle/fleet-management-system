package org.fleetmanagement.domaininterface.inputboundary;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domaininterface.outputds.VehicleRequestOutPutDS;

import java.util.List;

public interface TrackVehicleRequestInputBoundary {
    VehicleRequestOutPutDS trackVehicleRequest(String requestNumber, ContactDetail trackerContactDetail);
    VehicleRequestOutPutDS getTrackedRequestByRequestNumber(String requestNumber);
    List<VehicleRequestOutPutDS> getAllTrackedRequests();

}
