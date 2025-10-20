package org.fleetmanagement.domaininterface.inputboundary;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domaininterface.inputds.EmployeeInputDS;
import org.fleetmanagement.domaininterface.outputds.EmployeeOutPutDS;

import java.util.List;

public interface EmployeeInputBoundary {
    EmployeeOutPutDS addEmployee(EmployeeInputDS employeeInputDS);
    EmployeeOutPutDS updateEmployee(EmployeeInputDS employeeInputDS);
    void deleteEmployee(ContactDetail contactDetail);
    EmployeeOutPutDS getEmployeeByContactDetail(ContactDetail ContactDetail);
    List<EmployeeOutPutDS> getAllEmployees();
}
