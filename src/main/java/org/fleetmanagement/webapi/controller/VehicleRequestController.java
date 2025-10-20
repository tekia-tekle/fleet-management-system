package org.fleetmanagement.webapi.controller;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.VehicleRequest;
import org.fleetmanagement.domaininterface.inputboundary.AddVehicleRequestInputBoundary;
import org.fleetmanagement.domaininterface.inputboundary.TrackVehicleRequestInputBoundary;
import org.fleetmanagement.domaininterface.inputds.CreateVehicleRequestInputDS;
import org.fleetmanagement.domaininterface.outputboundary.TrackVehicleRequestOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.VehicleRequestOutPutDS;
import org.fleetmanagement.webapi.presenter.AddVehicleRequestPresenter;
import org.fleetmanagement.webapi.presenter.TrackVehicleRequestPresenter;
import org.fleetmanagement.webapi.viewmodel.VehicleRequestViewModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicleRequest")
public class VehicleRequestController {
    private AddVehicleRequestInputBoundary addVehicleRequestInputBoundary;
    private TrackVehicleRequestInputBoundary trackVehicleRequestInputBoundary;
    private AddVehicleRequestPresenter addVehicleRequestPresenter;
    private TrackVehicleRequestPresenter trackVehicleRequestPresenter;
    public VehicleRequestController(AddVehicleRequestInputBoundary addVehicleRequestInputBoundary,
            TrackVehicleRequestInputBoundary trackVehicleRequestInputBoundary,
            AddVehicleRequestPresenter addVehicleRequestPresenter,
            TrackVehicleRequestPresenter trackVehicleRequestPresenter) {
        this.addVehicleRequestInputBoundary = addVehicleRequestInputBoundary;
        this.trackVehicleRequestInputBoundary = trackVehicleRequestInputBoundary;
        this.addVehicleRequestPresenter = addVehicleRequestPresenter;
        this.trackVehicleRequestPresenter = trackVehicleRequestPresenter;
    }
    @PostMapping("/add")
    public ResponseEntity<?> addVehicleRequest(@RequestBody CreateVehicleRequestInputDS createVehicleRequestInputDS) {
        VehicleRequestOutPutDS createdVehicleRequest = addVehicleRequestInputBoundary.createVehicleRequest(createVehicleRequestInputDS);
        addVehicleRequestPresenter.displayAddedVehicleRequest(createdVehicleRequest);
        VehicleRequestViewModel vehicleRequestViewModel = addVehicleRequestPresenter.getVehicleRequestViewModel();
        return ResponseEntity.ok(vehicleRequestViewModel);
    }
    @PostMapping("/update")
    public ResponseEntity<?> updateVehicleRequest(@RequestBody CreateVehicleRequestInputDS createVehicleRequestInputDS){
        VehicleRequestOutPutDS vehicleRequestOutPutDS = addVehicleRequestInputBoundary.updateVehicleRequest(createVehicleRequestInputDS);
        addVehicleRequestPresenter.displayAddedVehicleRequest(vehicleRequestOutPutDS);
        VehicleRequestViewModel vehicleRequestViewModel = addVehicleRequestPresenter.getVehicleRequestViewModel();
        return ResponseEntity.ok(vehicleRequestViewModel);
    }
    @GetMapping("/viewByContactDetail")
    public ResponseEntity<?> getVehicleRequestByContactDetail(@RequestBody ContactDetail contactDetail){
        List<VehicleRequestOutPutDS> vehicleRequestOutPutDSList = addVehicleRequestInputBoundary.getVehicleRequestsByContactDetail(contactDetail);
        addVehicleRequestPresenter.displayAllVehicleRequests(vehicleRequestOutPutDSList);
        List<VehicleRequestViewModel> vehicleRequestViewModelList = addVehicleRequestPresenter.getVehicleRequestViewModelList();
        return ResponseEntity.ok(vehicleRequestViewModelList);
    }
    @GetMapping("/viewByRequestNumber")
    public ResponseEntity<?> getVehicleRequestByRequestNumber(@RequestParam String requestNumber){
        VehicleRequestOutPutDS vehicleRequestOutPutDS = addVehicleRequestInputBoundary.getVehicleRequestByRequestNumber(requestNumber);
        addVehicleRequestPresenter.displayAddedVehicleRequest(vehicleRequestOutPutDS);
        VehicleRequestViewModel vehicleRequestViewModel = addVehicleRequestPresenter.getVehicleRequestViewModel();
        return ResponseEntity.ok(vehicleRequestViewModel);
    }
    @GetMapping("/viewAll")
    public ResponseEntity<?> getAllVehicleRequests(){
        List<VehicleRequestOutPutDS> vehicleRequestOutPutDSList = addVehicleRequestInputBoundary.getAllVehicleRequests();
        addVehicleRequestPresenter.displayAllVehicleRequests(vehicleRequestOutPutDSList);
        List<VehicleRequestViewModel> vehicleRequestViewModelList = addVehicleRequestPresenter.getVehicleRequestViewModelList();
        return ResponseEntity.ok(vehicleRequestViewModelList);
    }
    @PostMapping("/cancel")
    public ResponseEntity<?> cancelVehicleRequest(ContactDetail contactDetail){
        VehicleRequestOutPutDS canceledVehicleRequestOutPutDS = addVehicleRequestInputBoundary.cancelVehicleRequest(contactDetail);
        addVehicleRequestPresenter.displayAddedVehicleRequest(canceledVehicleRequestOutPutDS);
        VehicleRequestViewModel vehicleRequestViewModel = addVehicleRequestPresenter.getVehicleRequestViewModel();
        return ResponseEntity.ok(vehicleRequestViewModel);
    }

    // tracking
    @PostMapping("/track")
    public ResponseEntity<?> trackVehicleRequest(String requestNumber,ContactDetail contactDetail){
        VehicleRequestOutPutDS trackedVehicleRequestOutputDs = trackVehicleRequestInputBoundary.trackVehicleRequest(requestNumber,contactDetail);
        trackVehicleRequestPresenter.presentTrackVehicleResponse(trackedVehicleRequestOutputDs);
        VehicleRequestViewModel vehicleRequestViewModel = trackVehicleRequestPresenter.getTrackedVehicleRequestViewModel();
        return ResponseEntity.ok(vehicleRequestViewModel);
    }
    @GetMapping("/viewTrackedRequestByRequestNumber")
    public ResponseEntity<?> getTrackedRequestByRequestNumber(String requestNumber){
        VehicleRequestOutPutDS trackedVehicleRequestOutputDS = trackVehicleRequestInputBoundary.getTrackedRequestByRequestNumber(requestNumber);
        trackVehicleRequestPresenter.presentTrackVehicleResponse(trackedVehicleRequestOutputDS);
        VehicleRequestViewModel vehicleRequestViewModel = trackVehicleRequestPresenter.getTrackedVehicleRequestViewModel();
        return ResponseEntity.ok(vehicleRequestViewModel);
    }
    @GetMapping("/viewAllTrackedRequests")
    public ResponseEntity<?> getAllTrackedRequests(){
        List<VehicleRequestOutPutDS> trackedVehicleRequestOutputDSList = trackVehicleRequestInputBoundary.getAllTrackedRequests();
        trackVehicleRequestPresenter.presentTrackVehicleRequestResponses(trackedVehicleRequestOutputDSList);
        List<VehicleRequestViewModel> vehicleRequestViewModelList = trackVehicleRequestPresenter.getTrackedVehicleRequestViewModelList();
        return ResponseEntity.ok(vehicleRequestViewModelList);

    }

}
