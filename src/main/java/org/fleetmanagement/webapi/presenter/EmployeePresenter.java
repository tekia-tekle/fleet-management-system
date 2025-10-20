package org.fleetmanagement.webapi.presenter;

import org.fleetmanagement.domaininterface.outputboundary.EmployeeOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.EmployeeOutPutDS;
import org.fleetmanagement.webapi.viewmodel.EmployeeViewModel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmployeePresenter implements EmployeeOutputBoundary {
    private EmployeeViewModel employeeViewModel; // for single employee
    private List<EmployeeViewModel> employeeViewModelList; // for multiple employees

    @Override
    public void displayEmployeeDetail(EmployeeOutPutDS employeeOutPutDS) {
        // Implementation to convert EmployeeOutPutDS to EmployeeViewModel
        this.employeeViewModel = new EmployeeViewModel();
        employeeViewModel.setFirstName(employeeOutPutDS.getContactDetail().getFirstName());
        employeeViewModel.setLastName(employeeOutPutDS.getContactDetail().getLastName());
        employeeViewModel.setPhoneNumber(employeeOutPutDS.getContactDetail().getPhoneNumber());
        employeeViewModel.setEmail(employeeOutPutDS.getEmail());
        employeeViewModel.setDepartment(employeeOutPutDS.getDepartment());
        employeeViewModel.setPosition(employeeOutPutDS.getPosition());
        List<String> userRoles = new ArrayList<>();
        for (var userRole : employeeOutPutDS.getUserRoles()) {
            userRoles.add(userRole.name());
        }
        employeeViewModel.setLicenseNumber(employeeOutPutDS.getLicenseNumber());
        employeeViewModel.setUserRoles(userRoles);
    }
    @Override
    public void displayEmployeeDetails(List<EmployeeOutPutDS> employeeOutPutDSList) {
        // Implementation to convert EmployeeOutPutDS list to EmployeeViewModel list
        this.employeeViewModelList = new ArrayList<>();
        for (EmployeeOutPutDS employeeOutPutDS : employeeOutPutDSList) {
            EmployeeViewModel employeeViewModel = new EmployeeViewModel();
            employeeViewModel.setFirstName(employeeOutPutDS.getContactDetail().getFirstName());
            employeeViewModel.setLastName(employeeOutPutDS.getContactDetail().getLastName());
            employeeViewModel.setPhoneNumber(employeeOutPutDS.getContactDetail().getPhoneNumber());
            employeeViewModel.setEmail(employeeOutPutDS.getEmail());
            employeeViewModel.setDepartment(employeeOutPutDS.getDepartment());
            employeeViewModel.setPosition(employeeOutPutDS.getPosition());
            List<String> userRoles = new ArrayList<>();
            for (var userRole : employeeOutPutDS.getUserRoles()) {
                userRoles.add(userRole.name());
            }
            employeeViewModel.setUserRoles(userRoles);
            employeeViewModel.setLicenseNumber(employeeOutPutDS.getLicenseNumber());
            this.employeeViewModelList.add(employeeViewModel);
        }
    }



    public EmployeeViewModel getEmployeeViewModel() {
        return employeeViewModel;
    }
    public List<EmployeeViewModel> getEmployeeViewModelList() {
        return employeeViewModelList;
    }
}
