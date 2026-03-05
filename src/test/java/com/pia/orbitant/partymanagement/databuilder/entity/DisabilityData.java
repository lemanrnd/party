package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.individual.Disability;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class DisabilityData {

    public static final String DEFAULT_DISABILITY_CODE = "Code";
    public static final String DEFAULT_DISABILITY_NAME = "Name";

    public static final String BASE_TYPE = "Disability";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(Disability.class);
    public static final String TYPE = "Disability";

    private DisabilityData() {
    }

    @Builder(builderMethodName = "builder")
    public static Disability build(
            String disabilityCode,
            String disabilityName,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        Disability disability = new Disability();
        disability.setDisabilityCode(StringUtils.isEmpty(disabilityCode) ? DEFAULT_DISABILITY_CODE : disabilityCode);
        disability.setDisabilityName(StringUtils.isEmpty(disabilityName) ? DEFAULT_DISABILITY_NAME : disabilityName);
        disability.setValidFor(validFor);
        disability.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        disability.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        disability.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return disability;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<Disability> buildAsListFilledWithRandomData(
            String disabilityCode,
            String disabilityName,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        Disability disability = new Disability();
        disability.setDisabilityCode(StringUtils.isEmpty(disabilityCode) ? DEFAULT_DISABILITY_CODE : disabilityCode);
        disability.setDisabilityName(StringUtils.isEmpty(disabilityName) ? DEFAULT_DISABILITY_NAME : disabilityName);
        disability.setValidFor(validFor);
        disability.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        disability.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        disability.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(disability, disability.getClass());

        return Arrays.asList(disability);
    }

}
