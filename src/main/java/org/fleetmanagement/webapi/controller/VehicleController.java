package org.fleetmanagement.webapi.controller;

import org.fleetmanagement.domaininterface.inputboundary.VehicleInputBoundary;
import org.fleetmanagement.domaininterface.inputds.VehicleInputDS;
import org.fleetmanagement.domaininterface.outputds.VehicleOutPutDS;
import org.fleetmanagement.webapi.presenter.VehiclePresenter;
import org.fleetmanagement.webapi.viewmodel.VehicleViewModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

    private VehicleInputBoundary vehicleInputBoundary;
    private VehiclePresenter vehiclePresenter;

    public VehicleController(VehicleInputBoundary vehicleInputBoundary, VehiclePresenter vehiclePresenter) {
        this.vehicleInputBoundary = vehicleInputBoundary;
        this.vehiclePresenter = vehiclePresenter;
    }
    @PostMapping("/create")
    public ResponseEntity<?> createVehicle(VehicleInputDS vehicleInputDS) {
        VehicleOutPutDS vehicleOutPutDS = vehicleInputBoundary.addVehicle(vehicleInputDS);
        vehiclePresenter.displayVehicleDetail(vehicleOutPutDS);
        VehicleViewModel vehicleViewModel = vehiclePresenter.getVehicleViewModel();
        return ResponseEntity.ok(vehicleViewModel);

    }
    @PostMapping("/update")
    public ResponseEntity<?> updateVehicle(VehicleInputDS vehicleInputDS) {
        VehicleOutPutDS updatedVehicleOutPutDs = vehicleInputBoundary.updateVehicle(vehicleInputDS);
        vehiclePresenter.displayVehicleDetail(updatedVehicleOutPutDs);
        VehicleViewModel vehicleViewModel = vehiclePresenter.getVehicleViewModel();
        return ResponseEntity.ok(vehicleViewModel);
    }

    @PostMapping("/delete")
    public ResponseEntity<?> deleteVehicle(String plateNumber) {
        vehicleInputBoundary.removeVehicle(plateNumber);
        return ResponseEntity.ok("Vehicle deleted successfully");
    }
    @GetMapping("/viewByPlateNumber")
    public ResponseEntity<?> getVehicleByLicensePlate(String plateNumber) {
        VehicleOutPutDS vehicleOutPutDS = vehicleInputBoundary.getVehicleByPlateNumber(plateNumber);
        vehiclePresenter.displayVehicleDetail(vehicleOutPutDS);
        VehicleViewModel vehicleViewModel = vehiclePresenter.getVehicleViewModel();
        return ResponseEntity.ok(vehicleViewModel);
    }
    @GetMapping("/viewAll")
    public ResponseEntity<?> viewAvailableVehicles() {
        List<VehicleOutPutDS> vehicleOutPutDSList = vehicleInputBoundary.viewAllVehicles();
        vehiclePresenter.displayVehicleDetailsList(vehicleOutPutDSList);
        List<VehicleViewModel> vehicleViewModelList = vehiclePresenter.getVehicleViewModelList();
        return ResponseEntity.ok(vehicleViewModelList);
    }

}
