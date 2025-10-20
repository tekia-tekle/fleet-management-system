package org.fleetmanagement;

import org.fleetmanagement.domain.model.*;
import org.fleetmanagement.domain.services.CreateVehicleRequestServices;
import org.fleetmanagement.domain.services.TrackVehicleRequestServices;
import org.fleetmanagement.domain.services.UserManagementServices;
import org.fleetmanagement.domain.services.VehicleManagementServices;
import org.fleetmanagement.domaininterface.inputds.CreateVehicleRequestInputDS;
import org.fleetmanagement.domaininterface.inputds.DriverInputDS;
import org.fleetmanagement.domaininterface.inputds.EmployeeInputDS;
import org.fleetmanagement.domaininterface.inputds.VehicleInputDS;
import org.fleetmanagement.domaininterface.outputboundary.*;
import org.fleetmanagement.domaininterface.outputds.DriverOutPutDS;
import org.fleetmanagement.domaininterface.outputds.EmployeeOutPutDS;
import org.fleetmanagement.domaininterface.outputds.VehicleOutPutDS;
import org.fleetmanagement.domaininterface.outputds.VehicleRequestOutPutDS;
import org.fleetmanagement.domaininterface.repository.DriverRepository;
import org.fleetmanagement.domaininterface.repository.EmployeeRepository;
import org.fleetmanagement.domaininterface.repository.VehicleRepository;
import org.fleetmanagement.domaininterface.repository.VehicleRequestRepository;
import org.fleetmanagement.usecases.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class FleetManagementUseCaseTests {
    private VehicleManagementServices vehicleManagementServices;
    private VehicleRepository vehicleRepository;
    private VehicleOutputBoundary vehicleOutputBoundary;
    private VehicleUseCase vehicleUseCase;
    private UserManagementServices userManagementServices;
    private EmployeeRepository employeeRepository;
    private EmployeeOutputBoundary employeeOutputBoundary;
    private EmployeeUseCase employeeUseCase;
    private DriverRepository driverRepository;
    private DriverOutputBoundary driverOutputBoundary;
    private DriverUseCase driverUseCase;
    private CreateVehicleRequestServices createVehicleRequestServices;
    private VehicleRequestRepository vehicleRequestRepository;
    private AddVehicleRequestOutputBoundary outputBoundary;
    private AddVehicleRequestUseCase useCase;
    @Test
    void addVehicle_Success() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        VehicleInputDS input = new VehicleInputDS("ABC-123", "Toyota", "Corolla", 5);

        when(vehicleRepository.findByPlateNumber("ABC-123")).thenReturn(Optional.empty());
        when(vehicleRepository.save(any(Vehicle.class))).thenAnswer(invocation -> invocation.getArgument(0));

        VehicleOutPutDS result = vehicleUseCase.addVehicle(input);

        assertEquals("ABC-123", result.getPlateNumber());
        assertEquals("Toyota", result.getMake());
        assertEquals("Corolla", result.getModel());
        assertEquals(5, result.getSeatingCapacity());
        assertEquals(VehicleStatus.AVAILABLE, result.getStatus());

        verify(vehicleOutputBoundary).displayVehicleDetail(any(VehicleOutPutDS.class));
        verify(vehicleRepository).save(any(Vehicle.class));
    }

    @Test
    void updateVehicle_Success() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        Vehicle existingVehicle = new Vehicle("ABC-123", "Toyota", "Corolla", 5);
        VehicleInputDS updateInput = new VehicleInputDS("ABC-123", "Hyundai", "Elantra", 4);

        when(vehicleRepository.findByPlateNumber("ABC-123")).thenReturn(Optional.of(existingVehicle));
        when(vehicleRepository.update(any(Vehicle.class))).thenAnswer(invocation -> invocation.getArgument(0));

        VehicleOutPutDS result = vehicleUseCase.updateVehicle(updateInput);

        assertEquals("ABC-123", result.getPlateNumber());
        assertEquals("Hyundai", result.getMake());
        assertEquals("Elantra", result.getModel());
        assertEquals(4, result.getSeatingCapacity());

        verify(vehicleOutputBoundary).displayVehicleDetail(any(VehicleOutPutDS.class));
        verify(vehicleRepository).update(any(Vehicle.class));
    }

    @Test
    void removeVehicle_Success() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        Vehicle existingVehicle = new Vehicle("ABC-123", "Toyota", "Corolla", 5);
        when(vehicleRepository.findByPlateNumber("ABC-123")).thenReturn(Optional.of(existingVehicle));

        vehicleUseCase.removeVehicle("ABC-123");

        verify(vehicleRepository).deleteByPlateNumber("ABC-123");
    }

    @Test
    void getVehicleByPlateNumber_Success() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        Vehicle existingVehicle = new Vehicle("ABC-123", "Toyota", "Corolla", 5);
        when(vehicleRepository.findByPlateNumber("ABC-123")).thenReturn(Optional.of(existingVehicle));

        VehicleOutPutDS result = vehicleUseCase.getVehicleByPlateNumber("ABC-123");

        assertEquals("ABC-123", result.getPlateNumber());
        assertEquals("Toyota", result.getMake());
        assertEquals("Corolla", result.getModel());

        verify(vehicleOutputBoundary).displayVehicleDetail(any(VehicleOutPutDS.class));
    }

    @Test
    void viewAllVehicles_Success() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        Vehicle v1 = new Vehicle("ABC-123", "Toyota", "Corolla", 5);
        Vehicle v2 = new Vehicle("XYZ-789", "Hyundai", "Tucson", 7);

        when(vehicleRepository.findAll()).thenReturn(List.of(v1, v2));

        List<VehicleOutPutDS> results = vehicleUseCase.viewAllVehicles();

        assertEquals(2, results.size());
        verify(vehicleOutputBoundary).displayVehicleDetailsList(anyList());
    }

    @Test
    void addVehicle_AlreadyExists_ShouldThrow() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        Vehicle existing = new Vehicle("ABC-123", "Toyota", "Corolla", 5);
        VehicleInputDS input = new VehicleInputDS("ABC-123", "Toyota", "Corolla", 5);

        when(vehicleRepository.findByPlateNumber("ABC-123")).thenReturn(Optional.of(existing));

        assertThrows(IllegalArgumentException.class, () -> vehicleUseCase.addVehicle(input));

    }

    @Test
    void addVehicle_InvalidInput_ShouldThrow() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        VehicleInputDS invalidInput = new VehicleInputDS("", "Toyota", "Corolla", 5);
        assertThrows(IllegalArgumentException.class, () -> vehicleUseCase.addVehicle(invalidInput));
    }

    @Test
    void updateVehicle_NotFound_ShouldThrow() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        VehicleInputDS input = new VehicleInputDS("UNKNOWN", "Tesla", "Model 3", 4);
        when(vehicleRepository.findByPlateNumber("UNKNOWN")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> vehicleUseCase.updateVehicle(input));
    }

    @Test
    void removeVehicle_NotFound_ShouldThrow() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        when(vehicleRepository.findByPlateNumber("XYZ-000")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> vehicleUseCase.removeVehicle("XYZ-000"));
    }

    @Test
    void removeVehicle_InvalidPlate_ShouldThrow() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        assertThrows(IllegalArgumentException.class, () -> vehicleUseCase.removeVehicle(""));
    }

    @Test
    void getVehicleByPlateNumber_NotFound_ShouldThrow() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        when(vehicleRepository.findByPlateNumber("MISSING-1")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> vehicleUseCase.getVehicleByPlateNumber("MISSING-1"));

    }

    @Test
    void viewAllVehicles_Empty_ShouldThrow() {
        vehicleManagementServices = new VehicleManagementServices();
        vehicleRepository = mock(VehicleRepository.class);
        vehicleOutputBoundary = mock(VehicleOutputBoundary.class);
        vehicleUseCase = new VehicleUseCase(vehicleManagementServices, vehicleRepository, vehicleOutputBoundary);

        when(vehicleRepository.findAll()).thenReturn(Collections.emptyList());

        assertThrows(IllegalArgumentException.class, () -> vehicleUseCase.viewAllVehicles());

    }
    @Test
    void addEmployee_Success() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);


        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        EmployeeInputDS input = new EmployeeInputDS(contact, "IT", "Developer", "john.doe@example.com", List.of("EMPLOYEE"));
        when(employeeRepository.findByPhoneNumber("+251912345678")).thenReturn(Optional.empty());
        when(employeeRepository.save(any(Employee.class))).thenAnswer(invocation -> invocation.getArgument(0));

        EmployeeOutPutDS result = employeeUseCase.addEmployee(input);

        assertEquals("john.doe@example.com", result.getEmail());
        assertEquals("IT", result.getDepartment());
        assertEquals("Developer", result.getPosition());
        verify(employeeRepository).save(any(Employee.class));
        verify(employeeOutputBoundary).displayEmployeeDetail(any(EmployeeOutPutDS.class));
    }

    @Test
    void updateEmployee_Success() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        Employee existing = new Employee(contact, "IT", "Developer", "john@example.com", List.of(UserRole.EMPLOYEE));
        EmployeeInputDS input = new EmployeeInputDS(contact, "Finance", "Analyst", "john.new@example.com", List.of("ADMIN"));

        when(employeeRepository.findByPhoneNumber("+251912345678")).thenReturn(Optional.of(existing));
        when(employeeRepository.update(any(Employee.class))).thenAnswer(invocation -> invocation.getArgument(0));

        EmployeeOutPutDS result = employeeUseCase.updateEmployee(input);

        assertEquals("Finance", result.getDepartment());
        assertEquals("Analyst", result.getPosition());
        verify(employeeRepository).update(any(Employee.class));
        verify(employeeOutputBoundary).displayEmployeeDetail(any(EmployeeOutPutDS.class));
    }

    @Test
    void deleteEmployee_Success() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        Employee existing = new Employee(contact, "IT", "Developer", "john@example.com", List.of(UserRole.EMPLOYEE));
        when(employeeRepository.findByPhoneNumber("+251912345678")).thenReturn(Optional.of(existing));

        employeeUseCase.deleteEmployee(contact);

        verify(employeeRepository).deleteByPhoneNumber("+251912345678");
    }

    @Test
    void getEmployeeByContactDetail_Success() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        Employee existing = new Employee(contact, "IT", "Developer", "john@example.com", List.of(UserRole.EMPLOYEE));
        when(employeeRepository.findByPhoneNumber("+251912345678")).thenReturn(Optional.of(existing));

        EmployeeOutPutDS result = employeeUseCase.getEmployeeByContactDetail(contact);

        assertEquals("IT", result.getDepartment());
        assertEquals("Developer", result.getPosition());
        verify(employeeOutputBoundary).displayEmployeeDetail(any(EmployeeOutPutDS.class));
    }

    @Test
    void getAllEmployees_Success() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);

        ContactDetail c1 = new ContactDetail("John", "Doe", "+251912345678");
        ContactDetail c2 = new ContactDetail("Jane", "Smith", "0911122233");

        Employee e1 = new Employee(c1, "IT", "Dev", "john@example.com", List.of(UserRole.EMPLOYEE));
        Employee e2 = new Employee(c2, "Finance", "Analyst", "jane@example.com", List.of(UserRole.EMPLOYEE));

        when(employeeRepository.findAll()).thenReturn(List.of(e1, e2));

        List<EmployeeOutPutDS> result = employeeUseCase.getAllEmployees();

        assertEquals(2, result.size());
        verify(employeeOutputBoundary).displayEmployeeDetails(anyList());
    }

    @Test
    void addEmployee_AlreadyExists_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        Employee existing = new Employee(contact, "IT", "Developer", "john@example.com", List.of(UserRole.EMPLOYEE));
        EmployeeInputDS input = new EmployeeInputDS(contact, "IT", "Developer", "john@example.com", List.of("EMPLOYEE"));

        when(employeeRepository.findByPhoneNumber("+251912345678")).thenReturn(Optional.of(existing));

        assertThrows(IllegalArgumentException.class, () -> employeeUseCase.addEmployee(input));

    }

    @Test
    void addEmployee_InvalidEmail_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        EmployeeInputDS invalidInput = new EmployeeInputDS(contact, "IT", "Dev", "invalid-email", List.of("EMPLOYEE"));
        assertThrows(IllegalArgumentException.class, () -> employeeUseCase.addEmployee(invalidInput));
    }

    @Test
    void updateEmployee_NotFound_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        EmployeeInputDS input = new EmployeeInputDS(contact, "Finance", "Analyst", "john@example.com", List.of("EMPLOYEE"));

        when(employeeRepository.findByPhoneNumber("+251912345678")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> employeeUseCase.updateEmployee(input));
    }

    @Test
    void deleteEmployee_NotFound_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        when(employeeRepository.findByPhoneNumber("+251912345678")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> employeeUseCase.deleteEmployee(contact));
    }

    @Test
    void getEmployeeByContactDetail_NotFound_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        when(employeeRepository.findByPhoneNumber("+251912345678")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> employeeUseCase.getEmployeeByContactDetail(contact));
    }

    @Test
    void getAllEmployees_Empty_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        employeeRepository = mock(EmployeeRepository.class);
        employeeOutputBoundary = mock(EmployeeOutputBoundary.class);
        employeeUseCase = new EmployeeUseCase(userManagementServices, employeeRepository, employeeOutputBoundary);

        when(employeeRepository.findAll()).thenReturn(Collections.emptyList());

        assertThrows(IllegalArgumentException.class, () -> employeeUseCase.getAllEmployees());
    }

    @Test
    void addDriver_Success() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        DriverInputDS input = new DriverInputDS(contact, "LIC123");
        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.empty());
        when(driverRepository.save(any(Driver.class))).thenAnswer(invocation -> invocation.getArgument(0));

        DriverOutPutDS result = driverUseCase.addDriver(input);

        assertEquals("LIC123", result.getLicenseNumber());
        assertEquals(DriverStatus.AVAILABLE, result.getStatus());
        verify(driverRepository).save(any(Driver.class));
        verify(driverOutputBoundary).displayDriver(any(DriverOutPutDS.class));
    }

    @Test
    void updateDriver_Success() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);


        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        Driver existing = new Driver(contact, "LIC123");
        DriverInputDS input = new DriverInputDS(contact, "LIC123");

        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.of(existing));
        when(driverRepository.update(any(Driver.class))).thenAnswer(invocation -> invocation.getArgument(0));

        DriverOutPutDS result = driverUseCase.updateDriver(input);

        assertEquals("LIC123", result.getLicenseNumber());
        verify(driverRepository).update(any(Driver.class));
        verify(driverOutputBoundary).displayDriver(any(DriverOutPutDS.class));
    }

    @Test
    void deactivateDriver_Success() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        Driver existing = new Driver(contact, "LIC123");
        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.of(existing));
        when(driverRepository.update(any(Driver.class))).thenAnswer(invocation -> invocation.getArgument(0));

        DriverOutPutDS result = driverUseCase.deactivateDriver("LIC123");

        assertEquals("LIC123", result.getLicenseNumber());
        verify(driverRepository).update(any(Driver.class));
        verify(driverOutputBoundary).displayDriver(any(DriverOutPutDS.class));
    }

    @Test
    void activateDriver_Success() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        Driver existing = new Driver(contact, "LIC123");
        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.of(existing));
        when(driverRepository.update(any(Driver.class))).thenAnswer(invocation -> invocation.getArgument(0));

        DriverOutPutDS result = driverUseCase.activateDriver("LIC123");

        assertEquals("LIC123", result.getLicenseNumber());
        verify(driverRepository).update(any(Driver.class));
        verify(driverOutputBoundary).displayDriver(any(DriverOutPutDS.class));
    }

    @Test
    void deleteDriver_Success() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        Driver existing = new Driver(contact, "LIC123");
        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.of(existing));

        driverUseCase.deleteDriver("LIC123");

        verify(driverRepository).deleteByLicenseNumber("LIC123");
    }

    @Test
    void getDriverByLicenseNumber_Success() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        Driver existing = new Driver(contact, "LIC123");
        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.of(existing));

        DriverOutPutDS result = driverUseCase.getDriverByLicenseNumber("LIC123");

        assertEquals("LIC123", result.getLicenseNumber());
        verify(driverOutputBoundary).displayDriver(any(DriverOutPutDS.class));
    }

    @Test
    void getAllDrivers_Success() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        ContactDetail c1 = new ContactDetail("John", "Doe", "+251912345678");
        ContactDetail c2 = new ContactDetail("Jane", "Smith", "0911122233");

        Driver d1 = new Driver(c1, "L1");
        Driver d2 = new Driver(c2, "L2");

        when(driverRepository.findAll()).thenReturn(List.of(d1, d2));

        List<DriverOutPutDS> result = driverUseCase.getAllDrivers();

        assertEquals(2, result.size());
        verify(driverOutputBoundary).displayDriverList(anyList());
    }
    @Test
    void addDriver_AlreadyExists_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        Driver existing = new Driver(contact, "LIC123");
        DriverInputDS input = new DriverInputDS(contact, "LIC123");

        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.of(existing));

        assertThrows(IllegalArgumentException.class, () -> driverUseCase.addDriver(input));
    }

    @Test
    void addDriver_InvalidLicenseNumber_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        DriverInputDS invalidInput = new DriverInputDS(contact, "");
        assertThrows(IllegalArgumentException.class, () -> driverUseCase.addDriver(invalidInput));
    }

    @Test
    void updateDriver_NotFound_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        ContactDetail contact = new ContactDetail("John", "Doe", "+251912345678");
        DriverInputDS input = new DriverInputDS(contact, "LIC123");

        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> driverUseCase.updateDriver(input));
    }

    @Test
    void deactivateDriver_NotFound_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> driverUseCase.deactivateDriver("LIC123"));
    }

    @Test
    void activateDriver_NotFound_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> driverUseCase.activateDriver("LIC123"));
    }

    @Test
    void deleteDriver_NotFound_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> driverUseCase.deleteDriver("LIC123"));
    }

    @Test
    void getDriverByLicenseNumber_NotFound_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        when(driverRepository.findByLicenseNumber("LIC123")).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> driverUseCase.getDriverByLicenseNumber("LIC123"));
    }

    @Test
    void getAllDrivers_Empty_ShouldThrow() {
        userManagementServices = new UserManagementServices();
        driverRepository = mock(DriverRepository.class);
        driverOutputBoundary = mock(DriverOutputBoundary.class);
        driverUseCase = new DriverUseCase(userManagementServices, driverRepository, driverOutputBoundary);

        when(driverRepository.findAll()).thenReturn(Collections.emptyList());

        assertThrows(IllegalArgumentException.class, () -> driverUseCase.getAllDrivers());
    }
    @Test
    void createVehicleRequest_Success() {
        createVehicleRequestServices = new CreateVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        outputBoundary = mock(AddVehicleRequestOutputBoundary.class);
        useCase = new AddVehicleRequestUseCase(createVehicleRequestServices, employeeRepository, vehicleRequestRepository, outputBoundary);
        ContactDetail requesterContact = new ContactDetail("Tekia", "Tekle", "+251911223344");
        ContactDetail passengerContact = new ContactDetail("John", "Doe", "+911223345");
        // Arrange
        Employee requester = new Employee(requesterContact, "Software", "Software", "software@malam.com", List.of(UserRole.EMPLOYEE));
        Employee passenger = new Employee(passengerContact, "Software", "Software", "software@malam.com", List.of(UserRole.EMPLOYEE));
        CreateVehicleRequestInputDS inputDS = new CreateVehicleRequestInputDS(
                requesterContact,
                List.of(new ContactDetail("John", "Doe", "+911223345")), "Main Office", "Airport", "Official Visit", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3), 3, "None", PriorityLevel.HIGH);

        when(employeeRepository.findByPhoneNumber(requesterContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(employeeRepository.findByPhoneNumber(passengerContact.getPhoneNumber())).thenReturn(Optional.of(passenger));
        when(vehicleRequestRepository.findByRequesterContactDetail(requesterContact)).thenReturn(Collections.emptyList());
        when(vehicleRequestRepository.save(any(VehicleRequest.class))).thenAnswer(inv -> inv.getArgument(0));

        // Act
        VehicleRequestOutPutDS result = useCase.createVehicleRequest(inputDS);

        // Assert
        assertNotNull(result);
        assertEquals("Airport", result.getDestination());
        assertEquals(PriorityLevel.HIGH, result.getPriority());
        verify(vehicleRequestRepository).save(any(VehicleRequest.class));
        verify(outputBoundary).displayAddedVehicleRequest(any(VehicleRequestOutPutDS.class));
    }

    @Test
    void updateVehicleRequest_Success() {
        createVehicleRequestServices = new CreateVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        outputBoundary = mock(AddVehicleRequestOutputBoundary.class);
        useCase = new AddVehicleRequestUseCase(createVehicleRequestServices, employeeRepository, vehicleRequestRepository, outputBoundary);
        ContactDetail requesterContact = new ContactDetail("Tekia", "Tekle", "+251911223344");

        Employee requester = new Employee(requesterContact,"Software", "Software", "software@malam.com", List.of(UserRole.EMPLOYEE));
        VehicleRequest existing = new VehicleRequest();
        existing.setRequester(requester);
        existing.setStatus(RequestStatus.PENDING);
        existing.setRequestNumber("REQ-001");

        CreateVehicleRequestInputDS inputDS = new CreateVehicleRequestInputDS(
                requesterContact,
                List.of(),
                "HQ",
                "Field Office",
                "Inspection",
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(2),
                LocalDateTime.now().plusDays(3),
                2,
                "",
                PriorityLevel.MEDIUM
        );

        when(employeeRepository.findByPhoneNumber(requesterContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(vehicleRequestRepository.findByRequesterContactDetail(requesterContact)).thenReturn(List.of(existing));
        when(vehicleRequestRepository.update(any(VehicleRequest.class))).thenAnswer(inv -> inv.getArgument(0));

        VehicleRequestOutPutDS result = useCase.updateVehicleRequest(inputDS);

        assertNotNull(result);
        assertEquals("Field Office", result.getDestination());
        verify(vehicleRequestRepository).update(any(VehicleRequest.class));
        verify(outputBoundary).displayAddedVehicleRequest(any(VehicleRequestOutPutDS.class));
    }

    @Test
    void cancelVehicleRequest_Success() {
        createVehicleRequestServices = new CreateVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        outputBoundary = mock(AddVehicleRequestOutputBoundary.class);
        useCase = new AddVehicleRequestUseCase(createVehicleRequestServices, employeeRepository, vehicleRequestRepository, outputBoundary);
        ContactDetail requesterContact = new ContactDetail("Tekia", "Tekle", "+251911223344");

        Employee requester = new Employee(requesterContact, "Software", "Software", "software@malam.com", List.of(UserRole.EMPLOYEE));
        VehicleRequest pending = new VehicleRequest();
        pending.setRequester(requester);
        pending.setRequestNumber("REQ-123");
        pending.setStatus(RequestStatus.PENDING);

        when(employeeRepository.findByPhoneNumber(requesterContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(vehicleRequestRepository.findByRequesterContactDetail(requesterContact)).thenReturn(List.of(pending));
        when(vehicleRequestRepository.update(any(VehicleRequest.class))).thenAnswer(inv -> inv.getArgument(0));

        VehicleRequestOutPutDS result = useCase.cancelVehicleRequest(requesterContact);

        assertNotNull(result);
        assertEquals(RequestStatus.CANCELLED, result.getStatus());
        verify(vehicleRequestRepository).update(any(VehicleRequest.class));
    }
    @Test
    void createVehicleRequest_Fails_WhenRequesterNotFound() {
        createVehicleRequestServices = new CreateVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        outputBoundary = mock(AddVehicleRequestOutputBoundary.class);
        useCase = new AddVehicleRequestUseCase(createVehicleRequestServices, employeeRepository, vehicleRequestRepository, outputBoundary);
        ContactDetail requesterContact = new ContactDetail("Tekia", "Tekle", "+251911223344");

        CreateVehicleRequestInputDS inputDS = new CreateVehicleRequestInputDS(requesterContact, List.of(), "A", "B", "Purpose", LocalDateTime.now(), LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), 1, "", PriorityLevel.LOW);

        when(employeeRepository.findByPhoneNumber(requesterContact.getPhoneNumber())).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> useCase.createVehicleRequest(inputDS));
    }

    @Test
    void createVehicleRequest_Fails_WhenPendingRequestExists() {
        createVehicleRequestServices = new CreateVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        outputBoundary = mock(AddVehicleRequestOutputBoundary.class);
        useCase = new AddVehicleRequestUseCase(createVehicleRequestServices, employeeRepository, vehicleRequestRepository, outputBoundary);
        ContactDetail requesterContact = new ContactDetail("Tekia", "Tekle", "+251911223344");

        Employee requester = new Employee( requesterContact,"Software", "Software", "software@malam.com", List.of(UserRole.EMPLOYEE));
        VehicleRequest pending = new VehicleRequest();
        pending.setRequester(requester);
        pending.setStatus(RequestStatus.PENDING);

        CreateVehicleRequestInputDS inputDS = new CreateVehicleRequestInputDS(requesterContact, List.of(), "A", "B", "Purpose", LocalDateTime.now(), LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), 1, "", PriorityLevel.LOW);

        when(employeeRepository.findByPhoneNumber(requesterContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(vehicleRequestRepository.findByRequesterContactDetail(requesterContact)).thenReturn(List.of(pending));
        assertThrows(IllegalArgumentException.class, () -> useCase.createVehicleRequest(inputDS));
    }

    @Test
    void updateVehicleRequest_Fails_WhenNoPendingRequest() {
        createVehicleRequestServices = new CreateVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        outputBoundary = mock(AddVehicleRequestOutputBoundary.class);
        useCase = new AddVehicleRequestUseCase(createVehicleRequestServices, employeeRepository, vehicleRequestRepository, outputBoundary);
        ContactDetail requesterContact = new ContactDetail("Tekia", "Tekle", "+251911223344");

        Employee requester = new Employee(requesterContact,"Software", "developer","software@malam.com", List.of(UserRole.EMPLOYEE));
        VehicleRequest completed = new VehicleRequest();
        completed.setRequester(requester);
        completed.setStatus(RequestStatus.APPROVED);

        CreateVehicleRequestInputDS inputDS = new CreateVehicleRequestInputDS(requesterContact, List.of(), "A", "B", "Purpose", LocalDateTime.now(), LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), 1, "", PriorityLevel.LOW);

        when(employeeRepository.findByPhoneNumber(requesterContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(vehicleRequestRepository.findByRequesterContactDetail(requesterContact)).thenReturn(List.of(completed));

        assertThrows(IllegalArgumentException.class, () -> useCase.updateVehicleRequest(inputDS));
    }

    @Test
    void cancelVehicleRequest_Fails_WhenNoPendingRequest() {
        createVehicleRequestServices = new CreateVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        outputBoundary = mock(AddVehicleRequestOutputBoundary.class);
        useCase = new AddVehicleRequestUseCase(createVehicleRequestServices, employeeRepository, vehicleRequestRepository, outputBoundary);
        ContactDetail requesterContact = new ContactDetail("Tekia", "Tekle", "+251911223344");

        Employee requester = new Employee(requesterContact,"Software", "Software", "software@malam.com", List.of(UserRole.EMPLOYEE));
        VehicleRequest approved = new VehicleRequest();
        approved.setRequester(requester);
        approved.setStatus(RequestStatus.APPROVED);

        when(employeeRepository.findByPhoneNumber(requesterContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(vehicleRequestRepository.findByRequesterContactDetail(requesterContact)).thenReturn(List.of(approved));
        assertThrows(IllegalArgumentException.class, () -> useCase.cancelVehicleRequest(requesterContact));
    }

    @Test
    void getVehicleRequestByRequestNumber_Fails_WhenNotFound() {
        createVehicleRequestServices = new CreateVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        outputBoundary = mock(AddVehicleRequestOutputBoundary.class);
        useCase = new AddVehicleRequestUseCase(createVehicleRequestServices, employeeRepository, vehicleRequestRepository, outputBoundary);
        ContactDetail requesterContact = new ContactDetail("Tekia", "Tekle", "+251911223344");

        when(vehicleRequestRepository.findByRequestNumber("REQ-999")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> useCase.getVehicleRequestByRequestNumber("REQ-999"));
    }

    @Test
    void getVehicleRequestsByContactDetail_Fails_WhenRequesterNotFound() {
        createVehicleRequestServices = new CreateVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        outputBoundary = mock(AddVehicleRequestOutputBoundary.class);
        useCase = new AddVehicleRequestUseCase(createVehicleRequestServices, employeeRepository, vehicleRequestRepository, outputBoundary);
        ContactDetail requesterContact = new ContactDetail("Tekia", "Tekle", "+251911223344");

        when(employeeRepository.findByPhoneNumber(requesterContact.getPhoneNumber())).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> useCase.getVehicleRequestsByContactDetail(requesterContact));
    }
    private TrackVehicleRequestServices trackVehicleRequestServices;
    private TrackVehicleRequestOutputBoundary trackVehicleRequestOutputBoundary;
    private TrackVehicleRequestUseCase trackVehicleRequestUseCase;
    @BeforeEach
    void setUp() {

    }
    @Test
    void trackVehicleRequest_Success() {
        trackVehicleRequestServices = new TrackVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        driverRepository = mock(DriverRepository.class);
        vehicleRepository = mock(VehicleRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        trackVehicleRequestOutputBoundary = mock(TrackVehicleRequestOutputBoundary.class);
        trackVehicleRequestUseCase = new TrackVehicleRequestUseCase(trackVehicleRequestServices, employeeRepository, driverRepository, vehicleRepository, vehicleRequestRepository, trackVehicleRequestOutputBoundary);

        ContactDetail trackerContact = new ContactDetail("Tekia", "Tekle", "+251911223344");
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee requester = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee tracker = new Employee(trackerContact, "HR", "Manager", "alice@example.com", List.of(UserRole.ADMIN));
        // Driver
        Driver driver = new Driver(driverContact, "ML12345");
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        VehicleRequest vehicleRequest = new VehicleRequest(requester, "REQ-001", "Airport", "Official", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), PriorityLevel.HIGH);

        // Arrange
        when(employeeRepository.findByPhoneNumber(trackerContact.getPhoneNumber())).thenReturn(Optional.of(tracker));
        when(employeeRepository.findByPhoneNumber(employeeContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(driverRepository.findAll()).thenReturn(List.of(driver));
        when(vehicleRepository.findAll()).thenReturn(List.of(vehicle));
        when(vehicleRequestRepository.findByRequestNumber("REQ-001")).thenReturn(Optional.of(vehicleRequest));
        when(vehicleRequestRepository.update(any(VehicleRequest.class))).thenAnswer(inv -> inv.getArgument(0));
        // Act
        VehicleRequestOutPutDS result = trackVehicleRequestUseCase.trackVehicleRequest("REQ-001", trackerContact);

        // Assert
        assertNotNull(result);
        assertEquals("REQ-001", result.getRequestNumber());
        assertEquals("Airport", result.getDestination());
        assertEquals(vehicle.getPlateNumber(), result.getAssignedPlateNumber());
        assertEquals(driver.getContactDetail().getPhoneNumber(), result.getAssignedDriverContactDetail().getPhoneNumber());

        verify(vehicleRequestRepository).update(any(VehicleRequest.class));
        verify(trackVehicleRequestOutputBoundary).presentTrackVehicleResponse(any(VehicleRequestOutPutDS.class));
    }

    @Test
    void getTrackedRequestByRequestNumber_Success() {
        trackVehicleRequestServices = new TrackVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        driverRepository = mock(DriverRepository.class);
        vehicleRepository = mock(VehicleRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        trackVehicleRequestOutputBoundary = mock(TrackVehicleRequestOutputBoundary.class);
        trackVehicleRequestUseCase = new TrackVehicleRequestUseCase(trackVehicleRequestServices, employeeRepository, driverRepository, vehicleRepository, vehicleRequestRepository, trackVehicleRequestOutputBoundary);

        ContactDetail trackerContact = new ContactDetail("Tekia", "Tekle", "0911223344");
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee requester = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        // Driver
        Driver driver = new Driver(driverContact, "ML12345");
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        VehicleRequest vehicleRequest = new VehicleRequest(requester, "REQ-001", "Airport", "Official", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), PriorityLevel.HIGH);


        when(vehicleRequestRepository.findByRequestNumber("REQ-001")).thenReturn(Optional.of(vehicleRequest));

        VehicleRequestOutPutDS result = trackVehicleRequestUseCase.getTrackedRequestByRequestNumber("REQ-001");

        assertNotNull(result);
        assertEquals("REQ-001", result.getRequestNumber());
        assertEquals("Airport", result.getDestination());
        verify(trackVehicleRequestOutputBoundary).presentTrackVehicleResponse(any(VehicleRequestOutPutDS.class));
    }

    @Test
    void getAllTrackedRequests_Success() {
        trackVehicleRequestServices = new TrackVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        driverRepository = mock(DriverRepository.class);
        vehicleRepository = mock(VehicleRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        trackVehicleRequestOutputBoundary = mock(TrackVehicleRequestOutputBoundary.class);
        trackVehicleRequestUseCase = new TrackVehicleRequestUseCase(trackVehicleRequestServices, employeeRepository, driverRepository, vehicleRepository, vehicleRequestRepository, trackVehicleRequestOutputBoundary);

        ContactDetail trackerContact = new ContactDetail("Tekia", "Tekle", "+251911223344");
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee requester = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee tracker = new Employee(trackerContact, "HR", "Manager", "alice@example.com", List.of(UserRole.ADMIN));
        // Driver
        Driver driver = new Driver(driverContact, "ML12345");
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        VehicleRequest vehicleRequest = new VehicleRequest(requester, "REQ-001", "Airport", "Official", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), PriorityLevel.HIGH);

        // Arrange
        when(employeeRepository.findByPhoneNumber(trackerContact.getPhoneNumber())).thenReturn(Optional.of(tracker));
        when(employeeRepository.findByPhoneNumber(employeeContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(driverRepository.findAll()).thenReturn(List.of(driver));
        when(vehicleRepository.findAll()).thenReturn(List.of(vehicle));
        when(vehicleRequestRepository.findByRequestNumber("REQ-001")).thenReturn(Optional.of(vehicleRequest));
        when(vehicleRequestRepository.update(any(VehicleRequest.class))).thenAnswer(inv -> inv.getArgument(0));
        // Act
        trackVehicleRequestUseCase.trackVehicleRequest("REQ-001", trackerContact);

        when(vehicleRequestRepository.findAll()).thenReturn(List.of(vehicleRequest));
        List<VehicleRequestOutPutDS> result = trackVehicleRequestUseCase.getAllTrackedRequests();
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Airport", result.get(0).getDestination());
        verify(trackVehicleRequestOutputBoundary).presentTrackVehicleRequestResponses(anyList());
    }
    @Test
    void trackVehicleRequest_Fails_WhenRequestNotFound() {
        trackVehicleRequestServices = new TrackVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        driverRepository = mock(DriverRepository.class);
        vehicleRepository = mock(VehicleRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        trackVehicleRequestOutputBoundary = mock(TrackVehicleRequestOutputBoundary.class);
        trackVehicleRequestUseCase = new TrackVehicleRequestUseCase(trackVehicleRequestServices, employeeRepository, driverRepository, vehicleRepository, vehicleRequestRepository, trackVehicleRequestOutputBoundary);

        ContactDetail trackerContact = new ContactDetail("Tekia", "Tekle", "0911223344");
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee requester = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        // Driver
        Driver driver = new Driver(driverContact, "ML12345");
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        VehicleRequest vehicleRequest = new VehicleRequest(requester, "REQ-001", "Airport", "Official", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), PriorityLevel.HIGH);
        when(employeeRepository.findByPhoneNumber(trackerContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(driverRepository.findByPhoneNumber(driverContact.getPhoneNumber())).thenReturn(Optional.of(driver));
        when(vehicleRepository.findByPlateNumber("ABC-123")).thenReturn(Optional.of(vehicle));

        when(vehicleRequestRepository.findByRequestNumber("REQ-404")).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> trackVehicleRequestUseCase.trackVehicleRequest("REQ-404", trackerContact));
    }

    @Test
    void trackVehicleRequest_Fails_WhenRequestNumberIsInvalid() {
        trackVehicleRequestServices = new TrackVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        driverRepository = mock(DriverRepository.class);
        vehicleRepository = mock(VehicleRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        trackVehicleRequestOutputBoundary = mock(TrackVehicleRequestOutputBoundary.class);
        trackVehicleRequestUseCase = new TrackVehicleRequestUseCase(trackVehicleRequestServices, employeeRepository, driverRepository, vehicleRepository, vehicleRequestRepository, trackVehicleRequestOutputBoundary);

        ContactDetail trackerContact = new ContactDetail("Tekia", "Tekle", "0911223344");
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee requester = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        // Driver
        Driver driver = new Driver(driverContact, "ML12345");
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        VehicleRequest vehicleRequest = new VehicleRequest(requester, "REQ-001", "Airport", "Official", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), PriorityLevel.HIGH);
        when(employeeRepository.findByPhoneNumber(trackerContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(driverRepository.findByPhoneNumber(driverContact.getPhoneNumber())).thenReturn(Optional.of(driver));
        when(vehicleRepository.findByPlateNumber("ABC-123")).thenReturn(Optional.of(vehicle));

        assertThrows(IllegalArgumentException.class, () -> trackVehicleRequestUseCase.trackVehicleRequest("", trackerContact));
    }

    @Test
    void trackVehicleRequest_Fails_WhenContactDetailInvalid() {
        trackVehicleRequestServices = new TrackVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        driverRepository = mock(DriverRepository.class);
        vehicleRepository = mock(VehicleRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        trackVehicleRequestOutputBoundary = mock(TrackVehicleRequestOutputBoundary.class);
        trackVehicleRequestUseCase = new TrackVehicleRequestUseCase(trackVehicleRequestServices, employeeRepository, driverRepository, vehicleRepository, vehicleRequestRepository, trackVehicleRequestOutputBoundary);

        ContactDetail trackerContact = new ContactDetail("Tekia", "Tekle", "0911223344");
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee requester = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        // Driver
        Driver driver = new Driver(driverContact, "ML12345");
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        VehicleRequest vehicleRequest = new VehicleRequest(requester, "REQ-001", "Airport", "Official", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), PriorityLevel.HIGH);

        ContactDetail invalidContact = new ContactDetail("", "", "notaphone");
        when(employeeRepository.findByPhoneNumber(trackerContact.getPhoneNumber())).thenReturn(Optional.of(requester));
        when(driverRepository.findByPhoneNumber(driverContact.getPhoneNumber())).thenReturn(Optional.of(driver));
        when(vehicleRepository.findByPlateNumber("ABC-123")).thenReturn(Optional.of(vehicle));
        when(vehicleRequestRepository.findByRequestNumber("REQ-001")).thenReturn(Optional.of(vehicleRequest));
        assertThrows(IllegalArgumentException.class, () -> trackVehicleRequestUseCase.trackVehicleRequest("REQ-001", invalidContact));
    }

    @Test
    void getTrackedRequestByRequestNumber_Fails_WhenNotFound() {
        trackVehicleRequestServices = new TrackVehicleRequestServices();
        employeeRepository = mock(EmployeeRepository.class);
        driverRepository = mock(DriverRepository.class);
        vehicleRepository = mock(VehicleRepository.class);
        vehicleRequestRepository = mock(VehicleRequestRepository.class);
        trackVehicleRequestOutputBoundary = mock(TrackVehicleRequestOutputBoundary.class);
        trackVehicleRequestUseCase = new TrackVehicleRequestUseCase(trackVehicleRequestServices, employeeRepository, driverRepository, vehicleRepository, vehicleRequestRepository, trackVehicleRequestOutputBoundary);

        ContactDetail trackerContact = new ContactDetail("Tekia", "Tekle", "0911223344");
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee requester = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        // Driver
        Driver driver = new Driver(driverContact, "ML12345");
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        VehicleRequest vehicleRequest = new VehicleRequest(requester, "REQ-001", "Airport", "Official", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), PriorityLevel.HIGH);

        when(vehicleRequestRepository.findByRequestNumber("REQ-404")).thenReturn(Optional.empty());

       assertThrows(IllegalArgumentException.class, () -> trackVehicleRequestUseCase.getTrackedRequestByRequestNumber("REQ-404"));
    }
//    @Test
//    void getAllTrackedRequests_Fails_WhenNoRequestsFound() {
//        trackVehicleRequestServices = new TrackVehicleRequestServices();
//        employeeRepository = mock(EmployeeRepository.class);
//        driverRepository = mock(DriverRepository.class);
//        vehicleRepository = mock(VehicleRepository.class);
//        vehicleRequestRepository = mock(VehicleRequestRepository.class);
//        trackVehicleRequestOutputBoundary = mock(TrackVehicleRequestOutputBoundary.class);
//        trackVehicleRequestUseCase = new TrackVehicleRequestUseCase(trackVehicleRequestServices, employeeRepository, driverRepository, vehicleRepository, vehicleRequestRepository, trackVehicleRequestOutputBoundary);
//
//        ContactDetail trackerContact = new ContactDetail("Tekia", "Tekle", "+251911223344");
//        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
//        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");
//
//        // Users
//        Employee requester = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
//        Employee tracker = new Employee(trackerContact, "HR", "Manager", "alice@example.com", List.of(UserRole.ADMIN));
//        // Driver
//        Driver driver = new Driver(driverContact, "ML12345");
//        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);
//
//        VehicleRequest vehicleRequest = new VehicleRequest(requester, "REQ-001", "Airport", "Official", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(2), PriorityLevel.HIGH);
//
//        // Arrange
//        when(employeeRepository.findByPhoneNumber(trackerContact.getPhoneNumber())).thenReturn(Optional.of(tracker));
//        when(employeeRepository.findByPhoneNumber(employeeContact.getPhoneNumber())).thenReturn(Optional.of(requester));
//        when(driverRepository.findAll()).thenReturn(List.of(driver));
//        when(vehicleRepository.findAll()).thenReturn(List.of(vehicle));
//        when(vehicleRequestRepository.findByRequestNumber("REQ-001")).thenReturn(Optional.of(vehicleRequest));
//        when(vehicleRequestRepository.findAll()).thenReturn(List.of(vehicleRequest));
//
//        List<VehicleRequestOutPutDS> result = trackVehicleRequestUseCase.getAllTrackedRequests();
//        assertEquals(Collections.emptyList(), result.size());
//        verify(trackVehicleRequestOutputBoundary, times(1)).presentTrackVehicleResponse(List.of());
//    }
}