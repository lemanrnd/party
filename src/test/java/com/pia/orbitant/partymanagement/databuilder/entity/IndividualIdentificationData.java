package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.AttachmentRefOrValue;
import com.pia.orbitant.partymanagement.entity.individual.IndividualIdentification;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IndividualIdentificationData {

    public static final String DEFAULT_ID = "Code";
    public static final String DEFAULT_TYPE = "Name";

    public static final String BASE_TYPE = "IndividualIdentification";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(IndividualIdentification.class);
    public static final String TYPE = "IndividualIdentification";

    private IndividualIdentificationData() {
    }

    @Builder(builderMethodName = "builder")
    public static IndividualIdentification build(
            String identificationId,
            String identificationType,
            String issuingAuthority,
            OffsetDateTime issuingDate,
            String documentNumber,
            AttachmentRefOrValue attachmentRefOrValue,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type,
            String issuingCountry) {

        IndividualIdentification individualIdentification = new IndividualIdentification();
        individualIdentification.setIdentificationId(StringUtils.isEmpty(identificationId) ? DEFAULT_ID : identificationId);
        individualIdentification.setIdentificationType(StringUtils.isEmpty(identificationType) ? DEFAULT_TYPE : identificationType);
        individualIdentification.setIssuingAuthority(issuingAuthority);
        individualIdentification.setIssuingDate(issuingDate);
        individualIdentification.setDocumentNumber(documentNumber);
        individualIdentification.setAttachment(attachmentRefOrValue);
        individualIdentification.setValidFor(validFor);
        individualIdentification.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        individualIdentification.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        individualIdentification.setType(StringUtils.isEmpty(type) ? TYPE : type);
        individualIdentification.setIssuingCountry(issuingCountry);
        return individualIdentification;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<IndividualIdentification> buildAsListFilledWithRandomData(
            String identificationId,
            String identificationType,
            String issuingAuthority,
            OffsetDateTime issuingDate,
            String documentNumber,
            AttachmentRefOrValue attachmentRefOrValue,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type,
            String issuingCountry) {

        IndividualIdentification individualIdentification = new IndividualIdentification();
        individualIdentification.setIdentificationId(StringUtils.isEmpty(identificationId) ? DEFAULT_ID : identificationId);
        individualIdentification.setIdentificationType(StringUtils.isEmpty(identificationType) ? DEFAULT_TYPE : identificationType);
        individualIdentification.setIssuingAuthority(issuingAuthority);
        individualIdentification.setIssuingDate(issuingDate);
        individualIdentification.setDocumentNumber(documentNumber);
        individualIdentification.setAttachment(attachmentRefOrValue);
        individualIdentification.setValidFor(validFor);
        individualIdentification.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        individualIdentification.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        individualIdentification.setType(StringUtils.isEmpty(type) ? TYPE : type);
        individualIdentification.setIssuingCountry(issuingCountry);
        TestDataUtil.fillObjectPrimitivesWithDummyData(individualIdentification, individualIdentification.getClass());

        return Arrays.asList(individualIdentification);
    }


    @Builder(builderMethodName = "builderAsListFilledWithInvalidData")
    public static List<IndividualIdentification> builderAsListFilledWithInvalidData() {

        IndividualIdentification individualIdentification1 = new IndividualIdentification();
        individualIdentification1.setIdentificationId("51DD1234");
        individualIdentification1.setIdentificationType("passport");
        individualIdentification1.setIssuingAuthority("US Government");
        individualIdentification1.setDocumentNumber("Abc123");

        IndividualIdentification individualIdentification2 = new IndividualIdentification();
        individualIdentification2.setIdentificationId("51DD1234");
        individualIdentification2.setIdentificationType("passport");
        individualIdentification2.setIssuingAuthority("US Government");
        individualIdentification2.setDocumentNumber("Abc123");

        List<IndividualIdentification> list = new ArrayList<>();
        list.add(individualIdentification1);
        list.add(individualIdentification2);

        return list;
    }

    @Builder(builderMethodName = "builderAsListFilledWithValidData")
    public static List<IndividualIdentification> builderAsListFilledWithValidData() {

        IndividualIdentification individualIdentification1 = new IndividualIdentification();
        individualIdentification1.setIdentificationId("51DD1234");
        individualIdentification1.setIdentificationType("passport");
        individualIdentification1.setIssuingAuthority("US Government");
        individualIdentification1.setDocumentNumber("Abc123");

        IndividualIdentification individualIdentification2 = new IndividualIdentification();
        individualIdentification2.setIdentificationId("51DD1234");
        individualIdentification2.setIdentificationType("passport");
        individualIdentification2.setIssuingAuthority("TR Government");
        individualIdentification2.setDocumentNumber("Def123");

        List<IndividualIdentification> list = new ArrayList<>();
        list.add(individualIdentification1);
        list.add(individualIdentification2);

        return list;
    }

}
