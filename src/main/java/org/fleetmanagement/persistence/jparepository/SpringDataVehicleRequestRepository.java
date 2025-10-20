package org.fleetmanagement.persistence.jparepository;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.RequestStatus;
import org.fleetmanagement.persistence.entity.VehicleRequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataVehicleRequestRepository extends JpaRepository<VehicleRequestEntity, Long> {
    Optional<VehicleRequestEntity> findByRequestNumber(String requestNumber);
    List<VehicleRequestEntity> findByRequesterContactDetail(ContactDetail contactDetail);
    List<VehicleRequestEntity> findByStatus(RequestStatus vehicleRequestStatus);
    void deleteByRequestNumber(String requestNumber);
    void deleteByStatus(RequestStatus vehicleRequestStatus);
}
