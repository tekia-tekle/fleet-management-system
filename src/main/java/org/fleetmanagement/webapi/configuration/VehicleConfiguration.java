package org.fleetmanagement.webapi.configuration;

import org.fleetmanagement.domain.services.VehicleManagementServices;
import org.fleetmanagement.domaininterface.inputboundary.VehicleInputBoundary;
import org.fleetmanagement.domaininterface.outputboundary.VehicleOutputBoundary;
import org.fleetmanagement.domaininterface.repository.VehicleRepository;
import org.fleetmanagement.persistence.jparepository.SpringDataVehicleRepository;
import org.fleetmanagement.persistence.repositoryimplementation.JpaVehicleRepository;
import org.fleetmanagement.usecases.VehicleUseCase;
import org.fleetmanagement.webapi.presenter.VehiclePresenter;
import org.fleetmanagement.webapi.viewmodel.VehicleViewModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class VehicleConfiguration {

    @Bean
    public VehicleRepository vehicleRepository(SpringDataVehicleRepository springDataVehicleRepository){
        return new JpaVehicleRepository(springDataVehicleRepository);
    }
    @Bean
    public VehicleManagementServices vehicleManagementServices(){
        return new VehicleManagementServices();
    }

    @Bean
    public VehicleViewModel vehicleViewModel(){
        return new VehicleViewModel();
    }
    @Bean
    public VehicleOutputBoundary vehicleOutputBoundary(){
        return new VehiclePresenter();
    }
    @Bean
    public VehicleInputBoundary vehicleInputBoundary(
            VehicleManagementServices vehicleManagementServices,
            VehicleRepository vehicleRepository,
            VehicleOutputBoundary vehicleOutputBoundary){
        return new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);
    }
}
