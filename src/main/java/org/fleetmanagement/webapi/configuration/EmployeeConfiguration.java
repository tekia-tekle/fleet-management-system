package org.fleetmanagement.webapi.configuration;

import org.fleetmanagement.domain.services.UserManagementServices;
import org.fleetmanagement.domaininterface.inputboundary.EmployeeInputBoundary;
import org.fleetmanagement.domaininterface.outputboundary.EmployeeOutputBoundary;
import org.fleetmanagement.domaininterface.repository.EmployeeRepository;
import org.fleetmanagement.persistence.jparepository.SpringDataEmployeeRepository;
import org.fleetmanagement.persistence.repositoryimplementation.JpaEmployeeRepository;
import org.fleetmanagement.usecases.EmployeeUseCase;
import org.fleetmanagement.webapi.presenter.EmployeePresenter;
import org.fleetmanagement.webapi.viewmodel.EmployeeViewModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class EmployeeConfiguration {

    @Bean
    public EmployeeRepository employeeRepository(SpringDataEmployeeRepository springDataEmployeeRepository){
        return new JpaEmployeeRepository(springDataEmployeeRepository);
    }
    @Bean
    public EmployeeViewModel employeeViewModel(){
        return new EmployeeViewModel();
    }
    @Bean
    public EmployeeOutputBoundary employeeOutputBoundary(){
        return new EmployeePresenter();
    }
    @Bean
    public UserManagementServices userManagementServices(){
        return new UserManagementServices();
    }

    @Bean
    public EmployeeInputBoundary employeeInputBoundary(
            UserManagementServices employeeManagementServices,
            EmployeeRepository employeeRepository,
            EmployeeOutputBoundary employeeOutputBoundary){
        return new EmployeeUseCase(employeeManagementServices, employeeRepository, employeeOutputBoundary);
    }

}
