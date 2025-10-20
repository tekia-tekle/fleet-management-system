package org.fleetmanagement.webapi.configuration;

import org.fleetmanagement.domain.services.CreateVehicleRequestServices;
import org.fleetmanagement.domain.services.TrackVehicleRequestServices;
import org.fleetmanagement.domaininterface.inputboundary.AddVehicleRequestInputBoundary;
import org.fleetmanagement.domaininterface.inputboundary.TrackVehicleRequestInputBoundary;
import org.fleetmanagement.domaininterface.outputboundary.AddVehicleRequestOutputBoundary;
import org.fleetmanagement.domaininterface.outputboundary.TrackVehicleRequestOutputBoundary;
import org.fleetmanagement.domaininterface.repository.DriverRepository;
import org.fleetmanagement.domaininterface.repository.EmployeeRepository;
import org.fleetmanagement.domaininterface.repository.VehicleRepository;
import org.fleetmanagement.domaininterface.repository.VehicleRequestRepository;
import org.fleetmanagement.persistence.jparepository.SpringDataVehicleRequestRepository;
import org.fleetmanagement.persistence.repositoryimplementation.JpaVehicleRequestRepository;
import org.fleetmanagement.usecases.AddVehicleRequestUseCase;
import org.fleetmanagement.usecases.TrackVehicleRequestUseCase;
import org.fleetmanagement.webapi.presenter.AddVehicleRequestPresenter;
import org.fleetmanagement.webapi.presenter.TrackVehicleRequestPresenter;
import org.fleetmanagement.webapi.viewmodel.VehicleRequestViewModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class VehicleRequestConfiguration {
    @Bean
    public VehicleRequestRepository vehicleRequestRepository(SpringDataVehicleRequestRepository springDataVehicleRequestRepository){
        return new JpaVehicleRequestRepository(springDataVehicleRequestRepository);
    }
    @Bean
    public VehicleRequestViewModel vehicleRequestViewModel(){
        return new VehicleRequestViewModel();
    }
    @Bean
    public VehicleRequestViewModel vehicleRequestViewModelList(List<VehicleRequestViewModel> vehicleRequestViewModelList){
        return new VehicleRequestViewModel();
    }
    @Bean
    public AddVehicleRequestOutputBoundary addVehicleRequestOutputBoundary(){
        return new AddVehicleRequestPresenter();
    }
    @Bean
    public CreateVehicleRequestServices createVehicleRequestServices(){
        return new CreateVehicleRequestServices();
    }
    @Bean
    public AddVehicleRequestInputBoundary addVehicleRequestInputBoundary(CreateVehicleRequestServices createVehicleRequestServices,
                                                                         EmployeeRepository employeeRepository,
                                                                         VehicleRequestRepository vehicleRequestRepository,
                                                                         AddVehicleRequestOutputBoundary addVehicleRequestOutputBoundary){

        return new AddVehicleRequestUseCase(createVehicleRequestServices, employeeRepository, vehicleRequestRepository, addVehicleRequestOutputBoundary);
    }

    @Bean
    public TrackVehicleRequestServices trackVehicleRequestServices(){
        return new TrackVehicleRequestServices();
    }
    @Bean
    public TrackVehicleRequestOutputBoundary trackVehicleRequestOutputBoundary(){
        return new TrackVehicleRequestPresenter();
    }
    @Bean
    public TrackVehicleRequestInputBoundary trackVehicleRequestInputBoundary(TrackVehicleRequestServices trackVehicleRequestServices,
                                                                             EmployeeRepository employeeRepository,
                                                                             DriverRepository driverRepository,
                                                                             VehicleRepository vehicleRepository,
                                                                             VehicleRequestRepository vehicleRequestRepository,
                                                                             TrackVehicleRequestOutputBoundary trackVehicleRequestOutputBoundary){
        return new TrackVehicleRequestUseCase(trackVehicleRequestServices, employeeRepository, driverRepository, vehicleRepository, vehicleRequestRepository, trackVehicleRequestOutputBoundary);
    }
}
