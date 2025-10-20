package org.fleetmanagement.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class VehicleRequest {

    private String id;
    private String requestNumber;
    private Employee requester;
    private List<ContactDetail> passengerContactDetails = new ArrayList<>();
    private String pickupLocation;
    private String destination;
    private String purpose;
    private Vehicle vehicle;
    private Driver driver;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime returnTime;
    private Integer numberOfPassengers;
    private String specialRequirements;
    private PriorityLevel priority;
    // Approval workflow
    private RequestStatus status;
    private Employee approvedBy;
    private LocalDateTime approvedAt;
    private String reason;
    private LocalDateTime approvalDate;

    // Audit info
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public VehicleRequest(Employee requester,
                          String requestNumber,
                          String destination,
                          String purpose,
                          LocalDateTime startTime,
                          LocalDateTime endTime,
                          PriorityLevel priority) {
        this.requester = Objects.requireNonNull(requester, "Requester is required");
        this.requestNumber = requestNumber;
        this.destination = destination;
        this.purpose = purpose;
        this.startTime = startTime;
        this.endTime = endTime;
        this.priority = priority;
        this.status = RequestStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    public VehicleRequest() {
        this.status = RequestStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    public void approve(Employee approver) {
        if (!approver.getUserRoles().contains( UserRole.ADMIN) && !approver.getUserRoles().contains(UserRole.RECEPTIONIST)) {
            throw new IllegalArgumentException("Only admins or receptionists can approve vehicle requests");
        }
        this.status = RequestStatus.APPROVED;
        this.approvedBy = approver;
        this.approvalDate = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void reject(Employee approver, String reason) {
        if (!approver.getUserRoles().contains(UserRole.ADMIN) && !approver.getUserRoles().contains(UserRole.RECEPTIONIST)) {
            throw new IllegalArgumentException("Only admins or receptionists can reject vehicle requests");
        }
        this.status = RequestStatus.REJECTED;
        this.approvedBy = approver;
        this.reason = reason;
        this.updatedAt = LocalDateTime.now();
    }
    public void cancel() {
        this.status = RequestStatus.CANCELLED;
        this.updatedAt = LocalDateTime.now();
    }

    public void complete() {
        this.status = RequestStatus.COMPLETED;
        this.updatedAt = LocalDateTime.now();
    }
    public boolean isPending() { return this.status == RequestStatus.PENDING; }
    public boolean isApproved() { return this.status == RequestStatus.APPROVED; }
    public boolean isRejected() { return this.status == RequestStatus.REJECTED; }
    public void addPassenger(ContactDetail passengerContact) {
        if (passengerContact == null) throw new IllegalArgumentException("Passenger cannot be null");
        if (!passengerContactDetails.contains(passengerContact)) {
            passengerContactDetails.add(passengerContact);
            this.numberOfPassengers = passengerContactDetails.size();
            this.updatedAt = LocalDateTime.now();
        }
    }
    public void removePassenger(ContactDetail passengerContact) {
        if (passengerContact != null && passengerContactDetails.remove(passengerContact)) {
            this.numberOfPassengers = passengerContactDetails.size();
            this.updatedAt = LocalDateTime.now();
        }
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getRequestNumber() { return requestNumber; }
    public void setRequestNumber(String requestNumber) { this.requestNumber = requestNumber; }
    public Employee getRequester() { return requester; }
    public void setRequester(Employee requester) { this.requester = requester; }
    public List<ContactDetail> getPassengerContactDetails() { return passengerContactDetails; }
    public void setPassengerContactDetails(List<ContactDetail> passengerContactDetails) {
        this.passengerContactDetails = passengerContactDetails != null ? passengerContactDetails : new ArrayList<>();
        this.numberOfPassengers = this.passengerContactDetails.size();
    }
    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public LocalDateTime getReturnTime() { return returnTime; }
    public void setReturnTime(LocalDateTime returnTime) { this.returnTime = returnTime; }
    public Integer getNumberOfPassengers() { return numberOfPassengers; }
    public void setNumberOfPassengers(Integer numberOfPassengers) { this.numberOfPassengers = numberOfPassengers; }
    public String getSpecialRequirements() { return specialRequirements; }
    public void setSpecialRequirements(String specialRequirements) { this.specialRequirements = specialRequirements; }
    public PriorityLevel getPriority() { return priority; }
    public void setPriority(PriorityLevel priority) { this.priority = priority; }
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
    public Employee getApprovedBy() { return approvedBy; }
    public void setApprovedBy(Employee approvedBy) { this.approvedBy = approvedBy; }
    public LocalDateTime getApprovedAt() { return approvedAt; }
    public void setApprovedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public LocalDateTime getApprovalDate() { return approvalDate; }
    public void setApprovalDate(LocalDateTime approvalDate) { this.approvalDate = approvalDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public VehicleRequest assignVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.updatedAt = LocalDateTime.now();
        return this;
    }
    public VehicleRequest assignDriver(Driver driver) {
        this.driver = driver;
        this.updatedAt = LocalDateTime.now();
        return this;
    }
    public VehicleRequest assignPassengers(List<ContactDetail> passengerContactDetails) {
        this.passengerContactDetails = passengerContactDetails;
        this.updatedAt = LocalDateTime.now();
        return this;
    }
    public VehicleRequest assignSpecialRequirements(String specialRequirements) {
        this.specialRequirements = specialRequirements;
        this.updatedAt = LocalDateTime.now();
        return this;
    }
    public VehicleRequest assignPriority(PriorityLevel priority) {
        this.priority = priority;
        this.updatedAt = LocalDateTime.now();
        return this;
    }

    // to String Method

    @Override
    public String toString() {
        return "VehicleRequest{" +
                "id='" + id + '\'' +
                ", requestNumber='" + requestNumber + '\'' +
                ", requester=" + requester +
                ", passengerContactDetails=" + passengerContactDetails +
                ", pickupLocation='" + pickupLocation + '\'' +
                ", destination='" + destination + '\'' +
                ", purpose='" + purpose + '\'' +
                ", vehicle=" + vehicle +
                ", driver=" + driver +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", returnTime=" + returnTime +
                ", numberOfPassengers=" + numberOfPassengers +
                ", specialRequirements='" + specialRequirements + '\'' +
                ", priority=" + priority +
                ", status=" + status +
                ", approvedBy=" + approvedBy +
                ", approvedAt=" + approvedAt +
                ", reason='" + reason + '\'' +
                ", approvalDate=" + approvalDate +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
