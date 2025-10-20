package org.fleetmanagement.usecases;

import org.fleetmanagement.domain.model.*;
import org.fleetmanagement.domain.services.TrackVehicleRequestServices;
import org.fleetmanagement.domaininterface.inputboundary.TrackVehicleRequestInputBoundary;
import org.fleetmanagement.domaininterface.outputboundary.TrackVehicleRequestOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.VehicleRequestOutPutDS;
import org.fleetmanagement.domaininterface.repository.DriverRepository;
import org.fleetmanagement.domaininterface.repository.EmployeeRepository;
import org.fleetmanagement.domaininterface.repository.VehicleRepository;
import org.fleetmanagement.domaininterface.repository.VehicleRequestRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static java.util.Collections.emptyList;
import static org.fleetmanagement.domain.services.validationServices.validateContactDetail;
import static org.fleetmanagement.domain.services.validationServices.validateString;

public class TrackVehicleRequestUseCase implements TrackVehicleRequestInputBoundary {
    private TrackVehicleRequestServices trackVehicleRequestServices;
    private EmployeeRepository employeeRepository;
    private DriverRepository driverRepository;
    private VehicleRepository vehicleRepository;
    private VehicleRequestRepository vehicleRequestRepository;
    private TrackVehicleRequestOutputBoundary trackVehicleRequestOutputBoundary;
    public TrackVehicleRequestUseCase(
            TrackVehicleRequestServices trackVehicleRequestServices,
            EmployeeRepository employeeRepository,
            DriverRepository driverRepository,
            VehicleRepository vehicleRepository,
            VehicleRequestRepository vehicleRequestRepository,
            TrackVehicleRequestOutputBoundary trackVehicleRequestOutputBoundary) {
        this.trackVehicleRequestServices = trackVehicleRequestServices;
        this.employeeRepository = employeeRepository;
        this.driverRepository = driverRepository;
        this.vehicleRepository = vehicleRepository;
        this.vehicleRequestRepository = vehicleRequestRepository;
        this.trackVehicleRequestOutputBoundary = trackVehicleRequestOutputBoundary;
    }

    @Override
    public VehicleRequestOutPutDS trackVehicleRequest(String requestNumber, ContactDetail trackerContactDetail) {
        validateString(requestNumber, "Request Number");
        validateContactDetail(trackerContactDetail);
        Optional<VehicleRequest> foundVehicleRequest = vehicleRequestRepository.findByRequestNumber(requestNumber);
        if (foundVehicleRequest.isEmpty()) {
            throw new IllegalArgumentException("Vehicle request with request number " + requestNumber + " not found");
        }
        VehicleRequest vehicleRequest = foundVehicleRequest.get();
        trackVehicleRequestServices.getVehicleRequests().add(vehicleRequest);
        Optional<Employee> trackerEmployee = employeeRepository.findByPhoneNumber(trackerContactDetail.getPhoneNumber());
        if (trackerEmployee.isEmpty()) {
            throw new IllegalArgumentException("Employee with phone number " + trackerContactDetail.getPhoneNumber() + " not found");
        }
        Employee tracker = trackerEmployee.get();
        trackVehicleRequestServices.getEmployees().add(tracker);
        List<Driver> drivers = driverRepository.findAll();
        //add the drivers to services
        for (Driver driver: drivers){
            trackVehicleRequestServices.getDrivers().add(driver);
        }
        List<Vehicle> vehicles = vehicleRepository.findAll();
        //add the vehicles to services
        for (Vehicle vehicle: vehicles){
            trackVehicleRequestServices.getVehicles().add(vehicle);
        }
        VehicleRequest trackVehicleRequest = trackVehicleRequestServices.trackRequest(vehicleRequest.getRequestNumber(),trackerContactDetail);
        VehicleRequest trackVehicleRequestSaved = vehicleRequestRepository.update(trackVehicleRequest);
        VehicleRequestOutPutDS vehicleRequestOutPutDS = new VehicleRequestOutPutDS(trackVehicleRequestSaved.getRequestNumber(),trackVehicleRequestSaved.getRequester().getContactDetail(),trackVehicleRequestSaved.getPassengerContactDetails(), trackVehicleRequestSaved.getPickupLocation(), trackVehicleRequestSaved.getDestination(), trackVehicleRequestSaved.getPurpose(), trackVehicleRequestSaved.getStartTime(),trackVehicleRequestSaved.getEndTime(),trackVehicleRequestSaved.getReturnTime(), trackVehicleRequestSaved.getNumberOfPassengers(), trackVehicleRequestSaved.getSpecialRequirements(), trackVehicleRequestSaved.getPriority(),trackVehicleRequestSaved.getStatus(),trackVehicleRequestSaved.getCreatedAt());
        vehicleRequestOutPutDS.setApproverContactDetail(trackerContactDetail);
        vehicleRequestOutPutDS.setAssignedPlateNumber(trackVehicleRequestSaved.getVehicle().getPlateNumber());
        vehicleRequestOutPutDS.setAssignedDriverContactDetail(trackVehicleRequestSaved.getDriver().getContactDetail());
        vehicleRequestOutPutDS.setApprovedAt(trackVehicleRequestSaved.getApprovedAt());
        trackVehicleRequestOutputBoundary.presentTrackVehicleResponse(vehicleRequestOutPutDS);
        return vehicleRequestOutPutDS;
    }
    @Override
    public VehicleRequestOutPutDS getTrackedRequestByRequestNumber(String requestNumber) {
        validateString(requestNumber, "Request Number");
        Optional<VehicleRequest> foundVehicleRequest = vehicleRequestRepository.findByRequestNumber(requestNumber);
        if (foundVehicleRequest.isEmpty()) {
            throw new IllegalArgumentException("Vehicle request with request number " + requestNumber + " not found");
        }
        VehicleRequest vehicleRequest = foundVehicleRequest.get();
        trackVehicleRequestServices.getVehicleRequests().add(vehicleRequest);
        VehicleRequest existingTrackedRequest = trackVehicleRequestServices.getTrackedRequestByRequestNumber(requestNumber);
        VehicleRequestOutPutDS vehicleRequestOutPutDS = new VehicleRequestOutPutDS(existingTrackedRequest.getRequestNumber(),existingTrackedRequest.getRequester().getContactDetail(),existingTrackedRequest.getPassengerContactDetails(), existingTrackedRequest.getPickupLocation(), existingTrackedRequest.getDestination(), existingTrackedRequest.getPurpose(), existingTrackedRequest.getStartTime(),existingTrackedRequest.getEndTime(),existingTrackedRequest.getReturnTime(), existingTrackedRequest.getNumberOfPassengers(), existingTrackedRequest.getSpecialRequirements(), existingTrackedRequest.getPriority(),existingTrackedRequest.getStatus(),existingTrackedRequest.getCreatedAt());
        trackVehicleRequestOutputBoundary.presentTrackVehicleResponse(vehicleRequestOutPutDS);
        return vehicleRequestOutPutDS;
    }
    @Override
    public List<VehicleRequestOutPutDS> getAllTrackedRequests() {
        List<VehicleRequest> vehicleRequests = vehicleRequestRepository.findAll();
        List<VehicleRequest> trackedRequests = vehicleRequests.stream().filter(request -> !request.getStatus().equals(RequestStatus.PENDING)).toList();
        if (trackedRequests == null  || trackedRequests.isEmpty()){
            trackVehicleRequestOutputBoundary.presentTrackVehicleRequestResponses(emptyList());
            return Collections.emptyList();
        }
        trackVehicleRequestServices.getVehicleRequests().clear();
        for (VehicleRequest request : trackedRequests) {
            if (!trackVehicleRequestServices.getVehicleRequests().contains(request)) {
                trackVehicleRequestServices.getVehicleRequests().add(request);
            }
        }

        List<VehicleRequest> allTrackedRequests = trackVehicleRequestServices.getVehicleRequests();
        List<VehicleRequestOutPutDS> vehicleRequestOutPutDSList = new ArrayList<>();
        for (VehicleRequest vehicleRequest: allTrackedRequests){
            VehicleRequestOutPutDS vehicleRequestOutPutDS = new VehicleRequestOutPutDS(
                    vehicleRequest.getRequestNumber(),vehicleRequest.getRequester().getContactDetail(),
                    vehicleRequest.getPassengerContactDetails(), vehicleRequest.getPickupLocation(),
                    vehicleRequest.getDestination(), vehicleRequest.getPurpose(), vehicleRequest.getStartTime(),
                    vehicleRequest.getEndTime(),vehicleRequest.getReturnTime(), vehicleRequest.getNumberOfPassengers(),
                    vehicleRequest.getSpecialRequirements(), vehicleRequest.getPriority(),vehicleRequest.getStatus(), vehicleRequest.getCreatedAt());
            vehicleRequestOutPutDS.setAssignedPlateNumber(vehicleRequest.getVehicle().getPlateNumber());
            vehicleRequestOutPutDS.setAssignedDriverContactDetail(vehicleRequest.getDriver().getContactDetail());
            vehicleRequestOutPutDS.setApproverContactDetail(vehicleRequest.getApprovedBy().getContactDetail());
            vehicleRequestOutPutDS.setApprovedAt(vehicleRequest.getApprovedAt());
            vehicleRequestOutPutDS.setReason(vehicleRequest.getReason());
            vehicleRequestOutPutDSList.add(vehicleRequestOutPutDS);
        }
        trackVehicleRequestOutputBoundary.presentTrackVehicleRequestResponses(vehicleRequestOutPutDSList);
        return vehicleRequestOutPutDSList;
    }

}
