package com.pia.orbitant.partymanagement.databuilder.request;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.api.request.OrganizationCreate;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.*;
import com.pia.orbitant.partymanagement.entity.organization.*;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

public class OrganizationCreateData {

    public static final String DEFAULT_TRADING_NAME = "Toy";

    public static final String BASE_TYPE = "Organization";
    public static final String TYPE = "Organization";

    public static final String SCHEMA_LOCATION = "https://host:port" + HrefUtil.getSchemaLocation(Organization.class);

    private OrganizationCreateData() {
    }

    @Builder(builderMethodName = "validBuilder")
    public static OrganizationCreate buildValid(
            String id,
            Boolean isHeadOffice,
            Boolean isLegalEntity,
            String name,
            String nameType,
            String organizationCreateType,
            String tradingName,
            String industry,
            List<AttachmentRefOrValue> attachment,
            List<ContactMedium> contactMedium,
            List<PartyCreditProfile> creditRating,
            TimePeriod existsDuring,
            List<ExternalReference> externalReference,
            List<OrganizationChildRelationship> organizationCreateChildRelationship,
            List<OrganizationIdentification> organizationCreateIdentification,
            OrganizationParentRelationship organizationCreateParentRelationship,
            List<OrganizationOtherName> otherName,
            List<Characteristic> partyCharacteristic,
            List<RelatedParty> relatedParty,
            String status,
            List<TaxExemptionCertificate> taxExemptionCertificate,
            List<MarketSegmentRef> marketSegment,
            String baseType,
            String schemaLocation,
            String type) {

        OrganizationCreate organizationCreate = new OrganizationCreate();
        organizationCreate.setId(id);
        organizationCreate.setIsHeadOffice(isHeadOffice);
        organizationCreate.setIsLegalEntity(isLegalEntity);
        organizationCreate.setName(name);
        organizationCreate.setNameType(nameType);
        organizationCreate.setOrganizationType(organizationCreateType);
        organizationCreate.setTradingName(StringUtils.isEmpty(tradingName) ? DEFAULT_TRADING_NAME : tradingName);
        organizationCreate.setIndustry(industry);
        organizationCreate.setAttachment(attachment);
        organizationCreate.setContactMedium(contactMedium);
        organizationCreate.setCreditRating(creditRating);
        organizationCreate.setExistsDuring(existsDuring);
        organizationCreate.setExternalReference(externalReference);
        organizationCreate.setOrganizationChildRelationship(organizationCreateChildRelationship);
        organizationCreate.setOrganizationIdentification(organizationCreateIdentification);
        organizationCreate.setOrganizationParentRelationship(organizationCreateParentRelationship);
        organizationCreate.setOtherName(otherName);
        organizationCreate.setPartyCharacteristic(partyCharacteristic);
        organizationCreate.setRelatedParty(relatedParty);
        organizationCreate.setStatus(status);
        organizationCreate.setTaxExemptionCertificate(taxExemptionCertificate);
        organizationCreate.setMarketSegment(marketSegment);
        organizationCreate.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationCreate.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationCreate.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return organizationCreate;
    }

    @Builder(builderMethodName = "invalidBuilder")
    public static OrganizationCreate buildInvalid(
            String id,
            Boolean isHeadOffice,
            Boolean isLegalEntity,
            String name,
            String nameType,
            String organizationCreateType,
            String industry,
            List<AttachmentRefOrValue> attachment,
            List<ContactMedium> contactMedium,
            List<PartyCreditProfile> creditRating,
            TimePeriod existsDuring,
            List<ExternalReference> externalReference,
            List<OrganizationChildRelationship> organizationCreateChildRelationship,
            List<OrganizationIdentification> organizationCreateIdentification,
            OrganizationParentRelationship organizationCreateParentRelationship,
            List<OrganizationOtherName> otherName,
            List<Characteristic> partyCharacteristic,
            List<RelatedParty> relatedParty,
            String status,
            List<TaxExemptionCertificate> taxExemptionCertificate,
            List<MarketSegmentRef> marketSegment,
            String baseType,
            String type) {

        OrganizationCreate organizationCreate = new OrganizationCreate();
        organizationCreate.setId(id);
        organizationCreate.setIsHeadOffice(isHeadOffice);
        organizationCreate.setIsLegalEntity(isLegalEntity);
        organizationCreate.setName(name);
        organizationCreate.setNameType(nameType);
        organizationCreate.setOrganizationType(organizationCreateType);
        organizationCreate.setTradingName(null);
        organizationCreate.setIndustry(industry);
        organizationCreate.setAttachment(attachment);
        organizationCreate.setContactMedium(contactMedium);
        organizationCreate.setCreditRating(creditRating);
        organizationCreate.setExistsDuring(existsDuring);
        organizationCreate.setExternalReference(externalReference);
        organizationCreate.setOrganizationChildRelationship(organizationCreateChildRelationship);
        organizationCreate.setOrganizationIdentification(organizationCreateIdentification);
        organizationCreate.setOrganizationParentRelationship(organizationCreateParentRelationship);
        organizationCreate.setOtherName(otherName);
        organizationCreate.setPartyCharacteristic(partyCharacteristic);
        organizationCreate.setRelatedParty(relatedParty);
        organizationCreate.setStatus(status);
        organizationCreate.setTaxExemptionCertificate(taxExemptionCertificate);
        organizationCreate.setMarketSegment(marketSegment);
        organizationCreate.setBaseType(baseType);
        organizationCreate.setType(type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationCreate, organizationCreate.getClass());

        return organizationCreate;
    }
}
