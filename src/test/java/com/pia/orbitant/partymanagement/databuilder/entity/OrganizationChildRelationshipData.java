package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationChildRelationship;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationRef;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class OrganizationChildRelationshipData {

    public static final String DEFAULT_RELATIONSHIP_TYPE = "relation";
    public static final OrganizationRef DEFAULT_ORGANIZATION = OrganizationRefData.builder().build();

    public static final String BASE_TYPE = "OrganizationChildRelationship";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(OrganizationChildRelationship.class);
    public static final String TYPE = "OrganizationChildRelationship";

    private OrganizationChildRelationshipData() {
    }

    @Builder(builderMethodName = "builder")
    public static OrganizationChildRelationship build(
            String relationshipType,
            OrganizationRef organization,
            String baseType,
            String schemaLocation,
            String type) {

        OrganizationChildRelationship organizationChildRelationship = new OrganizationChildRelationship();
        organizationChildRelationship.setRelationshipType(StringUtils.isEmpty(relationshipType) ? DEFAULT_RELATIONSHIP_TYPE : relationshipType);
        organizationChildRelationship.setOrganization(organization == null ? DEFAULT_ORGANIZATION : organization);
        organizationChildRelationship.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationChildRelationship.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationChildRelationship.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return organizationChildRelationship;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<OrganizationChildRelationship> buildAsListFilledWithRandomData(
            String relationshipType,
            OrganizationRef organization,
            String baseType,
            String schemaLocation,
            String type) {

        OrganizationChildRelationship organizationChildRelationship = new OrganizationChildRelationship();
        organizationChildRelationship.setRelationshipType(StringUtils.isEmpty(relationshipType) ? DEFAULT_RELATIONSHIP_TYPE : relationshipType);
        organizationChildRelationship.setOrganization(organization == null ? DEFAULT_ORGANIZATION : organization);
        organizationChildRelationship.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationChildRelationship.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationChildRelationship.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationChildRelationship, organizationChildRelationship.getClass());

        return Arrays.asList(organizationChildRelationship);
    }

}
