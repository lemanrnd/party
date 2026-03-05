package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.MarketSegmentRef;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class MarketSegmentRefData {

    public static final String DEFAULT_ID = "def_id";

    public static final String BASE_TYPE = "MarketSegment";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(MarketSegmentRef.class);
    public static final String TYPE = "MarketSegment";
    public static final String REFERRED_TYPE = "MarketSegment";

    private MarketSegmentRefData() {
    }

    @Builder(builderMethodName = "builder")
    public static MarketSegmentRef build(
            String id,
            String href,
            String name,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        MarketSegmentRef marketSegmentRef = new MarketSegmentRef();
        marketSegmentRef.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        marketSegmentRef.setHref(href);
        marketSegmentRef.setName(name);
        marketSegmentRef.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        marketSegmentRef.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        marketSegmentRef.setType(StringUtils.isEmpty(type) ? TYPE : type);
        marketSegmentRef.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : type);
        return marketSegmentRef;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<MarketSegmentRef> buildAsListFilledWithRandomData(
            String id,
            String href,
            String name,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        MarketSegmentRef marketSegmentRef = new MarketSegmentRef();
        marketSegmentRef.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        marketSegmentRef.setHref(href);
        marketSegmentRef.setName(name);
        marketSegmentRef.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        marketSegmentRef.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        marketSegmentRef.setType(StringUtils.isEmpty(type) ? TYPE : type);
        marketSegmentRef.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : type);
        TestDataUtil.fillObjectPrimitivesWithDummyData(marketSegmentRef, marketSegmentRef.getClass());

        return Arrays.asList(marketSegmentRef);
    }

}
