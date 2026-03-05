package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.RelatedParty;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class RelatedPartyData {

    public static final String DEFAULT_ID = "1001";

    public static final String BASE_TYPE = "RelatedParty";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(RelatedParty.class);
    public static final String TYPE = "RelatedParty";
    public static final String REFERRED_TYPE = "RelatedParty";

    private RelatedPartyData() {
    }

    @Builder(builderMethodName = "builder")
    public static RelatedParty build(
            String id,
            String href,
            String name,
            String role,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        RelatedParty relatedParty = new RelatedParty();
        relatedParty.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        relatedParty.setHref(href);
        relatedParty.setName(name);
        relatedParty.setRole(role);
        relatedParty.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        relatedParty.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        relatedParty.setType(StringUtils.isEmpty(type) ? TYPE : type);
        relatedParty.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : referredType);
        return relatedParty;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<RelatedParty> buildAsListFilledWithRandomData(
            String id,
            String href,
            String name,
            String role,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        RelatedParty relatedParty = new RelatedParty();
        relatedParty.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        relatedParty.setHref(href);
        relatedParty.setName(name);
        relatedParty.setRole(role);
        relatedParty.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        relatedParty.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        relatedParty.setType(StringUtils.isEmpty(type) ? TYPE : type);
        relatedParty.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : referredType);
        TestDataUtil.fillObjectPrimitivesWithDummyData(relatedParty, relatedParty.getClass());
        return Arrays.asList(relatedParty);
    }

}
