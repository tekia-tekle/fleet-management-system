package org.fleetmanagement.webapi.configuration;

import org.fleetmanagement.domain.services.UserManagementServices;
import org.fleetmanagement.domaininterface.inputboundary.DriverInputBoundary;
import org.fleetmanagement.domaininterface.outputboundary.DriverOutputBoundary;
import org.fleetmanagement.domaininterface.repository.DriverRepository;
import org.fleetmanagement.persistence.jparepository.SpringDataDriverRepository;
import org.fleetmanagement.persistence.repositoryimplementation.JpaDriverRepository;
import org.fleetmanagement.usecases.DriverUseCase;
import org.fleetmanagement.webapi.presenter.DriverPresenter;
import org.fleetmanagement.webapi.viewmodel.DriverViewModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DriverConfiguration {
    @Bean
    public DriverRepository driverRepository(SpringDataDriverRepository springDataDriverRepository){
        return new JpaDriverRepository(springDataDriverRepository);
    }
    @Bean
    public DriverViewModel driverViewModel(){
        return new DriverViewModel();
    }
    @Bean
    public DriverOutputBoundary driverOutputBoundary(){
        return new DriverPresenter();
    }
    @Bean
    public DriverInputBoundary driverInputBoundary(
            UserManagementServices driverManagementServices,
            DriverRepository driverRepository,
            DriverOutputBoundary driverOutputBoundary){
        return new DriverUseCase(driverManagementServices, driverRepository, driverOutputBoundary);
    }


}
