package org.fleetmanagement.webapi.controller;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domaininterface.inputboundary.EmployeeInputBoundary;
import org.fleetmanagement.domaininterface.inputds.EmployeeInputDS;
import org.fleetmanagement.domaininterface.outputds.EmployeeOutPutDS;
import org.fleetmanagement.webapi.presenter.EmployeePresenter;
import org.fleetmanagement.webapi.viewmodel.EmployeeViewModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Employee")
public class EmployeeController {
    private EmployeeInputBoundary employeeInputBoundary;
    private EmployeePresenter employeePresenter;
    public EmployeeController(
            EmployeeInputBoundary employeeInputBoundary,
            EmployeePresenter employeePresenter) {
        this.employeeInputBoundary = employeeInputBoundary;
        this.employeePresenter = employeePresenter;
    }
    @PostMapping("/create")
    public ResponseEntity<?> createEmployee(@RequestBody EmployeeInputDS employeeInputDS) {
        EmployeeOutPutDS createdEmployeeOutPutDs = employeeInputBoundary.addEmployee(employeeInputDS);
        employeePresenter.displayEmployeeDetail(createdEmployeeOutPutDs);
        EmployeeViewModel employeeViewModel = employeePresenter.getEmployeeViewModel();
        return ResponseEntity.ok(employeeViewModel);
    }
    @PostMapping("/update")
    public ResponseEntity<?> updateEmployee(@RequestBody EmployeeInputDS employeeInputDS) {
        EmployeeOutPutDS updatedEmployeeOutPutDS = employeeInputBoundary.updateEmployee(employeeInputDS);
        employeePresenter.displayEmployeeDetail(updatedEmployeeOutPutDS);
        EmployeeViewModel employeeViewModel = employeePresenter.getEmployeeViewModel();
        return ResponseEntity.ok(employeeViewModel);
    }
    @GetMapping("/viewAll")
    public ResponseEntity<?> getAllEmployees() {
        List<EmployeeOutPutDS> employeeOutPutDSList = employeeInputBoundary.getAllEmployees();
        employeePresenter.displayEmployeeDetails(employeeOutPutDSList);
        List<EmployeeViewModel> employeeViewModelList = employeePresenter.getEmployeeViewModelList();
        return ResponseEntity.ok(employeeViewModelList);
    }
    @GetMapping("/viewByContactDetail")
    public ResponseEntity<?> getEmployeeByContactDetail(@RequestBody ContactDetail employeeContactDetail) {
        EmployeeOutPutDS employeeOutPutDS = employeeInputBoundary.getEmployeeByContactDetail(employeeContactDetail);
        employeePresenter.displayEmployeeDetail(employeeOutPutDS);
        EmployeeViewModel employeeViewModel = employeePresenter.getEmployeeViewModel();
        return ResponseEntity.ok(employeeViewModel);

    }
    @PostMapping("/delete")
    public ResponseEntity<?> deleteEmployee(@RequestBody ContactDetail employeeContactDetail) {
        employeeInputBoundary.deleteEmployee(employeeContactDetail);
        return ResponseEntity.ok("Employee deleted successfully");
    }

}
