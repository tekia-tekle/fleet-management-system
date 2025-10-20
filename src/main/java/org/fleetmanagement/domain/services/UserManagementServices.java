package org.fleetmanagement.domain.services;

import org.fleetmanagement.domain.model.*;
import org.fleetmanagement.domain.model.ContactDetail;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.fleetmanagement.domain.services.validationServices.*;

public class UserManagementServices {
    private Map<String, Driver> driverMap; // Assuming drivers are stored in a map with their LicenseNumber as the key
    private Map<String, Employee> employeeMap; // Assuming employees are stored in a map with their PhoneNumber as the key
    public UserManagementServices() {
        driverMap = new HashMap<>();
        employeeMap = new HashMap<>();
    }

    public Driver createDriver(ContactDetail contactDetail, String licenseNumber) {
        validateContactDetail(contactDetail);
        validateString(licenseNumber, "License Number");
        if (driverMap.containsKey(licenseNumber)) {
            throw new IllegalArgumentException("Driver with this license number already exists.");
        }
        Driver newDriver = new Driver(contactDetail, licenseNumber);
        driverMap.put(licenseNumber, newDriver);
        return newDriver;
    }
    public Driver updateDriver(String licenseNumber, String firstName, String lastName,String phoneNumber, String newLicenseNumber) {
        validateString(licenseNumber, "License Number");
        validateString(firstName, "First Name");
        validateString(lastName, "Last Name");
        validateString(phoneNumber, "Phone Number");
        Driver existingDriver = driverMap.get(licenseNumber);
        if (existingDriver == null) {
            throw new IllegalArgumentException("Driver with this license number does not exist.");
        }
        validateString(newLicenseNumber, "New License Number");
        if (!licenseNumber.equals(newLicenseNumber) && driverMap.containsKey(newLicenseNumber)) {
            throw new IllegalArgumentException("Another driver with the new license number already exists.");
        }
        ContactDetail updatedContactDetail = existingDriver.getContactDetail();
        updatedContactDetail.setFirstName(firstName);
        updatedContactDetail.setLastName(lastName);
        updatedContactDetail.setPhoneNumber(phoneNumber);
        existingDriver.setContactDetail(updatedContactDetail);
        existingDriver.setLicenseNumber(newLicenseNumber);
        if (!licenseNumber.equals(newLicenseNumber)) {
            driverMap.remove(licenseNumber);
            driverMap.put(newLicenseNumber, existingDriver);
        }
        return existingDriver;
    }
    public void deactivateDriver(String licenseNumber) {
        validateString(licenseNumber, "License Number");
        Driver existingDriver = driverMap.get(licenseNumber);
        if (existingDriver == null) {
            throw new IllegalArgumentException("Driver with this license number does not exist.");
        }
        existingDriver.setStatus(DriverStatus.NOT_AVAILABLE);
        existingDriver.setAvailable(false);
    }
    public void activateDriver(String licenseNumber) {
        validateString(licenseNumber, "License Number");
        Driver existingDriver = driverMap.get(licenseNumber);
        if (existingDriver == null) {
            throw new IllegalArgumentException("Driver with this license number does not exist.");
        }
        existingDriver.setStatus(DriverStatus.AVAILABLE);
        existingDriver.setAvailable(true);
    }
    public void removeDriver(String licenseNumber) {
        validateString(licenseNumber, "License Number");
        Driver existingDriver = driverMap.get(licenseNumber);
        if (existingDriver == null) {
            throw new IllegalArgumentException("Driver with this license number does not exist.");
        }
        driverMap.remove(licenseNumber);
    }
    public Employee createEmployee(ContactDetail contactDetail, String department, String position, String email, List<String> userRoles, String licenseNumber) {
        validateContactDetail(contactDetail);
        if (employeeMap.containsKey(contactDetail.getPhoneNumber())) {
            throw new IllegalArgumentException("Employee with this phone number already exists.");
        }
        validateString(department, "Department");
        validateString(position, "Position");
        validateEmail(email);
        validateNotEmpty(userRoles, "User Roles");
        List<UserRole> roles = new ArrayList<>();
        for (String roleStr : userRoles) {
            try {
                UserRole role = UserRole.valueOf(roleStr.toUpperCase());
                roles.add(role);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid role: " + roleStr);
            }
        }
        Employee newEmployee = new Employee(contactDetail, department, position, email, roles);
        if (newEmployee.getUserRoles().contains(UserRole.DRIVER)) {
            validateString(licenseNumber, "License Number");
            newEmployee.setLicenseNumber(licenseNumber);
        }
        employeeMap.put(contactDetail.getPhoneNumber(), newEmployee);
        return newEmployee;
    }
    public Employee updateEmployee(ContactDetail contactDetail, String department, String position, String email, List<String> userRoles, String licenseNumber) {
        validateContactDetail(contactDetail);
        Employee existingEmployee = employeeMap.get(contactDetail.getPhoneNumber());
        if (existingEmployee == null) {
            throw new IllegalArgumentException("Employee with this phone number does not exist.");
        }
        validateString(department, "Department");
        validateString(position, "Position");
        validateEmail(email);
        validateNotEmpty(userRoles, "User Roles");
        List<UserRole> roles = new ArrayList<>();
        for (String roleStr : userRoles) {
            try {
                UserRole role = UserRole.valueOf(roleStr.toUpperCase());
                roles.add(role);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid role: " + roleStr);
            }
        }

        existingEmployee.setContactDetail(contactDetail);
        existingEmployee.setDepartment(department);
        existingEmployee.setPosition(position);
        existingEmployee.setEmail(email);
        existingEmployee.validateRoles(roles);
        existingEmployee.setUserRoles(roles);
        if (existingEmployee.getUserRoles().contains(UserRole.DRIVER)) {
            validateString(licenseNumber, "License Number");
            existingEmployee.setLicenseNumber(licenseNumber);
        }
        return existingEmployee;
    }
    public void removeEmployee(ContactDetail contactDetail) {
        validateContactDetail(contactDetail);
        Employee existingEmployee = employeeMap.get(contactDetail.getPhoneNumber());
        if (existingEmployee == null) {
            throw new IllegalArgumentException("Employee with this phone number does not exist.");
        }
        employeeMap.remove(contactDetail.getPhoneNumber());
    }

    public Employee getEmployeeByContactDetail(ContactDetail contactDetail) {
        validateContactDetail(contactDetail);
        Employee existingEmployee = employeeMap.get(contactDetail.getPhoneNumber());
        if (existingEmployee == null) {
            throw new IllegalArgumentException("Employee with this phone number does not exist.");
        }
        return existingEmployee;
    }

    public Map<String, Driver> getDriverMap() {
        return driverMap;
    }

    public Map<String, Employee> getEmployeeMap() {
        return employeeMap;
    }

}
