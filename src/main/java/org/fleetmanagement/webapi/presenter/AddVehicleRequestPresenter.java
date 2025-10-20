package org.fleetmanagement.webapi.presenter;

import org.fleetmanagement.domaininterface.outputboundary.AddVehicleRequestOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.VehicleRequestOutPutDS;
import org.fleetmanagement.webapi.viewmodel.VehicleRequestViewModel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AddVehicleRequestPresenter implements AddVehicleRequestOutputBoundary {
    private VehicleRequestViewModel vehicleRequestViewModel;
    private List<VehicleRequestViewModel> vehicleRequestViewModelList;
    @Override
    public void displayAddedVehicleRequest(VehicleRequestOutPutDS vehicleRequestOutPutDS) {
        this.vehicleRequestViewModel = new VehicleRequestViewModel();
        vehicleRequestViewModel.setRequestNumber(vehicleRequestOutPutDS.getRequestNumber());
        vehicleRequestViewModel.setRequesterContactDetail(vehicleRequestOutPutDS.getRequesterContactDetail());
        vehicleRequestViewModel.setPassengerContactDetails(vehicleRequestOutPutDS.getPassengerContactDetails());
        vehicleRequestViewModel.setPickupLocation(vehicleRequestOutPutDS.getPickupLocation());
        vehicleRequestViewModel.setDestination(vehicleRequestOutPutDS.getDestination());
        vehicleRequestViewModel.setPurpose(vehicleRequestOutPutDS.getPurpose());
        vehicleRequestViewModel.setStartTime(vehicleRequestOutPutDS.getStartTime());
        vehicleRequestViewModel.setEndTime(vehicleRequestOutPutDS.getEndTime());
        vehicleRequestViewModel.setReturnTime(vehicleRequestOutPutDS.getReturnTime());
        vehicleRequestViewModel.setNumberOfPassengers(vehicleRequestOutPutDS.getNumberOfPassengers());
        vehicleRequestViewModel.setSpecialRequirements(vehicleRequestOutPutDS.getSpecialRequirements());
        vehicleRequestViewModel.setPriority(vehicleRequestOutPutDS.getPriority());
        vehicleRequestViewModel.setStatus(vehicleRequestOutPutDS.getStatus());
        vehicleRequestViewModel.setCreatedAt(vehicleRequestOutPutDS.getCreatedAt());
    }
    @Override
    public void displayAllVehicleRequests(List<VehicleRequestOutPutDS> vehicleRequestOutPutDSList) {
        this.vehicleRequestViewModelList = new ArrayList<>();
        for (VehicleRequestOutPutDS vehicleRequestOutPutDS : vehicleRequestOutPutDSList) {
            VehicleRequestViewModel vehicleRequestViewModel = new VehicleRequestViewModel();
            vehicleRequestViewModel.setRequestNumber(vehicleRequestOutPutDS.getRequestNumber());
            vehicleRequestViewModel.setRequesterContactDetail(vehicleRequestOutPutDS.getRequesterContactDetail());
            vehicleRequestViewModel.setPassengerContactDetails(vehicleRequestOutPutDS.getPassengerContactDetails());
            vehicleRequestViewModel.setPickupLocation(vehicleRequestOutPutDS.getPickupLocation());
            vehicleRequestViewModel.setDestination(vehicleRequestOutPutDS.getDestination());
            vehicleRequestViewModel.setPurpose(vehicleRequestOutPutDS.getPurpose());
            vehicleRequestViewModel.setStartTime(vehicleRequestOutPutDS.getStartTime());
            vehicleRequestViewModel.setEndTime(vehicleRequestOutPutDS.getEndTime());
            vehicleRequestViewModel.setReturnTime(vehicleRequestOutPutDS.getReturnTime());
            vehicleRequestViewModel.setNumberOfPassengers(vehicleRequestOutPutDS.getNumberOfPassengers());
            vehicleRequestViewModel.setSpecialRequirements(vehicleRequestOutPutDS.getSpecialRequirements());
            vehicleRequestViewModel.setPriority(vehicleRequestOutPutDS.getPriority());
            vehicleRequestViewModel.setStatus(vehicleRequestOutPutDS.getStatus());
            vehicleRequestViewModel.setCreatedAt(vehicleRequestOutPutDS.getCreatedAt());
            vehicleRequestViewModelList.add(vehicleRequestViewModel);
        }
    }
    public VehicleRequestViewModel getVehicleRequestViewModel() {
        return vehicleRequestViewModel;
    }
    public List<VehicleRequestViewModel> getVehicleRequestViewModelList() {
        return vehicleRequestViewModelList;
    }
}
