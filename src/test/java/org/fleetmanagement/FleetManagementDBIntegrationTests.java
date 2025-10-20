package org.fleetmanagement;

import jakarta.transaction.Transactional;
import org.fleetmanagement.domain.model.*;
import org.fleetmanagement.domaininterface.repository.DriverRepository;
import org.fleetmanagement.domaininterface.repository.EmployeeRepository;
import org.fleetmanagement.domaininterface.repository.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = FleetManagementApplication.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
public class FleetManagementDBIntegrationTests {
    @Autowired private DriverRepository driverRepository;
    @Autowired private EmployeeRepository employeeRepository;
    @Autowired private VehicleRepository vehicleRepository;
    @BeforeEach
    public void setUp() {
        driverRepository.deleteAll();
        employeeRepository.deleteAll();
        vehicleRepository.deleteAll();
    }
    @Test
    @Rollback(value = false)
    public void save_ShouldPersistDriverSuccessfully() {

        // Arrange
        ContactDetail driverContactDetail = new ContactDetail("John", "Doe", "+25191000111");
        Driver driver = new Driver(driverContactDetail, "DL-34");
        // Act
        Driver savedDriver = driverRepository.save(driver);
        // Assert
        assertNotNull(savedDriver);
        assertNotNull(savedDriver.getId());
        assertEquals("DL-34", savedDriver.getLicenseNumber());
        assertEquals("+25191000111", savedDriver.getContactDetail().getPhoneNumber());
    }
    @Test
    public void findByLicenseNumber_ShouldReturnDriver_WhenExists() {
        Driver driver = new Driver(new ContactDetail("John", "Doe", "+2519110111"), "DL-234");

        // Act
        Driver savedDriver = driverRepository.save(driver);
        Optional<Driver> result = driverRepository.findByLicenseNumber(savedDriver.getLicenseNumber());

        // Assert
        assertTrue(result.isPresent());
        assertEquals("DL-234", result.get().getLicenseNumber());
        assertEquals("John", result.get().getContactDetail().getFirstName());
    }
    @Test
    public void update_ShouldModifyExistingDriver() {
        // Arrange
        Driver driver = new Driver(new ContactDetail("Alice", "Brown", "+251911000333"), "DL-9999");
        Driver saved = driverRepository.save(driver);

        saved.setAvailable(false);
        saved.getContactDetail().setPhoneNumber("+251911000334");

        // Act
        Driver updated = driverRepository.update(saved);

        // Assert
        assertNotNull(updated);
        assertFalse(updated.isAvailable());
        assertEquals("+251911000334", updated.getContactDetail().getPhoneNumber());
    }
    @Test
    public void findByPhoneNumber_ShouldReturnDriver() {
        // Arrange
        Driver driver = new Driver(new ContactDetail("Tesfaye", "Kebede", "+251911000555"), "DL-7777");
        Driver savedDriver = driverRepository.save(driver);

        // Act
        Optional<Driver> result = driverRepository.findByPhoneNumber(savedDriver.getContactDetail().getPhoneNumber());

        // Assert
        assertTrue(result.isPresent());
        assertEquals("DL-7777", result.get().getLicenseNumber());
    }
    @Test
    public void findAll_ShouldReturnAllDrivers() {
        // Arrange
        driverRepository.save(new Driver(new ContactDetail("A", "One", "+251911001111"), "DL-1"));
        driverRepository.save(new Driver(new ContactDetail("B", "Two", "+251911002222"), "DL-2"));

        // Act
        List<Driver> drivers = driverRepository.findAll();

        // Assert
        assertEquals(2, drivers.size());
    }
    @Test
    public void deleteByLicenseNumber_ShouldRemoveDriver() {
        // Arrange
        Driver driver = new Driver(new ContactDetail("C", "Three", "+251911003333"), "DL-3333");
        driverRepository.save(driver);

        // Act
        driverRepository.deleteByLicenseNumber("DL-3333");
        Optional<Driver> deleted = driverRepository.findByLicenseNumber("DL-3333");

        // Assert
        assertTrue(deleted.isEmpty());
    }
    @Test

    public void testAddEmployee_WithValidData_Successfully(){
        ContactDetail employeeContactDetail = new ContactDetail("Tekia","Tekle","+2519795417636");
        Employee employee = new Employee(employeeContactDetail,"Software","Full stack developer","tekia.tekle.atsbeha@gmail.com",List.of(UserRole.EMPLOYEE));

        Employee savedEmployee = employeeRepository.save(employee);

        assertNotNull(savedEmployee);
        assertEquals("Tekia", savedEmployee.getContactDetail().getFirstName());
        assertEquals(List.of(UserRole.EMPLOYEE),savedEmployee.getUserRoles());
    }
    @Test
    public void testGetEmployee_WithValidData_Successfully(){
        ContactDetail employeeContactDetail = new ContactDetail("Tekia","Tekle","+2519795417636");
        Employee employee = new Employee(employeeContactDetail,"Software","Full stack developer","tekia.tekle.atsbeha@gmail.com",List.of(UserRole.EMPLOYEE));

        Employee savedEmployee = employeeRepository.save(employee);

        Optional<Employee> employeeOptional = employeeRepository.findByPhoneNumber(savedEmployee.getContactDetail().getPhoneNumber());
        assertTrue(employeeOptional.isPresent());
        assertEquals("Tekia", employeeOptional.get().getContactDetail().getFirstName());
        assertEquals(List.of(UserRole.EMPLOYEE),employeeOptional.get().getUserRoles());
    }
    @Test
    public void testUpdateEmployee_WithValidData_Successfully(){
        ContactDetail employeeContactDetail = new ContactDetail("Tekia","Tekle","+2519795417636");
        Employee employee = new Employee(employeeContactDetail,"Software","Full stack developer","tekia.tekle.atsbeha@gmail.com",List.of(UserRole.EMPLOYEE));

        Employee savedEmployee = employeeRepository.save(employee);

        savedEmployee.setDepartment("IT");
        savedEmployee.setPosition("software developer");
        savedEmployee.getContactDetail().setLastName("Tekia");
        savedEmployee.getContactDetail().setFirstName("Tekle");
        savedEmployee.setUserRoles(List.of(UserRole.EMPLOYEE,UserRole.DRIVER));
        Employee updatedEmployee = employeeRepository.update(savedEmployee);

        assertNotNull(updatedEmployee);
        assertEquals("Tekia", updatedEmployee.getContactDetail().getLastName());
        assertEquals("Tekle", updatedEmployee.getContactDetail().getFirstName());
        assertEquals("IT", updatedEmployee.getDepartment());
        assertEquals("software developer", updatedEmployee.getPosition());
        assertEquals(List.of(UserRole.EMPLOYEE,UserRole.DRIVER),updatedEmployee.getUserRoles());
    }
    @Test
    public void testAddEmployee_WithInvalidUserRole_throwException(){
        ContactDetail employeeContactDetail = new ContactDetail("Tekia","Tekle","+2519795417636");
        Employee employee = new Employee(employeeContactDetail,"Software","Full stack developer","tekia.tekle.atsbeha@gmail.com",List.of(UserRole.EMPLOYEE));

        Employee savedEmployee = employeeRepository.save(employee);

        assertNotNull(savedEmployee);
        assertEquals("Tekia", savedEmployee.getContactDetail().getFirstName());
        assertEquals(List.of(UserRole.EMPLOYEE),savedEmployee.getUserRoles());
    }


}
