package org.fleetmanagement.usecases;

import org.fleetmanagement.domain.model.*;
import org.fleetmanagement.domain.services.CreateVehicleRequestServices;
import org.fleetmanagement.domaininterface.inputboundary.AddVehicleRequestInputBoundary;
import org.fleetmanagement.domaininterface.inputds.CreateVehicleRequestInputDS;
import org.fleetmanagement.domaininterface.outputboundary.AddVehicleRequestOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.VehicleRequestOutPutDS;
import org.fleetmanagement.domaininterface.repository.EmployeeRepository;
import org.fleetmanagement.domaininterface.repository.VehicleRequestRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.fleetmanagement.domain.services.validationServices.*;

public class AddVehicleRequestUseCase implements AddVehicleRequestInputBoundary {
    private CreateVehicleRequestServices createVehicleRequestServices;
    private EmployeeRepository employeeRepository;
    private VehicleRequestRepository vehicleRequestRepository;
    private AddVehicleRequestOutputBoundary addVehicleRequestOutputBoundary;
    public AddVehicleRequestUseCase(CreateVehicleRequestServices createVehicleRequestServices,
                                    EmployeeRepository employeeRepository,
                                    VehicleRequestRepository vehicleRequestRepository,
                                    AddVehicleRequestOutputBoundary addVehicleRequestOutputBoundary) {
        this.createVehicleRequestServices = createVehicleRequestServices;
        this.employeeRepository = employeeRepository;
        this.vehicleRequestRepository = vehicleRequestRepository;
        this.addVehicleRequestOutputBoundary = addVehicleRequestOutputBoundary;
    }
    @Override
    public VehicleRequestOutPutDS createVehicleRequest(CreateVehicleRequestInputDS vehicleRequestInputDS) {
        validateVehicleRequestInput(vehicleRequestInputDS);
        Optional<Employee> requester = employeeRepository.findByPhoneNumber(vehicleRequestInputDS.getRequesterContactDetail().getPhoneNumber());
        if (requester.isEmpty()){
            throw new IllegalArgumentException("Requester Not Found");
        }
        Employee requesterEmployee = requester.get();
        createVehicleRequestServices.getEmployees().add(requesterEmployee);
        List<VehicleRequest> existedVehicleRequest = vehicleRequestRepository.findByRequesterContactDetail(vehicleRequestInputDS.getRequesterContactDetail());
        if (!existedVehicleRequest.isEmpty()){
            boolean foundPendingVehicle = existedVehicleRequest.stream().allMatch(vehicleRequest -> vehicleRequest.getStatus().equals(RequestStatus.PENDING));
            if (foundPendingVehicle){
                throw new IllegalArgumentException("we can't Add vehicle Request since you have request which is in pending status.");
            }
        }
        List<ContactDetail> passengerContactDetails = vehicleRequestInputDS.getPassengerContactDetails();
        for (ContactDetail contactDetail: passengerContactDetails){
            Optional<Employee> passenger = employeeRepository.findByPhoneNumber(contactDetail.getPhoneNumber());
            if (passenger.isEmpty()){
                throw new IllegalArgumentException("Passenger Not Found");
            }
            Employee passengerEmployee = passenger.get();
            createVehicleRequestServices.getEmployees().add(passengerEmployee);
        }

        VehicleRequest vehicleRequest = createVehicleRequestServices.createVehicleRequest(vehicleRequestInputDS.getRequesterContactDetail(), vehicleRequestInputDS.getDestination(), vehicleRequestInputDS.getPurpose(), vehicleRequestInputDS.getStartTime(),vehicleRequestInputDS.getEndTime(),vehicleRequestInputDS.getPriority(),vehicleRequestInputDS.getPassengerContactDetails());
        VehicleRequest savedVehicleRequest = vehicleRequestRepository.save(vehicleRequest);

        VehicleRequestOutPutDS vehicleRequestOutPutDS = new VehicleRequestOutPutDS(savedVehicleRequest.getRequestNumber(),savedVehicleRequest.getRequester().getContactDetail(),savedVehicleRequest.getPassengerContactDetails(), savedVehicleRequest.getPickupLocation(), savedVehicleRequest.getDestination(), savedVehicleRequest.getPurpose(), savedVehicleRequest.getStartTime(),savedVehicleRequest.getEndTime(),savedVehicleRequest.getReturnTime(), savedVehicleRequest.getNumberOfPassengers(), savedVehicleRequest.getSpecialRequirements(), savedVehicleRequest.getPriority(),savedVehicleRequest.getStatus(),savedVehicleRequest.getCreatedAt());

        addVehicleRequestOutputBoundary.displayAddedVehicleRequest(vehicleRequestOutPutDS);
        return vehicleRequestOutPutDS;
    }
    @Override
    public VehicleRequestOutPutDS updateVehicleRequest(CreateVehicleRequestInputDS vehicleRequestInputDS) {
        validateVehicleRequestInput(vehicleRequestInputDS);
        Optional<Employee> requester = employeeRepository.findByPhoneNumber(vehicleRequestInputDS.getRequesterContactDetail().getPhoneNumber());
        if (requester.isEmpty()){
            throw new IllegalArgumentException("Requester Not Found");
        }
        Employee requesterEmployee = requester.get();
        createVehicleRequestServices.getEmployees().add(requesterEmployee);
        List<VehicleRequest> vehicleRequestList = vehicleRequestRepository.findByRequesterContactDetail(vehicleRequestInputDS.getRequesterContactDetail());

        VehicleRequest pendingVehicleRequest = vehicleRequestList.stream().filter(vehicleRequest -> vehicleRequest.getStatus().equals(RequestStatus.PENDING))
                .findFirst().orElse(null);
        if (pendingVehicleRequest == null){
            throw new IllegalArgumentException("Only pending Request is possible to update.");
        }
        createVehicleRequestServices.getVehicleRequests().add(pendingVehicleRequest);
        VehicleRequest updateVehicleRequest = createVehicleRequestServices.updateVehicleRequest(vehicleRequestInputDS.getRequesterContactDetail(), pendingVehicleRequest.getRequestNumber(), vehicleRequestInputDS.getDestination(), vehicleRequestInputDS.getPurpose(), vehicleRequestInputDS.getStartTime(),vehicleRequestInputDS.getEndTime(),vehicleRequestInputDS.getPriority(),vehicleRequestInputDS.getPassengerContactDetails());
        VehicleRequest updatedVehicleRequest = vehicleRequestRepository.update(updateVehicleRequest);
        VehicleRequestOutPutDS vehicleRequestOutPutDS = new VehicleRequestOutPutDS(updatedVehicleRequest.getRequestNumber(),updatedVehicleRequest.getRequester().getContactDetail(),updatedVehicleRequest.getPassengerContactDetails(), updatedVehicleRequest.getPickupLocation(), updatedVehicleRequest.getDestination(), updatedVehicleRequest.getPurpose(), updatedVehicleRequest.getStartTime(),updatedVehicleRequest.getEndTime(),updatedVehicleRequest.getReturnTime(), updatedVehicleRequest.getNumberOfPassengers(), updatedVehicleRequest.getSpecialRequirements(), updatedVehicleRequest.getPriority(),updatedVehicleRequest.getStatus(),updatedVehicleRequest.getCreatedAt());
        addVehicleRequestOutputBoundary.displayAddedVehicleRequest(vehicleRequestOutPutDS);
        return vehicleRequestOutPutDS;
    }
    @Override
    public VehicleRequestOutPutDS cancelVehicleRequest(ContactDetail requesterContactDetail){
        validateContactDetail(requesterContactDetail);
        Optional<Employee> requester = employeeRepository.findByPhoneNumber(requesterContactDetail.getPhoneNumber());
        if (requester.isEmpty()){
            throw new IllegalArgumentException("Requester Not Found");
        }
        Employee requesterEmployee = requester.get();
        createVehicleRequestServices.getEmployees().add(requesterEmployee);
        List<VehicleRequest> vehicleRequests = vehicleRequestRepository.findByRequesterContactDetail(requesterContactDetail);
        VehicleRequest pendingVehicleRequest = vehicleRequests.stream().filter(vehicleRequest -> vehicleRequest.getStatus().equals(RequestStatus.PENDING)).findFirst().orElse(null);

        if (pendingVehicleRequest == null){
            throw new IllegalArgumentException(" Only Pending Request Can be Cancelled.");
        }
        createVehicleRequestServices.getVehicleRequests().add(pendingVehicleRequest);

        VehicleRequest cancelRequest = createVehicleRequestServices.cancelVehicleRequest(requesterContactDetail, pendingVehicleRequest.getRequestNumber());
        VehicleRequest cancelledRequest = vehicleRequestRepository.update(cancelRequest);
        VehicleRequestOutPutDS vehicleRequestOutPutDS = new VehicleRequestOutPutDS(cancelledRequest.getRequestNumber(),requesterContactDetail,cancelledRequest.getPassengerContactDetails(),cancelledRequest.getPickupLocation(),cancelledRequest.getDestination(),cancelledRequest.getPurpose(),cancelledRequest.getStartTime(),cancelledRequest.getEndTime(),cancelledRequest.getReturnTime(),cancelledRequest.getNumberOfPassengers(),cancelledRequest.getSpecialRequirements(),cancelledRequest.getPriority(),cancelledRequest.getStatus(),cancelledRequest.getCreatedAt());

        addVehicleRequestOutputBoundary.displayAddedVehicleRequest(vehicleRequestOutPutDS);
        return vehicleRequestOutPutDS;
    }
    @Override
    public List<VehicleRequestOutPutDS>getVehicleRequestsByContactDetail(ContactDetail contactDetail){
        validateContactDetail(contactDetail);
        Optional<Employee> requester = employeeRepository.findByPhoneNumber(contactDetail.getPhoneNumber());
        if (requester.isEmpty()){
            throw new IllegalArgumentException("Requester Not Found");
        }
        Employee requesterEmployee = requester.get();
        createVehicleRequestServices.getEmployees().add(requesterEmployee);
        List<VehicleRequest>vehicleRequests = vehicleRequestRepository.findByRequesterContactDetail(contactDetail);
        List<VehicleRequest>vehicleRequestList = createVehicleRequestServices.getVehicleRequests();
        for (VehicleRequest vehicleRequest: vehicleRequests){
            boolean foundVehicleRequest = vehicleRequestList.stream().anyMatch(vehicleRequest1 -> vehicleRequest1.getRequester().getContactDetail().equals(vehicleRequest.getRequester().getContactDetail()));
            if (!foundVehicleRequest){
                vehicleRequestList.add(vehicleRequest);
            }
        }
        List<VehicleRequestOutPutDS> vehicleRequestOutPutDSList = new ArrayList<>();
        for (VehicleRequest vr:vehicleRequestList){
            VehicleRequestOutPutDS vehicleRequestOutPutDS = new VehicleRequestOutPutDS(vr.getRequestNumber(), vr.getRequester().getContactDetail(),vr.getPassengerContactDetails(),vr.getPickupLocation(), vr.getDestination(), vr.getPurpose(),vr.getStartTime(),vr.getEndTime(),vr.getReturnTime(),vr.getNumberOfPassengers(),vr.getSpecialRequirements(),vr.getPriority(),vr.getStatus(),vr.getCreatedAt());
            vehicleRequestOutPutDSList.add(vehicleRequestOutPutDS);
        }
        addVehicleRequestOutputBoundary.displayAllVehicleRequests(vehicleRequestOutPutDSList);
        return vehicleRequestOutPutDSList;
    }
    @Override
    public List<VehicleRequestOutPutDS> getAllVehicleRequests() {
        List<VehicleRequest> vehicleRequests = vehicleRequestRepository.findAll();
        List<VehicleRequest> vehicleRequestList = createVehicleRequestServices.getVehicleRequests();
    for (VehicleRequest vehicleRequest: vehicleRequests){
        boolean existedVehicleRequest = vehicleRequestList.stream().anyMatch(vehicleRequest1 -> vehicleRequest1.getRequestNumber().equals(vehicleRequest.getRequestNumber()));
        if (!existedVehicleRequest){
            vehicleRequestList.add(vehicleRequest);
        }
    }
    List<VehicleRequestOutPutDS> vehicleRequestOutPutDSList = new ArrayList<>();
    for (VehicleRequest vehicleRequest: vehicleRequestList){
        VehicleRequestOutPutDS vehicleRequestOutPutDS = new VehicleRequestOutPutDS(vehicleRequest.getRequestNumber(),vehicleRequest.getRequester().getContactDetail(),vehicleRequest.getPassengerContactDetails(), vehicleRequest.getPickupLocation(), vehicleRequest.getDestination(), vehicleRequest.getPurpose(), vehicleRequest.getStartTime(),vehicleRequest.getEndTime(),vehicleRequest.getReturnTime(), vehicleRequest.getNumberOfPassengers(), vehicleRequest.getSpecialRequirements(), vehicleRequest.getPriority(),vehicleRequest.getStatus(),vehicleRequest.getCreatedAt());
        vehicleRequestOutPutDSList.add(vehicleRequestOutPutDS);
    }
    addVehicleRequestOutputBoundary.displayAllVehicleRequests(vehicleRequestOutPutDSList);
    return vehicleRequestOutPutDSList;
    }
    @Override
    public VehicleRequestOutPutDS getVehicleRequestByRequestNumber(String requestNumber) {
        validateString(requestNumber,"Request Number");
        Optional<VehicleRequest> vehicleRequest = vehicleRequestRepository.findByRequestNumber(requestNumber);
        if (vehicleRequest.isEmpty()){
            throw new IllegalArgumentException("Vehicle Request not found");
        }
        VehicleRequest foundVehicleRequest = vehicleRequest.get();
        createVehicleRequestServices.getVehicleRequests().add(foundVehicleRequest);
        VehicleRequest existedVehicleRequest = createVehicleRequestServices.getRequestByRequestNumber(foundVehicleRequest.getRequestNumber());
        VehicleRequestOutPutDS vehicleRequestOutPutDS = new VehicleRequestOutPutDS(existedVehicleRequest.getRequestNumber(),existedVehicleRequest.getRequester().getContactDetail(),existedVehicleRequest.getPassengerContactDetails(), existedVehicleRequest.getPickupLocation(), existedVehicleRequest.getDestination(), existedVehicleRequest.getPurpose(), existedVehicleRequest.getStartTime(),existedVehicleRequest.getEndTime(),existedVehicleRequest.getReturnTime(), existedVehicleRequest.getNumberOfPassengers(), existedVehicleRequest.getSpecialRequirements(), existedVehicleRequest.getPriority(),existedVehicleRequest.getStatus(),existedVehicleRequest.getCreatedAt());
        addVehicleRequestOutputBoundary.displayAddedVehicleRequest(vehicleRequestOutPutDS);
        return vehicleRequestOutPutDS;
    }
    public void validateVehicleRequestInput(CreateVehicleRequestInputDS createVehicleRequestInputDS){
        validateNotNull(createVehicleRequestInputDS,"CreateVehicleRequestInputDS");
        validateContactDetail(createVehicleRequestInputDS.getRequesterContactDetail());
        validateString(createVehicleRequestInputDS.getPickupLocation(),"PickUpLocation");
        validateString(createVehicleRequestInputDS.getDestination(),"destination");
        validateString(createVehicleRequestInputDS.getPurpose(),"purpose");
        validateDate(createVehicleRequestInputDS.getStartTime(),"startTime");
        validateDate(createVehicleRequestInputDS.getEndTime(),"endTime");
        validateDate(createVehicleRequestInputDS.getReturnTime(),"returnTime");
    }
}
