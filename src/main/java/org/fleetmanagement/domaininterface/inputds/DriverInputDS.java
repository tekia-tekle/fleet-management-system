package org.fleetmanagement.domaininterface.inputds;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.domain.model.DriverStatus;
import org.fleetmanagement.domain.model.UserRole;

public class DriverInputDS {
    private ContactDetail contactDetail;
    private String licenseNumber;

    public DriverInputDS(ContactDetail contactDetail,
                         String licenseNumber){
        this.contactDetail = contactDetail;
        this.licenseNumber = licenseNumber;
    }

    //getters and setters

    public ContactDetail getContactDetail() {
        return contactDetail;
    }
    public void setContactDetail(ContactDetail contactDetail) {
        this.contactDetail = contactDetail;
    }
    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    // to String method
    @Override
    public String toString() {
        return "DriverInputDS{" +
                "contactDetail=" + contactDetail +
                ", licenseNumber='" + licenseNumber + '\'' +
                '}';
    }
}
