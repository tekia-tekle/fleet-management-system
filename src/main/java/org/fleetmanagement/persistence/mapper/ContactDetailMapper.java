package org.fleetmanagement.persistence.mapper;

import org.fleetmanagement.domain.model.ContactDetail;
import org.fleetmanagement.persistence.entity.EmbeddableContactDetail;

public class ContactDetailMapper {
    public static EmbeddableContactDetail toEmbeddable(ContactDetail contactDetail) {
        if (contactDetail == null) {
            return null;
        }
        return new EmbeddableContactDetail(contactDetail.getFirstName(), contactDetail.getLastName(), contactDetail.getPhoneNumber());
    }
    public static ContactDetail toDomainContactDetail(EmbeddableContactDetail embeddable) {
        if (embeddable == null) {
            return null;
        }

        return new ContactDetail(embeddable.getFirstName(), embeddable.getLastName(), embeddable.getPhoneNumber());
    }
}
