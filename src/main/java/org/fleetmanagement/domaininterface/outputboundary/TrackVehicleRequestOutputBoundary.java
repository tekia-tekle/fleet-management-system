package org.fleetmanagement.domaininterface.outputboundary;

import org.fleetmanagement.domaininterface.outputds.VehicleRequestOutPutDS;

import java.util.List;

public interface TrackVehicleRequestOutputBoundary {
    void presentTrackVehicleResponse(VehicleRequestOutPutDS response);
    void presentTrackVehicleRequestResponses(List<VehicleRequestOutPutDS> responses);

}
