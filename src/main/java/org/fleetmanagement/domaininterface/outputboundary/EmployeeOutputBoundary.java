package org.fleetmanagement.domaininterface.outputboundary;

import org.fleetmanagement.domaininterface.outputds.EmployeeOutPutDS;

import java.util.List;

public interface EmployeeOutputBoundary {
    void displayEmployeeDetail(EmployeeOutPutDS employeeOutPutDS);
    void displayEmployeeDetails(List<EmployeeOutPutDS> employeeOutPutDSList);

}
