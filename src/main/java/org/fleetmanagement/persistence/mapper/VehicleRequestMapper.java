package org.fleetmanagement.persistence.mapper;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.VehicleRequest;
import org.fleetmanagement.persistence.entity.VehicleRequestEntity;

import java.util.List;
import java.util.stream.Collectors;
public class VehicleRequestMapper {
    public static VehicleRequestEntity toEntity(VehicleRequest request) {
        if (request == null) return null;

        VehicleRequestEntity entity = new VehicleRequestEntity();
        if (request.getId() != null) {
            entity.setId(request.getId());
        }
        entity.setRequestNumber(request.getRequestNumber());
        entity.setRequester(EmployeeMapper.toEntity(request.getRequester()));
        entity.setPassengerContactDetails(
                request.getPassengerContactDetails().stream()
                        .map(ContactDetailMapper::toEmbeddable)
                        .collect(Collectors.toList())
        );
        entity.setPickupLocation(request.getPickupLocation());
        entity.setDestination(request.getDestination());
        entity.setPurpose(request.getPurpose());
        entity.setVehicle(VehicleMapper.toEntity(request.getVehicle()));
        entity.setDriver(DriverMapper.toEntity(request.getDriver()));
        entity.setStartTime(request.getStartTime());
        entity.setEndTime(request.getEndTime());
        entity.setReturnTime(request.getReturnTime());
        entity.setNumberOfPassengers(request.getNumberOfPassengers());
        entity.setSpecialRequirements(request.getSpecialRequirements());
        entity.setPriority(request.getPriority());
        entity.setStatus(request.getStatus());
        entity.setApprovedBy(EmployeeMapper.toEntity(request.getApprovedBy()));
        entity.setApprovedAt(request.getApprovedAt());
        entity.setReason(request.getReason());
        entity.setApprovalDate(request.getApprovalDate());
        entity.setCreatedAt(request.getCreatedAt());
        entity.setUpdatedAt(request.getUpdatedAt());

        return entity;
    }
    public static VehicleRequest toDomain(VehicleRequestEntity entity) {
        if (entity == null) return null;

        VehicleRequest request = new VehicleRequest();
        request.setId(entity.getId());
        request.setRequestNumber(entity.getRequestNumber());
        request.setRequester(EmployeeMapper.toDomain(entity.getRequester()));
        List<ContactDetail> passengers = entity.getPassengerContactDetails().stream()
                .map(ContactDetailMapper::toDomainContactDetail)
                .collect(Collectors.toList());
        request.setPassengerContactDetails(passengers);
        request.setPickupLocation(entity.getPickupLocation());
        request.setDestination(entity.getDestination());
        request.setPurpose(entity.getPurpose());
        request.setVehicle(VehicleMapper.toDomain(entity.getVehicle()));
        request.setDriver(DriverMapper.toDomain(entity.getDriver()));
        request.setStartTime(entity.getStartTime());
        request.setEndTime(entity.getEndTime());
        request.setReturnTime(entity.getReturnTime());
        request.setNumberOfPassengers(entity.getNumberOfPassengers());
        request.setSpecialRequirements(entity.getSpecialRequirements());
        request.setPriority(entity.getPriority());
        request.setStatus(entity.getStatus());
        request.setApprovedBy(EmployeeMapper.toDomain(entity.getApprovedBy()));
        request.setApprovedAt(entity.getApprovedAt());
        request.setReason(entity.getReason());
        request.setApprovalDate(entity.getApprovalDate());
        request.setCreatedAt(entity.getCreatedAt());
        request.setUpdatedAt(entity.getUpdatedAt());

        return request;
    }
}
