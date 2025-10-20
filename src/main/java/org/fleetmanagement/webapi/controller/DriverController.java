package org.fleetmanagement.webapi.controller;

import org.fleetmanagement.domaininterface.inputboundary.DriverInputBoundary;
import org.fleetmanagement.domaininterface.inputds.DriverInputDS;
import org.fleetmanagement.domaininterface.outputds.DriverOutPutDS;
import org.fleetmanagement.webapi.presenter.DriverPresenter;
import org.fleetmanagement.webapi.viewmodel.DriverViewModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/driver")
public class DriverController {
    private DriverInputBoundary driverInputBoundary;
    private DriverPresenter driverPresenter;

    public DriverController(
            DriverInputBoundary driverInputBoundary,
            DriverPresenter driverPresenter) {
        this.driverInputBoundary = driverInputBoundary;
        this.driverPresenter = driverPresenter;
    }
    @PostMapping("/add")
    public ResponseEntity<?> addDriver(@RequestBody DriverInputDS driverInPutDS) {
        DriverOutPutDS driverOutPutDS = driverInputBoundary.addDriver(driverInPutDS);
        driverPresenter.displayDriver(driverOutPutDS);
        DriverViewModel driverViewModel = driverPresenter.getDriverViewModel();
        return ResponseEntity.ok(driverViewModel);
    }
    @PostMapping("/update")
    public ResponseEntity<?> updateDriver(@RequestBody DriverInputDS driverInPutDS) {
        DriverOutPutDS driverOutPutDS = driverInputBoundary.updateDriver(driverInPutDS);
        driverPresenter.displayDriver(driverOutPutDS);
        DriverViewModel driverViewModel = driverPresenter.getDriverViewModel();
        return ResponseEntity.ok(driverViewModel);
    }
    @GetMapping("/viewAll")
    public ResponseEntity<?> getAllDrivers() {
        List<DriverOutPutDS> driverOutPutDSList = driverInputBoundary.getAllDrivers();
        driverPresenter.displayDriverList(driverOutPutDSList);
        List<DriverViewModel> driverViewModelList = driverPresenter.getDriverViewModelList();
        return ResponseEntity.ok(driverViewModelList);
    }
    @GetMapping("/ViewByLicenseNumber")
    public ResponseEntity<?> getDriverByLicenseNumber(@RequestBody String licenseNumber) {
        DriverOutPutDS driverOutPutDS = driverInputBoundary.getDriverByLicenseNumber(licenseNumber);
        driverPresenter.displayDriver(driverOutPutDS);
        DriverViewModel driverViewModel = driverPresenter.getDriverViewModel();
        return ResponseEntity.ok(driverViewModel);
    }
    @PostMapping("/activate")
    public ResponseEntity<?> activateDriver(String licenseNumber) {
        DriverOutPutDS driverOutPutDS = driverInputBoundary.activateDriver(licenseNumber);
        driverPresenter.displayDriver(driverOutPutDS);
        DriverViewModel driverViewModel = driverPresenter.getDriverViewModel();
        return ResponseEntity.ok(driverViewModel);
    }
    @PostMapping("/deactivate")
    public ResponseEntity<?> deactivateDriver(String licenseNumber) {
        DriverOutPutDS driverOutPutDS = driverInputBoundary.deactivateDriver(licenseNumber);
        driverPresenter.displayDriver(driverOutPutDS);
        DriverViewModel driverViewModel = driverPresenter.getDriverViewModel();
        return ResponseEntity.ok(driverViewModel);
    }
    @PostMapping("/delete")
    public ResponseEntity<?> deleteDriver(@RequestBody String licenseNumber) {
        driverInputBoundary.deleteDriver(licenseNumber);
        return ResponseEntity.ok("Driver deleted successfully");
    }

}
