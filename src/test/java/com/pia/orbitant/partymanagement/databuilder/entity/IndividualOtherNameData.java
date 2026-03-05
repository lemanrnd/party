package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.individual.IndividualOtherName;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class IndividualOtherNameData {

    public static final String BASE_TYPE = "IndividualOtherName";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(IndividualOtherName.class);
    public static final String TYPE = "IndividualOtherName";

    private IndividualOtherNameData() {
    }

    @Builder(builderMethodName = "builder")
    public static IndividualOtherName build(
            String aristocraticTitle,
            String familyName,
            String familyNamePrefix,
            String formattedName,
            String fullName,
            String generation,
            String givenName,
            String legalName,
            String middleName,
            String preferredGivenName,
            String title,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        IndividualOtherName individualOtherName = new IndividualOtherName();
        individualOtherName.setAristocraticTitle(aristocraticTitle);
        individualOtherName.setFamilyName(familyName);
        individualOtherName.setFamilyNamePrefix(familyNamePrefix);
        individualOtherName.setFormattedName(formattedName);
        individualOtherName.setFullName(fullName);
        individualOtherName.setGeneration(generation);
        individualOtherName.setGivenName(givenName);
        individualOtherName.setLegalName(legalName);
        individualOtherName.setMiddleName(middleName);
        individualOtherName.setPreferredGivenName(preferredGivenName);
        individualOtherName.setTitle(title);
        individualOtherName.setValidFor(validFor);
        individualOtherName.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        individualOtherName.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        individualOtherName.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return individualOtherName;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<IndividualOtherName> buildAsListFilledWithRandomData(
            String aristocraticTitle,
            String familyName,
            String familyNamePrefix,
            String formattedName,
            String fullName,
            String generation,
            String givenName,
            String legalName,
            String middleName,
            String preferredGivenName,
            String title,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        IndividualOtherName individualOtherName = new IndividualOtherName();
        individualOtherName.setAristocraticTitle(aristocraticTitle);
        individualOtherName.setFamilyName(familyName);
        individualOtherName.setFamilyNamePrefix(familyNamePrefix);
        individualOtherName.setFormattedName(formattedName);
        individualOtherName.setFullName(fullName);
        individualOtherName.setGeneration(generation);
        individualOtherName.setGivenName(givenName);
        individualOtherName.setLegalName(legalName);
        individualOtherName.setMiddleName(middleName);
        individualOtherName.setPreferredGivenName(preferredGivenName);
        individualOtherName.setTitle(title);
        individualOtherName.setValidFor(validFor);
        individualOtherName.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        individualOtherName.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        individualOtherName.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(individualOtherName, individualOtherName.getClass());

        return Arrays.asList(individualOtherName);
    }

}
