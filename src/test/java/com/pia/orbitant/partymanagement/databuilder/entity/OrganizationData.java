package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.*;
import com.pia.orbitant.partymanagement.entity.organization.*;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class OrganizationData {

    public static final String DEFAULT_ID = "1005";
    public static final String DEFAULT_HREF = "https://host:port/api/partyManagement/v4/organization/1005";
    public static final String DEFAULT_TRADING_NAME = "Toy";

    public static final String BASE_TYPE = "Organization";
    public static final String SCHEMA_LOCATION = "https://host:port" + HrefUtil.getSchemaLocation(Organization.class);
    public static final String TYPE = "Organization";

    private OrganizationData() {
    }

    @Builder(builderMethodName = "builder")
    public static Organization build(
            String id,
            String href,
            String tenantId,
            Boolean isHeadOffice,
            Boolean isLegalEntity,
            String name,
            String nameType,
            String organizationType,
            String tradingName,
            String industry,
            List<AttachmentRefOrValue> attachment,
            List<ContactMedium> contactMedium,
            List<PartyCreditProfile> creditRating,
            TimePeriod existsDuring,
            List<ExternalReference> externalReference,
            List<OrganizationChildRelationship> organizationChildRelationship,
            List<OrganizationIdentification> organizationIdentification,
            OrganizationParentRelationship organizationParentRelationship,
            List<OrganizationOtherName> otherName,
            List<Characteristic> partyCharacteristic,
            List<RelatedParty> relatedParty,
            String status,
            List<TaxExemptionCertificate> taxExemptionCertificate,
            List<MarketSegmentRef> marketSegment,
            String baseType,
            String schemaLocation,
            String type) {

        Organization organization = new Organization();
        organization.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        organization.setHref(StringUtils.isEmpty(href) ? DEFAULT_HREF : href);
        organization.setTenantId(tenantId);
        organization.setIsHeadOffice(isHeadOffice);
        organization.setIsLegalEntity(isLegalEntity);
        organization.setName(name);
        organization.setNameType(nameType);
        organization.setOrganizationType(organizationType);
        organization.setTradingName(StringUtils.isEmpty(tradingName) ? DEFAULT_TRADING_NAME : tradingName);
        organization.setIndustry(industry);
        organization.setAttachment(attachment);
        organization.setContactMedium(contactMedium);
        organization.setCreditRating(creditRating);
        organization.setExistsDuring(existsDuring);
        organization.setExternalReference(externalReference);
        organization.setOrganizationChildRelationship(organizationChildRelationship);
        organization.setOrganizationIdentification(organizationIdentification);
        organization.setOrganizationParentRelationship(organizationParentRelationship);
        organization.setOtherName(otherName);
        organization.setPartyCharacteristic(partyCharacteristic);
        organization.setRelatedParty(relatedParty);
        organization.setStatus(status);
        organization.setTaxExemptionCertificate(taxExemptionCertificate);
        organization.setMarketSegment(marketSegment);
        organization.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organization.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organization.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return organization;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<Organization> buildAsListFilledWithRandomData(
            String id,
            String href,
            Boolean isHeadOffice,
            Boolean isLegalEntity,
            String name,
            String nameType,
            String organizationType,
            String tradingName,
            String industry,
            List<AttachmentRefOrValue> attachment,
            List<ContactMedium> contactMedium,
            List<PartyCreditProfile> creditRating,
            TimePeriod existsDuring,
            List<ExternalReference> externalReference,
            List<OrganizationChildRelationship> organizationChildRelationship,
            List<OrganizationIdentification> organizationIdentification,
            OrganizationParentRelationship organizationParentRelationship,
            List<OrganizationOtherName> otherName,
            List<Characteristic> partyCharacteristic,
            List<RelatedParty> relatedParty,
            String status,
            List<TaxExemptionCertificate> taxExemptionCertificate,
            List<MarketSegmentRef> marketSegment,
            String baseType,
            String schemaLocation,
            String type) {

        Organization organization = new Organization();
        organization.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        organization.setHref(StringUtils.isEmpty(href) ? DEFAULT_HREF : href);
        organization.setIsHeadOffice(isHeadOffice);
        organization.setIsLegalEntity(isLegalEntity);
        organization.setName(name);
        organization.setNameType(nameType);
        organization.setOrganizationType(organizationType);
        organization.setTradingName(StringUtils.isEmpty(tradingName) ? DEFAULT_TRADING_NAME : tradingName);
        organization.setIndustry(industry);
        organization.setAttachment(attachment);
        organization.setContactMedium(contactMedium);
        organization.setCreditRating(creditRating);
        organization.setExistsDuring(existsDuring);
        organization.setExternalReference(externalReference);
        organization.setOrganizationChildRelationship(organizationChildRelationship);
        organization.setOrganizationIdentification(organizationIdentification);
        organization.setOrganizationParentRelationship(organizationParentRelationship);
        organization.setOtherName(otherName);
        organization.setPartyCharacteristic(partyCharacteristic);
        organization.setRelatedParty(relatedParty);
        organization.setStatus(status);
        organization.setTaxExemptionCertificate(taxExemptionCertificate);
        organization.setMarketSegment(marketSegment);
        organization.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organization.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organization.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(organization, organization.getClass());

        return Arrays.asList(organization);
    }

}
