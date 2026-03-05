package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.RelatedPlaceRef;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class RelatedPlaceRefData {

    public static final String DEFAULT_ROLE = "Default_Role";

    public static final String BASE_TYPE = "RelatedPlaceRef";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(RelatedPlaceRef.class);
    public static final String TYPE = "RelatedPlaceRef";
    public static final String REFERRED_TYPE = "RelatedPlaceRef";

    private RelatedPlaceRefData() {
    }

    @Builder(builderMethodName = "builder")
    public static RelatedPlaceRef build(
            String id,
            String href,
            String name,
            String role,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        RelatedPlaceRef relatedPlaceRef = new RelatedPlaceRef();
        relatedPlaceRef.setId(id);
        relatedPlaceRef.setHref(href);
        relatedPlaceRef.setName(name);
        relatedPlaceRef.setRole(StringUtils.isEmpty(role) ? DEFAULT_ROLE : role);
        relatedPlaceRef.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        relatedPlaceRef.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        relatedPlaceRef.setType(StringUtils.isEmpty(type) ? TYPE : type);
        relatedPlaceRef.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : referredType);
        return relatedPlaceRef;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<RelatedPlaceRef> buildAsListFilledWithRandomData(
            String id,
            String href,
            String name,
            String role,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        RelatedPlaceRef relatedPlaceRef = new RelatedPlaceRef();
        relatedPlaceRef.setId(id);
        relatedPlaceRef.setHref(href);
        relatedPlaceRef.setName(name);
        relatedPlaceRef.setRole(StringUtils.isEmpty(role) ? DEFAULT_ROLE : role);
        relatedPlaceRef.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        relatedPlaceRef.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        relatedPlaceRef.setType(StringUtils.isEmpty(type) ? TYPE : type);
        relatedPlaceRef.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : referredType);
        TestDataUtil.fillObjectPrimitivesWithDummyData(relatedPlaceRef, relatedPlaceRef.getClass());
        return Arrays.asList(relatedPlaceRef);
    }
}
