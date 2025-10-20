package org.fleetmanagement.domain.services;

import org.fleetmanagement.domain.model.*;
import org.fleetmanagement.domain.model.ContactDetail;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.fleetmanagement.domain.services.validationServices.*;

public class CreateVehicleRequestServices {
    private List<Employee> employees;
    private List<VehicleRequest> vehicleRequests;
    private final AtomicInteger requestNumberSequence;
    public CreateVehicleRequestServices() {
        this.employees = new ArrayList<>();
        this.vehicleRequests = new ArrayList<>();
        this.requestNumberSequence = new AtomicInteger(1); // start request numbers from 1000
    }
    public VehicleRequest createVehicleRequest(
            ContactDetail employeeContactDetail,
            String destination,
            String purpose,
            LocalDateTime startTime,
            LocalDateTime endTime,
            PriorityLevel priority,
            List<ContactDetail> passengerContactDetails
    ) {
        validateContactDetail(employeeContactDetail);
        validateString(destination, "Destination");
        validateString(purpose, "Purpose");
        validateDate(startTime, "Start time");
        validateDate(endTime, "End time");
        validateNotNull(priority, "Priority");

        Employee requester = employees.stream()
                .filter(emp -> emp.getContactDetail().getPhoneNumber().equals(employeeContactDetail.getPhoneNumber()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Employee with phone number " + employeeContactDetail.getPhoneNumber() + " not found."));

        // Check if the employee has an existing pending request
        boolean hasPendingRequest = vehicleRequests.stream()
                .anyMatch(req -> req.getRequester().equals(requester)
                        && req.getStatus() == RequestStatus.PENDING);

        if (hasPendingRequest) {
            throw new IllegalStateException("You already have a pending request. Cannot create a new one until resolved.");
        }

        // Auto-generate request number
        String requestNumber = "REQ-" + requestNumberSequence.getAndIncrement();

        VehicleRequest vehicleRequest = new VehicleRequest(requester, requestNumber, destination, purpose, startTime, endTime, priority);

        if (passengerContactDetails != null) {
            for (ContactDetail contactDetail: passengerContactDetails){
                boolean passenger = employees.stream()
                        .anyMatch(emp -> emp.getContactDetail().getPhoneNumber().equals(contactDetail.getPhoneNumber()));
                if (!passenger) {
                    throw new IllegalArgumentException("Passenger with phone number " + contactDetail.getPhoneNumber() + " not found.");
                }
            }
            vehicleRequest.getPassengerContactDetails().addAll(passengerContactDetails);
            vehicleRequest.setNumberOfPassengers(passengerContactDetails.size());
        }
        else {
            vehicleRequest.setNumberOfPassengers(0);
        }
        vehicleRequests.add(vehicleRequest);
        return vehicleRequest;
    }

    public VehicleRequest updateVehicleRequest(
            ContactDetail employeeContactDetail,
            String requestNumber,
            String destination,
            String purpose,
            LocalDateTime startTime,
            LocalDateTime endTime,
            PriorityLevel priority,
            List<ContactDetail> passengerContactDetails
    ) {
        validateContactDetail(employeeContactDetail);
        validateString(requestNumber, "Request number");
        validateString(destination, "Destination");
        validateString(purpose, "Purpose");
        validateDate(startTime, "Start time");
        validateDate(endTime, "End time");
        validateNotNull(priority, "Priority");

        VehicleRequest vehicleRequest = getRequestByRequestNumber(requestNumber);

        // Only the requester can update their own request
        if (!vehicleRequest.getRequester().getContactDetail().getPhoneNumber().equals(employeeContactDetail.getPhoneNumber())) {
            throw new IllegalStateException("You can only update your own requests.");
        }

        if (vehicleRequest.getStatus() != RequestStatus.PENDING) {
            throw new IllegalStateException("Only pending requests can be updated.");
        }

        vehicleRequest.setDestination(destination);
        vehicleRequest.setPurpose(purpose);
        vehicleRequest.setStartTime(startTime);
        vehicleRequest.setEndTime(endTime);
        vehicleRequest.setPriority(priority);
        vehicleRequest.setUpdatedAt(LocalDateTime.now());
        if (passengerContactDetails != null) {
            for (ContactDetail contactDetail: passengerContactDetails){
                boolean passenger = employees.stream()
                        .anyMatch(emp -> emp.getContactDetail().getPhoneNumber().equals(contactDetail.getPhoneNumber()));
                if (!passenger) {
                    throw new IllegalArgumentException("Passenger with phone number " + contactDetail.getPhoneNumber() + " not found.");
                }
            }
            vehicleRequest.getPassengerContactDetails().clear();
            vehicleRequest.getPassengerContactDetails().addAll(passengerContactDetails);
            vehicleRequest.setNumberOfPassengers(passengerContactDetails.size());
        }
        else {
            vehicleRequest.getPassengerContactDetails().clear();
            vehicleRequest.setNumberOfPassengers(0);
        }
        return vehicleRequest;
    }
    public VehicleRequest cancelVehicleRequest(ContactDetail employeeContactDetail, String requestNumber) {
        validateContactDetail(employeeContactDetail);
        validateString(requestNumber, "Request number");

        VehicleRequest vehicleRequest = getRequestByRequestNumber(requestNumber);

        if (!vehicleRequest.getRequester().getContactDetail().getPhoneNumber().equals(employeeContactDetail.getPhoneNumber())) {
            throw new IllegalStateException("You can only cancel your own requests.");
        }

        if (vehicleRequest.getStatus() != RequestStatus.PENDING) {
            throw new IllegalStateException("Only pending requests can be canceled.");
        }

        vehicleRequest.cancel();
        return vehicleRequest;
    }
    /** Returns all requests made by a specific employee.*/
    public List<VehicleRequest> getRequestsByEmployee(ContactDetail emcployeeContactDetail) {
        validateContactDetail(emcployeeContactDetail);
        return vehicleRequests.stream()
                .filter(req -> req.getRequester().getContactDetail().getPhoneNumber().equals(emcployeeContactDetail.getPhoneNumber()))
                .toList();
    }

    public VehicleRequest getRequestByRequestNumber(String requestNumber) {
        validateString(requestNumber, "Request number");

        return vehicleRequests.stream()
                .filter(req -> req.getRequestNumber().equals(requestNumber))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Request with request number " + requestNumber + " not found."));
    }

    public List<Employee> getEmployees() { return employees; }

    public List<VehicleRequest> getVehicleRequests() { return vehicleRequests; }
}
