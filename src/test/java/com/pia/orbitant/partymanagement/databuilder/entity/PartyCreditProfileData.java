package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.PartyCreditProfile;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class PartyCreditProfileData {

    public static final String DEFAULT_AGENCY_NAME = "Agency";
    public static final Integer DEFAULT_RATING_SCORE = 1;

    public static final String BASE_TYPE = "PartyCreditProfile";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(PartyCreditProfileData.class);
    public static final String TYPE = "PartyCreditProfile";

    private PartyCreditProfileData() {
    }

    @Builder(builderMethodName = "builder")
    public static PartyCreditProfile build(
            String creditAgencyName,
            String creditAgencyType,
            String ratingReference,
            Integer ratingScore,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        PartyCreditProfile partyCreditProfile = new PartyCreditProfile();
        partyCreditProfile.setCreditAgencyName(StringUtils.isEmpty(DEFAULT_AGENCY_NAME) ? DEFAULT_AGENCY_NAME : creditAgencyName);
        partyCreditProfile.setCreditAgencyType(creditAgencyType);
        partyCreditProfile.setRatingReference(ratingReference);
        partyCreditProfile.setRatingScore(ratingScore == null ? DEFAULT_RATING_SCORE : ratingScore);
        partyCreditProfile.setValidFor(validFor);
        partyCreditProfile.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        partyCreditProfile.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        partyCreditProfile.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return partyCreditProfile;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<PartyCreditProfile> buildAsListFilledWithRandomData(
            String creditAgencyName,
            String creditAgencyType,
            String ratingReference,
            Integer ratingScore,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        PartyCreditProfile partyCreditProfile = new PartyCreditProfile();
        partyCreditProfile.setCreditAgencyName(StringUtils.isEmpty(DEFAULT_AGENCY_NAME) ? DEFAULT_AGENCY_NAME : creditAgencyName);
        partyCreditProfile.setCreditAgencyType(creditAgencyType);
        partyCreditProfile.setRatingReference(ratingReference);
        partyCreditProfile.setRatingScore(ratingScore == null ? DEFAULT_RATING_SCORE : ratingScore);
        partyCreditProfile.setValidFor(validFor);
        partyCreditProfile.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        partyCreditProfile.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        partyCreditProfile.setType(StringUtils.isEmpty(type) ? TYPE : type);
        TestDataUtil.fillObjectPrimitivesWithDummyData(partyCreditProfile, partyCreditProfile.getClass());
        return Arrays.asList(partyCreditProfile);
    }

}
