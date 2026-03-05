package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationRef;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class OrganizationRefData {

    public static final String DEFAULT_ID = "1001";

    public static final String BASE_TYPE = "OrganizationRef";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(OrganizationRef.class);
    public static final String TYPE = "OrganizationRef";
    public static final String REFERRED_TYPE = "OrganizationRef";

    private OrganizationRefData() {
    }

    @Builder(builderMethodName = "builder")
    public static OrganizationRef build(
            String id,
            String href,
            String name,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        OrganizationRef organizationRef = new OrganizationRef();
        organizationRef.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        organizationRef.setHref(href);
        organizationRef.setName(name);
        organizationRef.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationRef.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationRef.setType(StringUtils.isEmpty(type) ? TYPE : type);
        organizationRef.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : referredType);
        return organizationRef;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<OrganizationRef> buildAsListFilledWithRandomData(
            String id,
            String href,
            String name,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        OrganizationRef organizationRef = new OrganizationRef();
        organizationRef.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        organizationRef.setHref(href);
        organizationRef.setName(name);
        organizationRef.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationRef.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationRef.setType(StringUtils.isEmpty(type) ? TYPE : type);
        organizationRef.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : referredType);

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationRef, organizationRef.getClass());

        return Arrays.asList(organizationRef);
    }

}
