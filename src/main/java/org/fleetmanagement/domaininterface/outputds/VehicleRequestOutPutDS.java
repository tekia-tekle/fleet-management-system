package org.fleetmanagement.domaininterface.outputds;

import org.fleetmanagement.domain.model.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
public class VehicleRequestOutPutDS {
    private String requestNumber;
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
    // Approval workflow
    private RequestStatus status;
    private LocalDateTime createdAt;
    private String assignedPlateNumber;
    private ContactDetail assignedDriverContactDetail;
    private ContactDetail approverContactDetail;
    private LocalDateTime approvedAt;
    private String reason;
    public VehicleRequestOutPutDS(
            String requestNumber,
            ContactDetail requesterContactDetail,
            List<ContactDetail> passengerContactDetails,
            String pickupLocation,
            String destination,
            String purpose,
            LocalDateTime startTime,
            LocalDateTime endTime,
            LocalDateTime returnTime,
            Integer numberOfPassengers,
            String specialRequirements,
            PriorityLevel priority,
            RequestStatus status,
            LocalDateTime createdAt)
    {
        this.requestNumber = requestNumber;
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
        this.status = status;
        this.createdAt = createdAt;
    }

    //Getters and Setters
    public String getRequestNumber() {
        return requestNumber;
    }
    public void setRequestNumber(String requestNumber) {
        this.requestNumber = requestNumber;
    }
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
    public RequestStatus getStatus() {
        return status;
    }
    public void setStatus(RequestStatus status) {
        this.status = status;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public String getAssignedPlateNumber() {
        return assignedPlateNumber;
    }
    public void setAssignedPlateNumber(String assignedPlateNumber) {
        this.assignedPlateNumber = assignedPlateNumber;
    }
    public ContactDetail getAssignedDriverContactDetail() {
        return assignedDriverContactDetail;
    }
    public void setAssignedDriverContactDetail(ContactDetail driverContactDetail) {
        this.assignedDriverContactDetail = driverContactDetail;
    }
    public ContactDetail getApproverContactDetail() {
        return approverContactDetail;
    }
    public void setApproverContactDetail(ContactDetail approverContactDetail) {
        this.approverContactDetail = approverContactDetail;
    }
    public LocalDateTime getApprovedAt() {
        return approvedAt;
    }
    public void setApprovedAt(LocalDateTime approvedAt) {
        this.approvedAt = approvedAt;
    }
    public String getReason() {
        return reason;
    }
    public void setReason(String reason) {
        this.reason = reason;
    }

    @Override
    public String toString() {
        return "VehicleRequestOutPutDS{" +
                "requestNumber='" + requestNumber + '\'' +
                ", requesterContactDetail=" + requesterContactDetail +
                ", passengerContactDetails=" + passengerContactDetails +
                ", pickupLocation='" + pickupLocation + '\'' +
                ", destination='" + destination + '\'' +
                ", purpose='" + purpose + '\'' +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", returnTime=" + returnTime +
                ", numberOfPassengers=" + numberOfPassengers +
                ", specialRequirements='" + specialRequirements + '\'' +
                ", priority=" + priority +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", assignedPlateNumber='" + assignedPlateNumber + '\'' +
                ", assignedDriverContactDetail=" + assignedDriverContactDetail +
                ", approverContactDetail=" + approverContactDetail +
                ", approvedAt=" + approvedAt +
                ", reason='" + reason + '\'' +
                '}';
    }
}
