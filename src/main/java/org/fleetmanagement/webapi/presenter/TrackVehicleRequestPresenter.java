package org.fleetmanagement.webapi.presenter;

import org.fleetmanagement.domaininterface.outputboundary.TrackVehicleRequestOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.VehicleRequestOutPutDS;
import org.fleetmanagement.webapi.viewmodel.VehicleRequestViewModel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TrackVehicleRequestPresenter implements TrackVehicleRequestOutputBoundary {
    private VehicleRequestViewModel trackedVehicleRequestViewModel;
    private List<VehicleRequestViewModel> trackedVehicleRequestViewModelList;
    @Override
    public void presentTrackVehicleResponse(VehicleRequestOutPutDS response) {
        this.trackedVehicleRequestViewModel = new VehicleRequestViewModel();
        trackedVehicleRequestViewModel.setRequestNumber(response.getRequestNumber());
        trackedVehicleRequestViewModel.setRequesterContactDetail(response.getRequesterContactDetail());
        trackedVehicleRequestViewModel.setPassengerContactDetails(response.getPassengerContactDetails());
        trackedVehicleRequestViewModel.setPickupLocation(response.getPickupLocation());
        trackedVehicleRequestViewModel.setDestination(response.getDestination());
        trackedVehicleRequestViewModel.setPurpose(response.getPurpose());
        trackedVehicleRequestViewModel.setStartTime(response.getStartTime());
        trackedVehicleRequestViewModel.setEndTime(response.getEndTime());
        trackedVehicleRequestViewModel.setReturnTime(response.getReturnTime());
        trackedVehicleRequestViewModel.setNumberOfPassengers(response.getNumberOfPassengers());
        trackedVehicleRequestViewModel.setSpecialRequirements(response.getSpecialRequirements());
        trackedVehicleRequestViewModel.setPriority(response.getPriority());
        trackedVehicleRequestViewModel.setStatus(response.getStatus());
        trackedVehicleRequestViewModel.setCreatedAt(response.getCreatedAt());
        trackedVehicleRequestViewModel.setAssignedPlateNumber(response.getAssignedPlateNumber());
        trackedVehicleRequestViewModel.setAssignedDriverContactDetail(response.getAssignedDriverContactDetail());
        trackedVehicleRequestViewModel.setApproverContactDetail(response.getApproverContactDetail());
        trackedVehicleRequestViewModel.setApprovedAt(response.getApprovedAt());
        trackedVehicleRequestViewModel.setReason(response.getReason());
    }

    @Override
    public void presentTrackVehicleRequestResponses(List<VehicleRequestOutPutDS> responses) {
        this.trackedVehicleRequestViewModelList = new ArrayList<>();
        for (VehicleRequestOutPutDS response : responses) {
            VehicleRequestViewModel vehicleRequestViewModel = new VehicleRequestViewModel();
            vehicleRequestViewModel.setRequestNumber(response.getRequestNumber());
            vehicleRequestViewModel.setRequesterContactDetail(response.getRequesterContactDetail());
            vehicleRequestViewModel.setPassengerContactDetails(response.getPassengerContactDetails());
            vehicleRequestViewModel.setPickupLocation(response.getPickupLocation());
            vehicleRequestViewModel.setDestination(response.getDestination());
            vehicleRequestViewModel.setPurpose(response.getPurpose());
            vehicleRequestViewModel.setStartTime(response.getStartTime());
            vehicleRequestViewModel.setEndTime(response.getEndTime());
            vehicleRequestViewModel.setReturnTime(response.getReturnTime());
            vehicleRequestViewModel.setNumberOfPassengers(response.getNumberOfPassengers());
            vehicleRequestViewModel.setSpecialRequirements(response.getSpecialRequirements());
            vehicleRequestViewModel.setPriority(response.getPriority());
            vehicleRequestViewModel.setStatus(response.getStatus());
            vehicleRequestViewModel.setCreatedAt(response.getCreatedAt());
            vehicleRequestViewModel.setAssignedPlateNumber(response.getAssignedPlateNumber());
            vehicleRequestViewModel.setAssignedDriverContactDetail(response.getAssignedDriverContactDetail());
            vehicleRequestViewModel.setApproverContactDetail(response.getApproverContactDetail());
            vehicleRequestViewModel.setApprovedAt(response.getApprovedAt());
            vehicleRequestViewModel.setReason(response.getReason());
            trackedVehicleRequestViewModelList.add(vehicleRequestViewModel);
        }
    }
    public VehicleRequestViewModel getTrackedVehicleRequestViewModel() {
        return trackedVehicleRequestViewModel;
    }
    public List<VehicleRequestViewModel> getTrackedVehicleRequestViewModelList() {
        return trackedVehicleRequestViewModelList;
    }
}
