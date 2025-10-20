package org.fleetmanagement.domaininterface.inputboundary;

import org.fleetmanagement.domain.model.Driver;
import org.fleetmanagement.domaininterface.inputds.DriverInputDS;
import org.fleetmanagement.domaininterface.outputds.DriverOutPutDS;

import java.util.List;

public interface DriverInputBoundary {
    DriverOutPutDS addDriver(DriverInputDS driverInputDS);
    DriverOutPutDS updateDriver(DriverInputDS driverInputDS);
    DriverOutPutDS deactivateDriver(String licenseNumber);
    DriverOutPutDS activateDriver(String licenseNumber);
    void deleteDriver(String licenseNumber);
    DriverOutPutDS getDriverByLicenseNumber(String licenseNumber);
    List<DriverOutPutDS> getAllDrivers();
}
