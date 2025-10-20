package org.fleetmanagement.domaininterface.inputds;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.PriorityLevel;

import java.time.LocalDateTime;
import java.util.List;

public class CreateVehicleRequestInputDS {
    private ContactDetail requesterContactDetail;
    private List<ContactDetail> passengerContactDetails;
    private String pickupLocation;
    private String destination;
    private String purpose;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime returnTime;
    private Integer numberOfPassengers;
    private String specialRequirements;
    private PriorityLevel priority;

    public CreateVehicleRequestInputDS(ContactDetail requesterContactDetail,
                                       List<ContactDetail> passengerContactDetails,
                                       String pickupLocation,
                                       String destination,
                                       String purpose,
                                       LocalDateTime startTime,
                                       LocalDateTime endTime,
                                       LocalDateTime returnTime,
                                       Integer numberOfPassengers,
                                       String specialRequirements,
                                       PriorityLevel priority) {
        this.requesterContactDetail = requesterContactDetail;
        this.passengerContactDetails = passengerContactDetails;
        this.pickupLocation = pickupLocation;
        this.destination = destination;
        this.purpose = purpose;
        this.startTime = startTime;
        this.endTime = endTime;
        this.returnTime = returnTime;
        this.numberOfPassengers = numberOfPassengers;
        this.specialRequirements = specialRequirements;
        this.priority = priority;
    }

    //getters and setters

    public ContactDetail getRequesterContactDetail() {
        return requesterContactDetail;
    }

    public void setRequesterContactDetail(ContactDetail requesterContactDetail) {
        this.requesterContactDetail = requesterContactDetail;
    }

    public List<ContactDetail> getPassengerContactDetails() {
        return passengerContactDetails;
    }
    public void setPassengerContactDetails(List<ContactDetail> passengerContactDetails) {
        this.passengerContactDetails = passengerContactDetails;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public LocalDateTime getReturnTime() {
        return returnTime;
    }

    public void setReturnTime(LocalDateTime returnTime) {
        this.returnTime = returnTime;
    }

    public Integer getNumberOfPassengers() {
        return numberOfPassengers;
    }

    public void setNumberOfPassengers(Integer numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

    public String getSpecialRequirements() {
        return specialRequirements;
    }

    public void setSpecialRequirements(String specialRequirements) {
        this.specialRequirements = specialRequirements;
    }

    public PriorityLevel getPriority() {
        return priority;
    }

    public void setPriority(PriorityLevel priority) {
        this.priority = priority;
    }
}
