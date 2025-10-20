package org.fleetmanagement;

import org.fleetmanagement.domain.model.*;
import org.fleetmanagement.domain.services.CreateVehicleRequestServices;
import org.fleetmanagement.domain.services.TrackVehicleRequestServices;
import org.fleetmanagement.domain.services.UserManagementServices;
import org.fleetmanagement.domain.services.VehicleManagementServices;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FleetManagementDomainTests {
    private VehicleManagementServices vehicleManagementServices;
    private UserManagementServices userManagementServices;
    private CreateVehicleRequestServices vehicleRequestService;
    private TrackVehicleRequestServices trackVehicleRequestService;

    @BeforeEach
    void setUp() {
        trackVehicleRequestService = new TrackVehicleRequestServices();
        vehicleRequestService = new CreateVehicleRequestServices();
        userManagementServices = new UserManagementServices();
        vehicleManagementServices = new VehicleManagementServices();
    }
    @Test
    void testAddVehicle_Success() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);

        Vehicle addedVehicle = vehicleManagementServices.addVehicle(
                vehicle.getPlateNumber(),
                vehicle.getMake(),
                vehicle.getModel(),
                vehicle.getSeatingCapacity());

        assertNotNull(vehicle);
        assertEquals("AB1234", addedVehicle.getPlateNumber());
        assertEquals("Toyota", addedVehicle.getMake());
        assertEquals("Corolla", addedVehicle.getModel());
        assertEquals(5, addedVehicle.getSeatingCapacity());
        assertEquals(VehicleStatus.AVAILABLE, addedVehicle.getStatus());
        assertEquals(100, addedVehicle.getFuelLevel());
        assertTrue(vehicleManagementServices.getVehicles().containsKey("AB1234"));
    }
    @Test
    void testGetVehicle_Success() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        Vehicle foundVehicle = vehicleManagementServices.getVehicle("AB1234");

        assertNotNull(vehicle);
        assertEquals("Toyota", foundVehicle.getMake());
        assertEquals("Corolla", foundVehicle.getModel());
    }
    @Test
    void testUpdateVehicle_Success() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        Vehicle updated = vehicleManagementServices.updateVehicle(vehicle.getPlateNumber(), "Hyundai", "Tucson", 7);

        assertEquals("Hyundai", updated.getMake());
        assertEquals("Tucson", updated.getModel());
        assertEquals(7, updated.getSeatingCapacity());
    }
    @Test
    void testRemoveVehicle_Success() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        vehicleManagementServices.removeVehicle(vehicle.getPlateNumber());

        assertFalse(vehicleManagementServices.getVehicles().containsKey("AB1234"));
    }
    @Test
    void testAddVehicle_InvalidPlateNumber_ShouldThrowException() {
        Vehicle vehicle = new Vehicle("", "Toyota", "Corolla", 5);

        assertThrows(IllegalArgumentException.class, () -> vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity()));
    }
    @Test
    void testAddVehicle_InvalidSeatingCapacity_ShouldThrowException() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", -1);

        assertThrows(IllegalArgumentException.class, () -> vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity()));
    }
    @Test
    void testGetVehicle_NotFound_ShouldThrowException() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        assertThrows(IllegalArgumentException.class, () -> vehicleManagementServices.getVehicle("UNKNOWN"));
    }
    @Test
    void testUpdateVehicle_NotFound_ShouldThrowException() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        assertThrows(IllegalArgumentException.class, () -> vehicleManagementServices.updateVehicle("UNKNOWN", "Tesla", "Model X", 5));
    }
    @Test
    void testGetVehicle_NullPlateNumber_ShouldThrowException() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        assertThrows(IllegalArgumentException.class, () -> vehicleManagementServices.getVehicle(null));
    }
    @Test
    void testUpdateVehicle_NullPlateNumber_ShouldThrowException() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        assertThrows(IllegalArgumentException.class, () -> vehicleManagementServices.updateVehicle(null, "Tesla", "Model X", 5));
    }
    @Test
    void testRemoveVehicle_NullPlateNumber_ShouldThrowException() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        assertThrows(IllegalArgumentException.class, () -> vehicleManagementServices.removeVehicle(null));
    }
    @Test
    void testUpdateVehicle_InvalidMake_ShouldThrowException() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        assertThrows(IllegalArgumentException.class, () -> vehicleManagementServices.updateVehicle("AB1234", "", "Tucson", 5));
    }
    @Test
    void testUpdateVehicle_InvalidModel_ShouldThrowException() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        assertThrows(IllegalArgumentException.class, () -> vehicleManagementServices.updateVehicle("AB1234", "Toyota", "", 5));
    }
    @Test
    void testUpdateVehicle_InvalidSeatingCapacity_ShouldThrowException() {
        Vehicle vehicle = new Vehicle("AB1234", "Toyota", "Corolla", 5);
        vehicleManagementServices.addVehicle(vehicle.getPlateNumber(), vehicle.getMake(), vehicle.getModel(), vehicle.getSeatingCapacity());

        assertThrows(IllegalArgumentException.class, () -> vehicleManagementServices.updateVehicle("AB1234", "Toyota", "Corolla", -1));
    }
    @Test
    void testCreateDriver_Success() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");
        Driver driver = new Driver(contactDetail, "DL12345");
        Driver addedDriver = userManagementServices.createDriver(driver.getContactDetail(), driver.getLicenseNumber());

        assertNotNull(addedDriver);
        assertEquals("DL12345", addedDriver.getLicenseNumber());
        assertEquals(DriverStatus.AVAILABLE, addedDriver.getStatus());
        assertTrue(addedDriver.isAvailable());
        assertEquals(UserRole.DRIVER, addedDriver.getUserRole());
        assertTrue(userManagementServices.getDriverMap().containsKey(addedDriver.getLicenseNumber()));
    }

    @Test
    void testUpdateDriver_Success() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");
        Driver driver = new Driver(contactDetail, "DL12345");
        Driver addedDriver = userManagementServices.createDriver(driver.getContactDetail(), driver.getLicenseNumber());

        Driver updated = userManagementServices.updateDriver(addedDriver.getLicenseNumber(), "Mike", "Smith","+251922334455", "DL99999");

        assertEquals("DL99999", updated.getLicenseNumber());
        assertEquals("Mike", updated.getContactDetail().getFirstName());
        assertEquals("Smith", updated.getContactDetail().getLastName());
        assertTrue(userManagementServices.getDriverMap().containsKey("DL99999"));
        assertFalse(userManagementServices.getDriverMap().containsKey("DL12345"));
    }

    @Test
    void testDeactivateDriver_Success() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");

        Driver driver = new Driver(contactDetail, "DL12345");
        Driver newDriver = userManagementServices.createDriver(driver.getContactDetail(),driver.getLicenseNumber());
        userManagementServices.deactivateDriver(newDriver.getLicenseNumber());

        Driver deactivatedDriver = userManagementServices.getDriverMap().get("DL12345");
        assertEquals(DriverStatus.NOT_AVAILABLE, deactivatedDriver.getStatus());
        assertFalse(deactivatedDriver.isAvailable());
    }

    @Test
    void testActivateDriver_Success() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");
        userManagementServices.createDriver(contactDetail, "DL12345");
        userManagementServices.deactivateDriver("DL12345");
        userManagementServices.activateDriver("DL12345");

        Driver driver = userManagementServices.getDriverMap().get("DL12345");
        assertEquals(DriverStatus.AVAILABLE, driver.getStatus());
        assertTrue(driver.isAvailable());
    }

    @Test
    void testRemoveDriver_Success() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");
        userManagementServices.createDriver(contactDetail, "DL12345");
        userManagementServices.removeDriver("DL12345");

        assertFalse(userManagementServices.getDriverMap().containsKey("DL12345"));
    }

    @Test
    void testCreateEmployee_Success() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");

        List<String> roles = List.of("EMPLOYEE", "DRIVER");
        Employee employee = userManagementServices.createEmployee(contactDetail, "HR", "Manager", "john.doe@example.com", roles, "DL12345");

        assertNotNull(employee);
        assertEquals("HR", employee.getDepartment());
        assertEquals("Manager", employee.getPosition());
        assertEquals("john.doe@example.com", employee.getEmail());
        assertEquals("DL12345", employee.getLicenseNumber());
        assertTrue(userManagementServices.getEmployeeMap().containsKey(contactDetail.getPhoneNumber()));
    }

    @Test
    void testUpdateEmployee_Success() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");

        List<String> roles = List.of("EMPLOYEE");
        userManagementServices.createEmployee(contactDetail, "HR", "Manager", "john.doe@example.com", roles, null);

        ContactDetail updatedContact = new ContactDetail("Jane", "Doe", contactDetail.getPhoneNumber());
        List<String> updatedRoles = List.of("EMPLOYEE", "DRIVER");

        Employee updated = userManagementServices.updateEmployee(updatedContact, "Finance", "Analyst",
                "jane.doe@example.com", updatedRoles, "DL54321");

        assertEquals("Finance", updated.getDepartment());
        assertEquals("Analyst", updated.getPosition());
        assertEquals("jane.doe@example.com", updated.getEmail());
        assertEquals("DL54321", updated.getLicenseNumber());
        assertEquals(2, updated.getUserRoles().size());
    }

    @Test
    void testRemoveEmployee_Success() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");
        List<String> roles = List.of("EMPLOYEE");
        userManagementServices.createEmployee(contactDetail, "IT", "Technician", "tech@example.com", roles, "DL12345");

        userManagementServices.removeEmployee(contactDetail);

        assertFalse(userManagementServices.getEmployeeMap().containsKey(contactDetail.getPhoneNumber()));
    }

    @Test
    void testGetEmployeeByContactDetail_Success() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");

        List<String> roles = List.of("EMPLOYEE");
        userManagementServices.createEmployee(contactDetail, "IT", "Technician", "tech@example.com", roles, "DL12345");

        Employee employee = userManagementServices.getEmployeeByContactDetail(contactDetail);

        assertNotNull(employee);
        assertEquals("IT", employee.getDepartment());
    }
    @Test
    void testCreateDriver_DuplicateLicense_ShouldThrowException() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");
        userManagementServices.createDriver(contactDetail, "DL12345");

        assertThrows(IllegalArgumentException.class, () -> userManagementServices.createDriver(contactDetail, "DL12345"));
    }

    @Test
    void testUpdateDriver_NotFound_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> userManagementServices.updateDriver("DL0000", "John", "Smith", "+251922334455", "DL1234"));
    }

    @Test
    void testUpdateDriver_NewLicenseAlreadyExists_ShouldThrowException() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");
        userManagementServices.createDriver(contactDetail, "DL1111");
        userManagementServices.createDriver(new ContactDetail("Jane", "Smith", "+251922334455"), "DL2222");

        assertThrows(IllegalArgumentException.class, () -> userManagementServices.updateDriver("DL1111", "John", "Doe", "+251922334455", "DL2222"));
    }

    @Test
    void testDeactivateDriver_NotFound_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> userManagementServices.deactivateDriver("DL9999"));
    }

    @Test
    void testActivateDriver_NotFound_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> userManagementServices.activateDriver("DL9999"));
    }

    @Test
    void testRemoveDriver_NotFound_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> userManagementServices.removeDriver("DL0000"));
    }

    @Test
    void testCreateEmployee_InvalidEmail_ShouldThrowException() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");

        List<String> roles = List.of("EMPLOYEE");

        assertThrows(IllegalArgumentException.class, () -> userManagementServices.createEmployee(contactDetail, "HR", "Manager", "invalidEmail", roles, null));
    }

    @Test
    void testCreateEmployee_DuplicatePhone_ShouldThrowException() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");
        List<String> roles = List.of("EMPLOYEE");
        userManagementServices.createEmployee(contactDetail, "HR", "Manager", "john.doe@example.com", roles, "DL12345");

        assertThrows(IllegalArgumentException.class, () -> userManagementServices.createEmployee(contactDetail, "Finance", "Analyst", "finance@example.com", roles, "DL54321"));
    }

    @Test
    void testUpdateEmployee_NotFound_ShouldThrowException() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");
        List<String> roles = List.of("EMPLOYEE");
        assertThrows(IllegalArgumentException.class, () -> userManagementServices.updateEmployee(contactDetail, "HR", "Manager", "john@example.com", roles, "DL12345"));
    }

    @Test
    void testUpdateEmployee_InvalidRole_ShouldThrowException() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");

        List<String> roles = List.of("EMPLOYEE");
        userManagementServices.createEmployee(contactDetail, "HR", "Manager", "john.doe@example.com", roles, "DL12345");

        List<String> invalidRoles = List.of("UNKNOWN_ROLE");

        assertThrows(IllegalArgumentException.class, () -> userManagementServices.updateEmployee(contactDetail, "Finance", "Analyst", "john@example.com", invalidRoles, "DL54321"));
    }

    @Test
    void testRemoveEmployee_NotFound_ShouldThrowException() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");

        assertThrows(IllegalArgumentException.class, () -> userManagementServices.removeEmployee(contactDetail));
    }

    @Test
    void testGetEmployeeByContactDetail_NotFound_ShouldThrowException() {
        ContactDetail contactDetail = new ContactDetail("John", "Doe", "+251911223344");

        assertThrows(IllegalArgumentException.class, () -> userManagementServices.getEmployeeByContactDetail(contactDetail));
    }
    @Test
    void createVehicleRequest_Success_NoPassengers() {
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");

        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));

        vehicleRequestService.getEmployees().add(employee);
        VehicleRequest request = vehicleRequestService.createVehicleRequest(
                employee.getContactDetail(),
                "Airport",
                "Business trip",
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(1).plusHours(4),
                PriorityLevel.HIGH,
                null
        );

        assertNotNull(request);
        assertEquals(employeeContact.getPhoneNumber(), request.getRequester().getContactDetail().getPhoneNumber());
        assertEquals(0, request.getNumberOfPassengers());
        assertEquals(RequestStatus.PENDING, request.getStatus());
    }

    @Test
    void createVehicleRequest_Success_WithPassengers() {
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail passengerContact = new ContactDetail("Bob", "Johnson", "+251911000002");

        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee passenger = new Employee(passengerContact, "Finance", "Analyst", "bob@example.com", List.of(UserRole.EMPLOYEE));

        vehicleRequestService.getEmployees().add(employee);
        vehicleRequestService.getEmployees().add(passenger);
        VehicleRequest request = vehicleRequestService.createVehicleRequest(
                employee.getContactDetail(),
                "Conference Center",
                "Training",
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(1).plusHours(3),
                PriorityLevel.MEDIUM,
                List.of(passenger.getContactDetail())
        );

        assertNotNull(request);
        assertEquals(1, request.getNumberOfPassengers());
        assertEquals(RequestStatus.PENDING, request.getStatus());
        assertTrue(request.getPassengerContactDetails().contains(passengerContact));
    }

    @Test
    void updateVehicleRequest_Success() {
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail passengerContact = new ContactDetail("Bob", "Johnson", "+251911000002");

        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee passenger = new Employee(passengerContact, "Finance", "Analyst", "bob@example.com", List.of(UserRole.EMPLOYEE));

        vehicleRequestService.getEmployees().add(employee);
        vehicleRequestService.getEmployees().add(passenger);

        VehicleRequest request = vehicleRequestService.createVehicleRequest(
                employee.getContactDetail(),
                "Airport",
                "Business trip",
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(1).plusHours(4),
                PriorityLevel.HIGH,
                null
        );

        VehicleRequest updated = vehicleRequestService.updateVehicleRequest(
                employee.getContactDetail(),
                request.getRequestNumber(),
                "Hotel",
                "Client meeting",
                LocalDateTime.now().plusDays(2),
                LocalDateTime.now().plusDays(2).plusHours(2),
                PriorityLevel.URGENT,
                List.of(passenger.getContactDetail())
        );

        assertEquals("Hotel", updated.getDestination());
        assertEquals("Client meeting", updated.getPurpose());
        assertEquals(1, updated.getNumberOfPassengers());
        assertTrue(updated.getPassengerContactDetails().contains(passengerContact));
    }

    @Test
    void cancelVehicleRequest_Success() {
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail passengerContact = new ContactDetail("Bob", "Johnson", "+251911000002");

        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee passenger = new Employee(passengerContact, "Finance", "Analyst", "bob@example.com", List.of(UserRole.EMPLOYEE));
        vehicleRequestService.getEmployees().add(employee);
        vehicleRequestService.getEmployees().add(passenger);
        VehicleRequest request = vehicleRequestService.createVehicleRequest(
                employee.getContactDetail(),
                "Airport",
                "Business trip",
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(1).plusHours(4),
                PriorityLevel.HIGH,
                null
        );

        VehicleRequest canceled = vehicleRequestService.cancelVehicleRequest(employee.getContactDetail(), request.getRequestNumber());
        assertEquals(RequestStatus.CANCELLED, canceled.getStatus());
    }
    @Test
    void createVehicleRequest_EmployeeNotFound_ShouldThrow() {
        ContactDetail unknown = new ContactDetail("Unknown", "User", "0999000000");

        assertThrows(IllegalArgumentException.class, () -> vehicleRequestService.createVehicleRequest(unknown, "Airport", "Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.LOW, null));
    }

    @Test
    void createVehicleRequest_InvalidPassenger_ShouldThrow() {
        ContactDetail invalidPassenger = new ContactDetail("Charlie", "Brown", "0911999999");
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");

        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));

        assertThrows(IllegalArgumentException.class, () -> vehicleRequestService.createVehicleRequest(employee.getContactDetail(), "Airport", "Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.LOW, List.of(invalidPassenger)));
    }

    @Test
    void createVehicleRequest_PendingRequestExists_ShouldThrow() {
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");

        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));

        vehicleRequestService.getEmployees().add(employee);
        vehicleRequestService.createVehicleRequest(
                employee.getContactDetail(),
                "Airport",
                "Trip",
                LocalDateTime.now().plusDays(1),
                LocalDateTime.now().plusDays(1).plusHours(2),
                PriorityLevel.LOW,
                null
        );

        assertThrows(IllegalStateException.class, () -> vehicleRequestService.createVehicleRequest(employee.getContactDetail(), "Hotel", "Meeting", LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(2).plusHours(2), PriorityLevel.MEDIUM, null));
    }

    @Test
    void updateVehicleRequest_NotRequester_ShouldThrow() {
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail passengerContact = new ContactDetail("Bob", "Johnson", "+251911000002");

        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee passenger = new Employee(passengerContact, "Finance", "Analyst", "bob@example.com", List.of(UserRole.EMPLOYEE));

        vehicleRequestService.getEmployees().add(employee);
        vehicleRequestService.getEmployees().add(passenger);

        VehicleRequest request = vehicleRequestService.createVehicleRequest(employee.getContactDetail(), "Airport", "Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.LOW, null);

        assertThrows(IllegalStateException.class, () -> vehicleRequestService.updateVehicleRequest(passenger.getContactDetail(), request.getRequestNumber(), "Hotel", "Meeting", LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(2).plusHours(2), PriorityLevel.MEDIUM, null));
    }

    @Test
    void updateVehicleRequest_NonPending_ShouldThrow() {
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));

        vehicleRequestService.getEmployees().add(employee);
        VehicleRequest request = vehicleRequestService.createVehicleRequest(employee.getContactDetail(), "Airport", "Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.LOW, null);

        request.cancel(); // Make it non-pending

        assertThrows(IllegalStateException.class, () -> vehicleRequestService.updateVehicleRequest(employee.getContactDetail(), request.getRequestNumber(), "Hotel", "Meeting", LocalDateTime.now().plusDays(2),LocalDateTime.now().plusDays(2).plusHours(2), PriorityLevel.MEDIUM, null));
    }

    @Test
    void cancelVehicleRequest_NotRequester_ShouldThrow() {
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail passengerContact = new ContactDetail("Bob", "Johnson", "+251911000002");

        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee passenger = new Employee(passengerContact, "Finance", "Analyst", "bob@example.com", List.of(UserRole.EMPLOYEE));

        vehicleRequestService.getEmployees().add(employee);
        vehicleRequestService.getEmployees().add(passenger);
        VehicleRequest request = vehicleRequestService.createVehicleRequest(employee.getContactDetail(), "Airport", "Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.LOW, null);

        assertThrows(IllegalStateException.class, () -> vehicleRequestService.cancelVehicleRequest(passenger.getContactDetail(), request.getRequestNumber()));
    }

    @Test
    void cancelVehicleRequest_NonPending_ShouldThrow() {
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail passengerContact = new ContactDetail("Bob", "Johnson", "+251911000002");

        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        vehicleRequestService.getEmployees().add(employee);
        VehicleRequest request = vehicleRequestService.createVehicleRequest(employee.getContactDetail(), "Airport", "Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.LOW, null);

        request.cancel(); // Non-pending
        assertThrows(IllegalStateException.class, () -> vehicleRequestService.cancelVehicleRequest(employeeContact, request.getRequestNumber()));
    }

    @Test
    void trackRequest_Success_AssignsVehicleAndDriver() {
        // Contacts
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee admin = new Employee(new ContactDetail("Admin", "User", "+251911999999"), "AdminDept", "Admin", "admin@example.com", List.of(UserRole.ADMIN));

        // Driver
        Driver driver = new Driver(driverContact, "ML12345");

        // Vehicle
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        // Add to service
        trackVehicleRequestService.getEmployees().add(employee);
        trackVehicleRequestService.getEmployees().add(admin);
        trackVehicleRequestService.getDrivers().add(driver);
        trackVehicleRequestService.getVehicles().add(vehicle);

        // VehicleRequest
        VehicleRequest request = new VehicleRequest(employee, "REQ-1", "Airport", "Business Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.HIGH);
        request.setReturnTime(LocalDateTime.now().plusDays(1).plusHours(5));
        trackVehicleRequestService.getVehicleRequests().add(request);
        VehicleRequest tracked = trackVehicleRequestService.trackRequest("REQ-1", admin.getContactDetail());

        assertEquals(RequestStatus.APPROVED, tracked.getStatus());
        assertNotNull(tracked.getVehicle());
        assertNotNull(tracked.getDriver());
        assertEquals(DriverStatus.ON_SITE, tracked.getDriver().getStatus());
        assertEquals(VehicleStatus.IN_USE, tracked.getVehicle().getStatus());
    }
    @Test
    void getPendingApprovedRejectedRequests() {
        // Contacts
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee admin = new Employee(new ContactDetail("Admin", "User", "+251911999999"), "AdminDept", "Admin", "admin@example.com", List.of(UserRole.ADMIN));

        // Driver
        Driver driver = new Driver(driverContact, "ML12345");

        // Vehicle
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        // Add to service
        trackVehicleRequestService.getEmployees().add(employee);
        trackVehicleRequestService.getEmployees().add(admin);
        trackVehicleRequestService.getDrivers().add(driver);
        trackVehicleRequestService.getVehicles().add(vehicle);

        // VehicleRequest
        VehicleRequest request = new VehicleRequest(employee, "REQ-1", "Airport", "Business Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.HIGH);
        request.setReturnTime(LocalDateTime.now().plusDays(1).plusHours(5));
        trackVehicleRequestService.getVehicleRequests().add(request);

        VehicleRequest trackedRequest = trackVehicleRequestService.trackRequest("REQ-1", admin.getContactDetail());

        List<VehicleRequest> pending = trackVehicleRequestService.getPendingRequests();
        List<VehicleRequest> approved = trackVehicleRequestService.getApprovedRequests();
        List<VehicleRequest> rejected = trackVehicleRequestService.getRejectedRequests();

        assertTrue(pending.isEmpty());
        assertTrue(approved.contains(trackedRequest));
        assertTrue(rejected.isEmpty());
    }
    @Test
    void getAvailableDriversVehicles() {
        // Contacts
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee admin = new Employee(new ContactDetail("Admin", "User", "+251911999999"), "AdminDept", "Admin", "admin@example.com", List.of(UserRole.ADMIN));

        // Driver
        Driver driver = new Driver(driverContact, "ML12345");

        // Vehicle
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        // Add to service
        trackVehicleRequestService.getEmployees().add(employee);
        trackVehicleRequestService.getEmployees().add(admin);
        trackVehicleRequestService.getDrivers().add(driver);
        trackVehicleRequestService.getVehicles().add(vehicle);

        // VehicleRequest
        VehicleRequest request = new VehicleRequest(employee, "REQ-1", "Airport", "Business Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.HIGH);
        request.setReturnTime(LocalDateTime.now().plusDays(1).plusHours(5));
        trackVehicleRequestService.getVehicleRequests().add(request);

        List<Driver> availableDrivers = trackVehicleRequestService.getAvailableDrivers();
        List<Vehicle> availableVehicles = trackVehicleRequestService.getAvailableVehicles();

        assertTrue(availableDrivers.contains(driver));
        assertTrue(availableVehicles.contains(vehicle));
    }
    @Test
    void trackRequest_RequestNotFound_ShouldThrow() {
        // Contacts
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee admin = new Employee(new ContactDetail("Admin", "User", "+251911999999"), "AdminDept", "Admin", "admin@example.com", List.of(UserRole.ADMIN));

        // Driver
        Driver driver = new Driver(driverContact, "ML12345");

        // Vehicle
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        // Add to service
        trackVehicleRequestService.getEmployees().add(employee);
        trackVehicleRequestService.getEmployees().add(admin);
        trackVehicleRequestService.getDrivers().add(driver);
        trackVehicleRequestService.getVehicles().add(vehicle);

        // VehicleRequest
        VehicleRequest request = new VehicleRequest(employee, "REQ-1", "Airport", "Business Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.HIGH);
        request.setReturnTime(LocalDateTime.now().plusDays(1).plusHours(5));
        trackVehicleRequestService.getVehicleRequests().add(request);

        assertThrows(IllegalArgumentException.class, () -> trackVehicleRequestService.trackRequest("REQ-999", admin.getContactDetail()));
    }
    @Test
    void trackRequest_ApproverNotFound_ShouldThrow() {
        // Contacts
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee admin = new Employee(new ContactDetail("Admin", "User", "+251911999999"), "AdminDept", "Admin", "admin@example.com", List.of(UserRole.ADMIN));

        // Driver
        Driver driver = new Driver(driverContact, "ML12345");

        // Vehicle
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        // Add to service
        trackVehicleRequestService.getEmployees().add(employee);
        trackVehicleRequestService.getEmployees().add(admin);
        trackVehicleRequestService.getDrivers().add(driver);
        trackVehicleRequestService.getVehicles().add(vehicle);

        // VehicleRequest
        VehicleRequest request = new VehicleRequest(employee, "REQ-1", "Airport", "Business Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.HIGH);
        request.setReturnTime(LocalDateTime.now().plusDays(1).plusHours(5));
        trackVehicleRequestService.getVehicleRequests().add(request);

        ContactDetail unknownApprover = new ContactDetail("Unknown", "User", "0999000000");
        assertThrows(IllegalArgumentException.class, () -> trackVehicleRequestService.trackRequest("REQ-1", unknownApprover));
    }
    @Test
    void trackRequest_ApproverNotAdminOrReceptionist_ShouldThrow() {
        // Contacts
        ContactDetail employeeContact = new ContactDetail("Alice", "Smith", "+251911000001");
        ContactDetail driverContact = new ContactDetail("John", "Driver", "+251911000002");

        // Users
        Employee employee = new Employee(employeeContact, "HR", "Manager", "alice@example.com", List.of(UserRole.EMPLOYEE));
        Employee admin = new Employee(new ContactDetail("Admin", "User", "+251911999999"), "AdminDept", "Admin", "admin@example.com", List.of(UserRole.ADMIN));

        // Driver
        Driver driver = new Driver(driverContact, "ML12345");

        // Vehicle
        Vehicle vehicle = new Vehicle("ABC-123", "Toyota","cc",3);

        // Add to service
        trackVehicleRequestService.getEmployees().add(employee);
        trackVehicleRequestService.getEmployees().add(admin);
        trackVehicleRequestService.getDrivers().add(driver);
        trackVehicleRequestService.getVehicles().add(vehicle);

        // VehicleRequest
        VehicleRequest request = new VehicleRequest(employee, "REQ-1", "Airport", "Business Trip", LocalDateTime.now().plusDays(1), LocalDateTime.now().plusDays(1).plusHours(2), PriorityLevel.HIGH);
        request.setReturnTime(LocalDateTime.now().plusDays(1).plusHours(5));
        trackVehicleRequestService.getVehicleRequests().add(request);
        assertThrows(IllegalArgumentException.class, () -> trackVehicleRequestService.trackRequest("REQ-1", employeeContact));
    }
}
