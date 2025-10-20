package org.fleetmanagement.webapi.presenter;

import org.fleetmanagement.domaininterface.outputboundary.DriverOutputBoundary;
import org.fleetmanagement.domaininterface.outputds.DriverOutPutDS;
import org.fleetmanagement.webapi.viewmodel.DriverViewModel;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DriverPresenter implements DriverOutputBoundary {
    private DriverViewModel driverViewModel;
    private List<DriverViewModel> driverViewModelList;
    @Override
    public void displayDriver(DriverOutPutDS driverOutPutDS) {
        this.driverViewModel = new DriverViewModel();
        driverViewModel.setFirstName(driverOutPutDS.getContactDetail().getFirstName());
        driverViewModel.setLastName(driverOutPutDS.getContactDetail().getLastName());
        driverViewModel.setPhoneNumber(driverOutPutDS.getContactDetail().getPhoneNumber());
        driverViewModel.setLicenseNumber(driverOutPutDS.getLicenseNumber());
        driverViewModel.setStatus(driverOutPutDS.getStatus().name());
        driverViewModel.setAvailable(driverOutPutDS.isAvailable());
        driverViewModel.setUserRole(driverOutPutDS.getUserRole().name());
    }

    @Override
    public void displayDriverList(List<DriverOutPutDS> driverOutPutDSList) {
        this.driverViewModelList = new ArrayList<>();
        for (DriverOutPutDS driverOutPutDS : driverOutPutDSList) {
            DriverViewModel driverViewModel = new DriverViewModel();
            driverViewModel.setFirstName(driverOutPutDS.getContactDetail().getFirstName());
            driverViewModel.setLastName(driverOutPutDS.getContactDetail().getLastName());
            driverViewModel.setPhoneNumber(driverOutPutDS.getContactDetail().getPhoneNumber());
            driverViewModel.setLicenseNumber(driverOutPutDS.getLicenseNumber());
            driverViewModel.setStatus(driverOutPutDS.getStatus().name());
            driverViewModel.setAvailable(driverOutPutDS.isAvailable());
            driverViewModel.setUserRole(driverOutPutDS.getUserRole().name());
            this.driverViewModelList.add(driverViewModel);
        }
    }
    public DriverViewModel getDriverViewModel() {
        return driverViewModel;
    }
    public List<DriverViewModel> getDriverViewModelList() {
        return driverViewModelList;
    }

}
