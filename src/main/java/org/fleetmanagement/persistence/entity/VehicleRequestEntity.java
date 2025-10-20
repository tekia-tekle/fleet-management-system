package org.fleetmanagement.persistence.entity;

import jakarta.persistence.*;
import org.fleetmanagement.domain.model.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "vehicle_requests")
public class VehicleRequestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(name = "request_number", nullable = false, unique = true)
    private String requestNumber;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "requester_id", nullable = false)
    private EmployeeEntity requester;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "vehicle_request_passengers", joinColumns = @JoinColumn(name = "vehicle_request_id"))
    private List<EmbeddableContactDetail> passengerContactDetails = new ArrayList<>();
    @Column(name = "pickup_location")
    private String pickupLocation;
    @Column(name = "destination", nullable = false)
    private String destination;
    @Column(name = "purpose")
    private String purpose;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id")
    private VehicleEntity vehicle;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id")
    private DriverEntity driver;
    @Column(name = "start_time")
    private LocalDateTime startTime;
    @Column(name = "end_time")
    private LocalDateTime endTime;
    @Column(name = "return_time")
    private LocalDateTime returnTime;
    @Column(name = "number_of_passengers")
    private Integer numberOfPassengers;
    @Column(name = "special_requirements")
    private String specialRequirements;
    @Enumerated(EnumType.STRING)
    private PriorityLevel priority;
    @Enumerated(EnumType.STRING)
    private RequestStatus status;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approved_by_id")
    private EmployeeEntity approvedBy;
    @Column(name = "approved_at")
    private LocalDateTime approvedAt;
    private String reason;
    @Column(name = "approval_date")
    private LocalDateTime approvalDate;
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    public VehicleRequestEntity() {
        this.status = RequestStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    public VehicleRequestEntity(
            EmployeeEntity requester,
            String requestNumber,
            String destination,
            String purpose,
            LocalDateTime startTime,
            LocalDateTime endTime,
            PriorityLevel priority)
    {
        this.requester = requester;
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
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getRequestNumber() { return requestNumber; }
    public void setRequestNumber(String requestNumber) { this.requestNumber = requestNumber; }
    public EmployeeEntity getRequester() { return requester; }
    public void setRequester(EmployeeEntity requester) { this.requester = requester; }
    public List<EmbeddableContactDetail> getPassengerContactDetails() { return passengerContactDetails; }
    public void setPassengerContactDetails(List<EmbeddableContactDetail> passengerContactDetails) {
        this.passengerContactDetails = passengerContactDetails;
        this.numberOfPassengers = passengerContactDetails != null ? passengerContactDetails.size() : 0;
    }
    public VehicleEntity getVehicle() { return vehicle; }
    public void setVehicle(VehicleEntity vehicle) { this.vehicle = vehicle; }
    public DriverEntity getDriver() { return driver; }
    public void setDriver(DriverEntity driver) { this.driver = driver; }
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
    public EmployeeEntity getApprovedBy() { return approvedBy; }
    public void setApprovedBy(EmployeeEntity approvedBy) { this.approvedBy = approvedBy; }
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
}
