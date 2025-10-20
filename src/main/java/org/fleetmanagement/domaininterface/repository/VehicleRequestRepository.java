package org.fleetmanagement.domaininterface.repository;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.RequestStatus;
import org.fleetmanagement.domain.model.VehicleRequest;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRequestRepository {
    VehicleRequest save(VehicleRequest vehicleRequest);
    VehicleRequest update(VehicleRequest vehicleRequest);
    Optional<VehicleRequest> findById(Long id);
    Optional<VehicleRequest> findByRequestNumber(String requestNumber);
    List<VehicleRequest> findByRequesterContactDetail(ContactDetail contactDetail);
    List<VehicleRequest>findVehicleRequestsByStatus(RequestStatus status);
    void deleteByRequestNumber(String requestNumber);
    void deleteByStatus(RequestStatus status);
    void deleteById(Long id);
    void deleteAll();
    List<VehicleRequest> findAll();

}
