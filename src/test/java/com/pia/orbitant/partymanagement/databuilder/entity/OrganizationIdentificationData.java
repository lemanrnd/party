package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.AttachmentRefOrValue;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationIdentification;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.List;

public class OrganizationIdentificationData {

    public static final String DEFAULT_IDENTIFICATION_ID = "101";
    public static final String DEFAULT_IDENTIFICATION_TYPE = "type";

    public static final String BASE_TYPE = "OrganizationIdentification";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(OrganizationIdentification.class);
    public static final String TYPE = "OrganizationIdentification";

    private OrganizationIdentificationData() {
    }

    @Builder(builderMethodName = "builder")
    public static OrganizationIdentification build(
            String identificationId,
            String identificationType,
            String issuingAuthority,
            OffsetDateTime issuingDate,
            String documentNumber,
            AttachmentRefOrValue attachment,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        OrganizationIdentification organizationIdentification = new OrganizationIdentification();
        organizationIdentification.setIdentificationId(StringUtils.isEmpty(identificationId) ? DEFAULT_IDENTIFICATION_ID
                : identificationId);
        organizationIdentification.setIdentificationType(StringUtils.isEmpty(identificationType) ?
                DEFAULT_IDENTIFICATION_TYPE : identificationType);
        organizationIdentification.setIssuingAuthority(issuingAuthority);
        organizationIdentification.setIssuingDate(issuingDate);
        organizationIdentification.setDocumentNumber(documentNumber);
        organizationIdentification.setAttachment(attachment);
        organizationIdentification.setValidFor(validFor);
        organizationIdentification.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationIdentification.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationIdentification.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return organizationIdentification;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<OrganizationIdentification> buildAsListFilledWithRandomData(
            String identificationId,
            String identificationType,
            String issuingAuthority,
            OffsetDateTime issuingDate,
            String documentNumber,
            AttachmentRefOrValue attachment,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        OrganizationIdentification organizationIdentification = new OrganizationIdentification();
        organizationIdentification.setIdentificationId(StringUtils.isEmpty(identificationId) ? DEFAULT_IDENTIFICATION_ID
                : identificationId);
        organizationIdentification.setIdentificationType(StringUtils.isEmpty(identificationType) ?
                DEFAULT_IDENTIFICATION_TYPE : identificationType);
        organizationIdentification.setIssuingAuthority(issuingAuthority);
        organizationIdentification.setIssuingDate(issuingDate);
        organizationIdentification.setDocumentNumber(documentNumber);
        organizationIdentification.setAttachment(attachment);
        organizationIdentification.setValidFor(validFor);
        organizationIdentification.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationIdentification.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationIdentification.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationIdentification, organizationIdentification.getClass());

        return Arrays.asList(organizationIdentification);
    }

}
