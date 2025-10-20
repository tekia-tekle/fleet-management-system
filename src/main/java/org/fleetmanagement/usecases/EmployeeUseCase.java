package org.fleetmanagement.usecases;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.Employee;
import org.fleetmanagement.domain.model.Vehicle;
import org.fleetmanagement.domain.services.UserManagementServices;
import org.fleetmanagement.domaininterface.inputboundary.EmployeeInputBoundary;
import org.fleetmanagement.domaininterface.inputds.EmployeeInputDS;
import org.fleetmanagement.domaininterface.outputboundary.EmployeeOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.EmployeeOutPutDS;
import org.fleetmanagement.domaininterface.outputds.VehicleOutPutDS;
import org.fleetmanagement.domaininterface.repository.EmployeeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import static org.fleetmanagement.domain.services.validationServices.*;

public class EmployeeUseCase implements EmployeeInputBoundary {

    private UserManagementServices userManagementServices;
    private EmployeeRepository employeeRepository;
    private EmployeeOutputBoundary employeeOutputBoundary;
    public EmployeeUseCase(UserManagementServices userManagementServices,
                           EmployeeRepository employeeRepository,
                           EmployeeOutputBoundary employeeOutputBoundary) {
        this.userManagementServices = userManagementServices;
        this.employeeRepository = employeeRepository;
        this.employeeOutputBoundary = employeeOutputBoundary;
    }
    @Override
    public EmployeeOutPutDS addEmployee(EmployeeInputDS employeeInputDS) {
        validateEmployeeInputDS(employeeInputDS);
         Optional<Employee> foundEmployee = employeeRepository.findByPhoneNumber(employeeInputDS.getContactDetail().getPhoneNumber());
         if (foundEmployee.isPresent()) {
             throw new IllegalArgumentException("Employee already exists");
         }
         Employee employee = userManagementServices.createEmployee(employeeInputDS.getContactDetail(),employeeInputDS.getDepartment(), employeeInputDS.getPosition(),employeeInputDS.getEmail(),employeeInputDS.getUserRoles(), employeeInputDS.getLicenseNumber());
         Employee savedEmployee = employeeRepository.save(employee);

         EmployeeOutPutDS employeeOutPutDS = new EmployeeOutPutDS(savedEmployee.getContactDetail(),savedEmployee.getDepartment(),savedEmployee.getPosition(),savedEmployee.getEmail(),savedEmployee.getUserRoles(), savedEmployee.getLicenseNumber());
         employeeOutputBoundary.displayEmployeeDetail(employeeOutPutDS);
         return employeeOutPutDS;
    }

    @Override
    public EmployeeOutPutDS updateEmployee(EmployeeInputDS employeeInputDS) {
        validateEmployeeInputDS(employeeInputDS);
            Employee existingEmployee = employeeRepository.findByPhoneNumber(employeeInputDS.getContactDetail().getPhoneNumber())
                    .orElseThrow(() -> new IllegalArgumentException("Employee not found"));

            userManagementServices.getEmployeeMap().put(existingEmployee.getContactDetail().getPhoneNumber(), existingEmployee);
            Employee foundEmployee = userManagementServices.getEmployeeMap().get(employeeInputDS.getContactDetail().getPhoneNumber());

            Employee updatedEmployee = userManagementServices.updateEmployee(foundEmployee.getContactDetail(),employeeInputDS.getDepartment(), employeeInputDS.getPosition(),employeeInputDS.getEmail(),employeeInputDS.getUserRoles(),employeeInputDS.getLicenseNumber());
            Employee savedEmployee = employeeRepository.update(updatedEmployee);
            EmployeeOutPutDS output = toOutputDS(savedEmployee);
            employeeOutputBoundary.displayEmployeeDetail(output);
            return output;
    }

    @Override
    public void deleteEmployee(ContactDetail contactDetail) {
        validateContactDetail(contactDetail);
        Employee existingEmployee = employeeRepository.findByPhoneNumber(contactDetail.getPhoneNumber())
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        userManagementServices.getEmployeeMap().put(existingEmployee.getContactDetail().getPhoneNumber(), existingEmployee);
        Employee foundEmployee = userManagementServices.getEmployeeMap().get(contactDetail.getPhoneNumber());
        userManagementServices.removeEmployee(foundEmployee.getContactDetail());
        employeeRepository.deleteByPhoneNumber(contactDetail.getPhoneNumber());
    }

    @Override
    public EmployeeOutPutDS getEmployeeByContactDetail(ContactDetail ContactDetail) {
        validateContactDetail(ContactDetail);
        Employee existingEmployee = employeeRepository.findByPhoneNumber(ContactDetail.getPhoneNumber())
                .orElseThrow(() -> new IllegalArgumentException("Employee not found"));
        userManagementServices.getEmployeeMap().put(existingEmployee.getContactDetail().getPhoneNumber(), existingEmployee);
        Employee foundEmployee = userManagementServices.getEmployeeMap().get(ContactDetail.getPhoneNumber());
        EmployeeOutPutDS output = toOutputDS(foundEmployee);
        employeeOutputBoundary.displayEmployeeDetail(output);
        return output;
    }
    @Override
    public List<EmployeeOutPutDS> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        if (employees.isEmpty() || employees == null) {
            throw new IllegalArgumentException("No employees found");
        }

        Map<String, Employee> employeeMap = userManagementServices.getEmployeeMap();
        //add all employees to the map
        employees.forEach(employee -> employeeMap.put(employee.getContactDetail().getPhoneNumber(), employee));

        // add the vehicles to the map
        employeeMap.putAll(employees.stream().collect(Collectors.toMap(employee -> employee.getContactDetail().getPhoneNumber(), Function.identity())));
        List<EmployeeOutPutDS> employeeOutPutDSList = new ArrayList<>();
        for (Employee employee : employeeMap.values()) {
            EmployeeOutPutDS employeeOutPutDS = toOutputDS(employee);
            employeeOutPutDSList.add(employeeOutPutDS);
        }
        employeeOutputBoundary.displayEmployeeDetails(employeeOutPutDSList);
        return employeeOutPutDSList;
    }

    private EmployeeOutPutDS toOutputDS(Employee employee) {
        return new EmployeeOutPutDS(
                employee.getContactDetail(),
                employee.getDepartment(),
                employee.getPosition(),
                employee.getEmail(),
                employee.getUserRoles(),
                employee.getLicenseNumber()
        );
    }
    private void validateEmployeeInputDS(EmployeeInputDS employeeInputDS) {
        validateNotNull(employeeInputDS, "EmployeeInputDS");
        validateContactDetail(employeeInputDS.getContactDetail());
        // Additional validations can be added here as needed
        validateNotNull(employeeInputDS.getDepartment(), "Department");
        validateNotNull(employeeInputDS.getPosition(), "Position");
        validateEmail(employeeInputDS.getEmail());
        validateNotNull(employeeInputDS.getUserRoles(), "UserRoles");
    }
}
