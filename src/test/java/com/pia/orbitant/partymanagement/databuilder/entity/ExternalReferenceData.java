package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.ExternalReference;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class ExternalReferenceData {

    public static final String DEFAULT_ID = "1010";
    public static final String DEFAULT_EXTERNAL_REFERENCE_TYPE = "DocCom";
    public static final String DEFAULT_NAME = "MyExternalReferenceName";

    public static final String BASE_TYPE = "ExternalReference";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(ExternalReference.class);
    public static final String TYPE = "ExternalReference";

    private ExternalReferenceData() {
    }

    @Builder(builderMethodName = "builder")
    public static ExternalReference build(
            String id,
            String externalReferenceType,
            String name,
            String baseType,
            String schemaLocation,
            String type) {

        ExternalReference externalReference = new ExternalReference();
        externalReference.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        externalReference.setExternalReferenceType(
                StringUtils.isEmpty(externalReferenceType)
                        ? DEFAULT_EXTERNAL_REFERENCE_TYPE
                        : externalReferenceType);
        externalReference.setName(StringUtils.isEmpty(name) ? DEFAULT_NAME : name);
        externalReference.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        externalReference.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        externalReference.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return externalReference;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<ExternalReference> buildAsListFilledWithRandomData(
            String id,
            String externalReferenceType,
            String name,
            String baseType,
            String schemaLocation,
            String type) {

        ExternalReference externalReference = new ExternalReference();
        externalReference.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        externalReference.setExternalReferenceType(
                StringUtils.isEmpty(externalReferenceType)
                        ? DEFAULT_EXTERNAL_REFERENCE_TYPE
                        : externalReferenceType);
        externalReference.setName(StringUtils.isEmpty(name) ? DEFAULT_NAME : name);
        externalReference.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        externalReference.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        externalReference.setType(StringUtils.isEmpty(type) ? TYPE : type);
        TestDataUtil.fillObjectPrimitivesWithDummyData(externalReference, externalReference.getClass());
        return Arrays.asList(externalReference);
    }

}
