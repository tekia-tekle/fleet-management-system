package org.fleetmanagement.domaininterface.outputboundary;

import org.fleetmanagement.domaininterface.outputds.DriverOutPutDS;

import java.util.List;

public interface DriverOutputBoundary {
    void displayDriver(DriverOutPutDS driverOutPutDS);
    void displayDriverList(List<DriverOutPutDS> driverOutPutDSList);
}
