package org.fleetmanagement.domain.services;
import org.fleetmanagement.domain.model.*;
import org.slf4j.Logger;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static org.fleetmanagement.domain.services.validationServices.*;
import static org.slf4j.LoggerFactory.getLogger;
public class TrackVehicleRequestServices {
    private List<Employee> employees;
    private List<Driver> drivers;
    private List<VehicleRequest> vehicleRequests;
    private List<Vehicle> vehicles;
    private Logger logger = getLogger(TrackVehicleRequestServices.class);
    public TrackVehicleRequestServices() {
        this.employees = new ArrayList<>();
        this.drivers = new ArrayList<>();
        this.vehicleRequests = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }
    public VehicleRequest trackRequest(String requestNumber, ContactDetail approverContactDetail) {
        validateString(requestNumber, "Request Number");
        validateContactDetail(approverContactDetail);

        VehicleRequest request = vehicleRequests.stream()
                .filter(req -> req.getRequestNumber().equals(requestNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Request not found: " + requestNumber));

        Employee approver = employees.stream()
                .filter(u -> u.getContactDetail().getPhoneNumber().equals(approverContactDetail.getPhoneNumber()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Approver not found: " + approverContactDetail.getPhoneNumber()));

        if (!approver.getUserRoles().contains(UserRole.ADMIN) && !approver.getUserRoles().contains(UserRole.RECEPTIONIST)) {
            throw new IllegalArgumentException("Only Admin or Receptionist can approve requests.");
        }

        // Get available vehicles and drivers
        List<Vehicle> availableVehicles = vehicles.stream()
                .filter(v -> v.getStatus() == VehicleStatus.AVAILABLE)
                .toList();

        if (availableVehicles.isEmpty()) {
            request.setStatus(RequestStatus.REJECTED);
            request.setReason("No vehicles are currently available.");
            return request;
        }

        List<Driver> availableDrivers = drivers.stream()
                .filter(d -> d.getStatus() == DriverStatus.AVAILABLE)
                .collect(Collectors.toList());

        // Check for conflicting higher-priority requests
        VehicleRequest higherPriorityRequest = vehicleRequests.stream()
                .filter(req -> req.getStatus() == RequestStatus.PENDING)
                .filter(req -> !req.getRequestNumber().equals(requestNumber))
                .filter(req -> req.getReturnTime().isBefore(request.getReturnTime()))
                .max(Comparator.comparing(VehicleRequest::getPriority))
                .orElse(null);

        if (higherPriorityRequest != null && higherPriorityRequest.getPriority().compareTo( request.getPriority())> 0) {
            // Approve the higher-priority request first
            trackRequest(higherPriorityRequest.getRequestNumber(), approverContactDetail);

            // Then reject the current lower-priority request if resources are now used
            request.setStatus(RequestStatus.REJECTED);
            request.setReason("Higher priority request approved: " + higherPriorityRequest.getRequestNumber());
            logger.info(request.getReason());
            vehicleRequests.add(request);
            return request;
        }

        // Assign vehicle
        Vehicle assignedVehicle = availableVehicles.get(0);

        // Assign driver
        Driver assignedDriver = null;
        if (!availableDrivers.isEmpty()) {
            assignedDriver = availableDrivers.get(0);
        }
        else {
            // No drivers available, check if requester can drive
            Employee requester = request.getRequester();
            boolean requesterCanDrive = employees.stream().filter(user -> user.getContactDetail().getPhoneNumber().equals(requester.getContactDetail().getPhoneNumber())).findFirst().get().getUserRoles().contains(UserRole.DRIVER);
            if (!requesterCanDrive) {
                request.setStatus(RequestStatus.REJECTED);
                request.setReason("No drivers available and requester cannot drive.");
                vehicleRequests.add(request);
                return request;
            } else {
                request.setReason(request.getRequester().getContactDetail() + " will drive, no driver available.");
            }
        }

        // Approve request
        request.setStatus(RequestStatus.APPROVED);
        request.assignVehicle(assignedVehicle);
        if (assignedDriver != null) {
            request.assignDriver(assignedDriver);
            assignedDriver.setStatus(DriverStatus.ON_SITE);
            assignedDriver.setAvailable(false);
        }
        assignedVehicle.setStatus(VehicleStatus.IN_USE);
        request.setApprovedBy(approver);
        request.setApprovedAt(LocalDateTime.now());

        logger.info("Request " + request.getRequestNumber() + " approved successfully.");
        vehicleRequests.add(request);
        return request;
    }
    public List<VehicleRequest> getPendingRequests() {
        return vehicleRequests.stream()
                .filter(req -> req.getStatus() == RequestStatus.PENDING)
                .collect(Collectors.toList());
    }
    public List<VehicleRequest> getApprovedRequests() {
        return vehicleRequests.stream()
                .filter(req -> req.getStatus() == RequestStatus.APPROVED)
                .collect(Collectors.toList());
    }
    public List<VehicleRequest> getRejectedRequests() {
        return vehicleRequests.stream()
                .filter(req -> req.getStatus() == RequestStatus.REJECTED)
                .collect(Collectors.toList());
    }
    public List<Driver> getAvailableDrivers() {
        return drivers.stream()
                .filter(d -> d.getStatus() == DriverStatus.AVAILABLE)
                .collect(Collectors.toList());
    }
    public List<Vehicle> getAvailableVehicles() {
        return vehicles.stream()
                .filter(v -> v.getStatus() == VehicleStatus.AVAILABLE)
                .collect(Collectors.toList());
    }
    public List<VehicleRequest> getRequestsByEmployee(String employeePhoneNumber) {
        return vehicleRequests.stream()
                .filter(req -> req.getRequester().getContactDetail().getPhoneNumber().equals(employeePhoneNumber))
                .collect(Collectors.toList());
    }
    public VehicleRequest getTrackedRequestByRequestNumber(String requestNumber) {
        validateString(requestNumber, "Request Number");
        return vehicleRequests.stream()
                .filter(req -> req.getRequestNumber().equals(requestNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Request not found: " + requestNumber));
    }
    public List<Employee> getEmployees() {
        return employees;
    }
    public List<Driver> getDrivers() {
        return drivers;
    }
    public List<VehicleRequest> getVehicleRequests() {
        return vehicleRequests;
    }
    public List<Vehicle> getVehicles() {
        return vehicles;
    }
}
