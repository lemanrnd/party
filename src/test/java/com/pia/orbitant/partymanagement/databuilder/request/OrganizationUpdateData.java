package com.pia.orbitant.partymanagement.databuilder.request;

import com.pia.orbitant.partymanagement.api.request.OrganizationUpdate;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.entity.common.*;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationChildRelationship;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationIdentification;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationOtherName;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationParentRelationship;
import lombok.Builder;

import java.util.List;

public class OrganizationUpdateData {

    private OrganizationUpdateData() {
    }

    @Builder
    public static OrganizationUpdate buildValid(
            Boolean isHeadOffice,
            Boolean isLegalEntity,
            String name,
            String nameType,
            String organizationUpdateType,
            String tradingName,
            String industry,
            List<AttachmentRefOrValue> attachment,
            List<ContactMedium> contactMedium,
            List<PartyCreditProfile> creditRating,
            TimePeriod existsDuring,
            List<ExternalReference> externalReference,
            List<OrganizationChildRelationship> organizationUpdateChildRelationship,
            List<OrganizationIdentification> organizationUpdateIdentification,
            OrganizationParentRelationship organizationUpdateParentRelationship,
            List<OrganizationOtherName> otherName,
            List<Characteristic> partyCharacteristic,
            List<RelatedParty> relatedParty,
            String status,
            List<TaxExemptionCertificate> taxExemptionCertificate,
            List<MarketSegmentRef> marketSegment) {

        OrganizationUpdate organizationUpdate = new OrganizationUpdate();
        organizationUpdate.setIsHeadOffice(isHeadOffice);
        organizationUpdate.setIsLegalEntity(isLegalEntity);
        organizationUpdate.setName(name);
        organizationUpdate.setNameType(nameType);
        organizationUpdate.setOrganizationType(organizationUpdateType);
        organizationUpdate.setTradingName(tradingName);
        organizationUpdate.setIndustry(industry);
        organizationUpdate.setAttachment(attachment);
        organizationUpdate.setContactMedium(contactMedium);
        organizationUpdate.setCreditRating(creditRating);
        organizationUpdate.setExistsDuring(existsDuring);
        organizationUpdate.setExternalReference(externalReference);
        organizationUpdate.setOrganizationChildRelationship(organizationUpdateChildRelationship);
        organizationUpdate.setOrganizationIdentification(organizationUpdateIdentification);
        organizationUpdate.setOrganizationParentRelationship(organizationUpdateParentRelationship);
        organizationUpdate.setOtherName(otherName);
        organizationUpdate.setPartyCharacteristic(partyCharacteristic);
        organizationUpdate.setRelatedParty(relatedParty);
        organizationUpdate.setStatus(status);
        organizationUpdate.setTaxExemptionCertificate(taxExemptionCertificate);
        organizationUpdate.setMarketSegment(marketSegment);
        return organizationUpdate;
    }
}
