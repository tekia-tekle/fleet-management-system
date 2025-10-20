package org.fleetmanagement.usecases;

import org.fleetmanagement.domain.model.Driver;
import org.fleetmanagement.domain.services.UserManagementServices;
import org.fleetmanagement.domaininterface.inputboundary.DriverInputBoundary;
import org.fleetmanagement.domaininterface.inputds.DriverInputDS;
import org.fleetmanagement.domaininterface.outputboundary.DriverOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.DriverOutPutDS;
import org.fleetmanagement.domaininterface.repository.DriverRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.fleetmanagement.domain.services.validationServices.*;

public class DriverUseCase implements DriverInputBoundary {

    private UserManagementServices userManagementServices;
    private DriverRepository driverRepository;
    private DriverOutputBoundary driverOutputBoundary;

    public DriverUseCase(UserManagementServices userManagementServices,
                         DriverRepository driverRepository,
                         DriverOutputBoundary driverOutputBoundary) {
        this.userManagementServices = userManagementServices;
        this.driverRepository = driverRepository;
        this.driverOutputBoundary = driverOutputBoundary;
    }

    @Override
    public DriverOutPutDS addDriver(DriverInputDS driverInputDS) {
        validateDriverInputDS(driverInputDS);

        Optional<Driver> foundDriver = driverRepository.findByLicenseNumber(driverInputDS.getLicenseNumber());
        if (foundDriver.isPresent()) {
            throw new IllegalArgumentException("Driver already exists");
        }

        Driver driver = userManagementServices.createDriver(driverInputDS.getContactDetail(), driverInputDS.getLicenseNumber());
        Driver savedDriver = driverRepository.save(driver);

        DriverOutPutDS output = toOutputDS(savedDriver);
        driverOutputBoundary.displayDriver(output);
        return output;
    }

    @Override
    public DriverOutPutDS updateDriver(DriverInputDS driverInputDS) {
        validateDriverInputDS(driverInputDS);

        Driver existingDriver = driverRepository.findByLicenseNumber(driverInputDS.getLicenseNumber())
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));
        userManagementServices.getDriverMap().put(existingDriver.getLicenseNumber(), existingDriver);
        Driver foundDriver = userManagementServices.getDriverMap().get(driverInputDS.getLicenseNumber());
        Driver updatedDriver = userManagementServices.updateDriver(foundDriver.getLicenseNumber(), driverInputDS.getContactDetail().getFirstName(),
                driverInputDS.getContactDetail().getLastName(), driverInputDS.getContactDetail().getPhoneNumber(), driverInputDS.getLicenseNumber());
        Driver savedDriver = driverRepository.update(updatedDriver);

        DriverOutPutDS output = toOutputDS(savedDriver);
        driverOutputBoundary.displayDriver(output);
        return output;
    }

    @Override
    public DriverOutPutDS deactivateDriver(String licenseNumber) {
        validateString(licenseNumber, "License number");

        Driver driver = driverRepository.findByLicenseNumber(licenseNumber)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));
        userManagementServices.getDriverMap().put(driver.getLicenseNumber(), driver);
        Driver foundDriver = userManagementServices.getDriverMap().get(licenseNumber);
        userManagementServices.deactivateDriver(foundDriver.getLicenseNumber());
        Driver deactivatedDriver = driverRepository.update(driver); // persist change
        DriverOutPutDS output = toOutputDS(deactivatedDriver);
        driverOutputBoundary.displayDriver(output);
        return output;
    }

    @Override
    public DriverOutPutDS activateDriver(String licenseNumber) {
        validateString(licenseNumber, "License number");

        Driver driver = driverRepository.findByLicenseNumber(licenseNumber)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));
        userManagementServices.getDriverMap().put(driver.getLicenseNumber(), driver);
        Driver foundDriver = userManagementServices.getDriverMap().get(licenseNumber);
        userManagementServices.activateDriver(foundDriver.getLicenseNumber());
        Driver activatedDriver = driverRepository.update(foundDriver); // persist change

        DriverOutPutDS output = toOutputDS(activatedDriver);
        driverOutputBoundary.displayDriver(output);
        return output;
    }

    @Override
    public void deleteDriver(String licenseNumber) {
        validateString(licenseNumber, "License number");

        Driver driver = driverRepository.findByLicenseNumber(licenseNumber)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));
        userManagementServices.getDriverMap().put(driver.getLicenseNumber(), driver);
        Driver foundDriver = userManagementServices.getDriverMap().get(licenseNumber);
        userManagementServices.removeDriver(foundDriver.getLicenseNumber());
        driverRepository.deleteByLicenseNumber(foundDriver.getLicenseNumber());
    }

    @Override
    public DriverOutPutDS getDriverByLicenseNumber(String licenseNumber) {
        validateString(licenseNumber, "License number");

        Driver driver = driverRepository.findByLicenseNumber(licenseNumber)
                .orElseThrow(() -> new IllegalArgumentException("Driver not found"));
        userManagementServices.getDriverMap().put(driver.getLicenseNumber(), driver);
        Driver foundDriver = userManagementServices.getDriverMap().get(licenseNumber);
        DriverOutPutDS output = toOutputDS(foundDriver);
        driverOutputBoundary.displayDriver(output);
        return output;
    }

    @Override
    public List<DriverOutPutDS> getAllDrivers() {
        List<Driver> drivers = driverRepository.findAll();
        if (drivers.isEmpty() || drivers == null) {
            throw new IllegalArgumentException("No drivers found");
        }
        userManagementServices.getDriverMap().forEach((license, driver) -> {
            if (!drivers.contains(driver)) {
                drivers.add(driver);
            }
        });

        Map<String, Driver> driverMap = userManagementServices.getDriverMap();
        for (Driver driver : drivers) {
            if (!driverMap.containsKey(driver.getLicenseNumber())) {
                driverMap.put(driver.getLicenseNumber(), driver);
            }
        }
        List<DriverOutPutDS> driverOutPutDS = new ArrayList<>();
        for (Driver driver : driverMap.values()) {
            DriverOutPutDS newDriverOutputDs = toOutputDS(driver);
            driverOutPutDS.add(newDriverOutputDs);
        }

        driverOutputBoundary.displayDriverList(driverOutPutDS);
        return driverOutPutDS;
    }

    // Helper to convert Driver entity to OutputDS
    private DriverOutPutDS toOutputDS(Driver driver) {
        return new DriverOutPutDS(
                driver.getContactDetail(),
                driver.getLicenseNumber(),
                driver.getStatus(),
                driver.isAvailable(),
                driver.getUserRole()
        );
    }

    // Validation helper
    private void validateDriverInputDS(DriverInputDS driverInputDS) {
        validateNotNull(driverInputDS, "Driver input data");
        validateString(driverInputDS.getLicenseNumber(), "License number");
        validateNotNull(driverInputDS.getContactDetail(), "Contact detail");
    }
}
