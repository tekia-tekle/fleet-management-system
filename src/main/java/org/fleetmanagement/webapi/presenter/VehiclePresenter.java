package org.fleetmanagement.webapi.presenter;

import org.fleetmanagement.domaininterface.outputboundary.VehicleOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.VehicleOutPutDS;
import org.fleetmanagement.webapi.viewmodel.VehicleViewModel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class VehiclePresenter implements VehicleOutputBoundary {
    private VehicleViewModel vehicleViewModel;
    private List<VehicleViewModel> vehicleViewModelList;
    public VehiclePresenter() {}
    @Override
    public void displayVehicleDetail(VehicleOutPutDS vehicleOutPutDS) {

        this.vehicleViewModel = new VehicleViewModel();
        vehicleViewModel.setPlateNumber(vehicleOutPutDS.getPlateNumber());
        vehicleViewModel.setMake(vehicleOutPutDS.getMake());
        vehicleViewModel.setModel(vehicleOutPutDS.getModel());
        vehicleViewModel.setStatus(vehicleOutPutDS.getStatus().name());
        vehicleViewModel.setMileage(vehicleOutPutDS.getMileage());
        vehicleViewModel.setFuelLevel(vehicleOutPutDS.getFuelLevel());
        vehicleViewModel.setSeatingCapacity(vehicleOutPutDS.getSeatingCapacity());
    }

    @Override
    public void displayVehicleDetailsList(List<VehicleOutPutDS> vehicleOutPutDSList) {
        this.vehicleViewModelList = new ArrayList<>();
        for (VehicleOutPutDS vehicleOutPutDS : vehicleOutPutDSList) {
            VehicleViewModel vehicleViewModel = new VehicleViewModel();
            vehicleViewModel.setPlateNumber(vehicleOutPutDS.getPlateNumber());
            vehicleViewModel.setMake(vehicleOutPutDS.getMake());
            vehicleViewModel.setModel(vehicleOutPutDS.getModel());
            vehicleViewModel.setStatus(vehicleOutPutDS.getStatus().name());
            vehicleViewModel.setMileage(vehicleOutPutDS.getMileage());
            vehicleViewModel.setFuelLevel(vehicleOutPutDS.getFuelLevel());
            vehicleViewModel.setSeatingCapacity(vehicleOutPutDS.getSeatingCapacity());
            this.vehicleViewModelList.add(vehicleViewModel);
        }
    }

    public VehicleViewModel getVehicleViewModel() {
        return vehicleViewModel;
    }

    public List<VehicleViewModel> getVehicleViewModelList() {
        return vehicleViewModelList;
    }

}
