package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationParentRelationship;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationRef;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class OrganizationParentRelationshipData {

    public static final String DEFAULT_RELATIONSHIP_TYPE = "relation";
    public static final OrganizationRef DEFAULT_ORGANIZATION = OrganizationRefData.builder().build();

    public static final String BASE_TYPE = "OrganizationParentRelationship";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(OrganizationParentRelationship.class);
    public static final String TYPE = "OrganizationParentRelationship";

    private OrganizationParentRelationshipData() {
    }

    @Builder(builderMethodName = "builder")
    public static OrganizationParentRelationship build(
            String relationshipType,
            OrganizationRef organization,
            String baseType,
            String schemaLocation,
            String type) {

        OrganizationParentRelationship organizationParentRelationship = new OrganizationParentRelationship();
        organizationParentRelationship.setRelationshipType(StringUtils.isEmpty(relationshipType) ? DEFAULT_RELATIONSHIP_TYPE : relationshipType);
        organizationParentRelationship.setOrganization(organization == null ? DEFAULT_ORGANIZATION : organization);
        organizationParentRelationship.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationParentRelationship.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationParentRelationship.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return organizationParentRelationship;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<OrganizationParentRelationship> buildAsListFilledWithRandomData(
            String relationshipType,
            OrganizationRef organization,
            String baseType,
            String schemaLocation,
            String type) {

        OrganizationParentRelationship organizationParentRelationship = new OrganizationParentRelationship();
        organizationParentRelationship.setRelationshipType(StringUtils.isEmpty(relationshipType) ? DEFAULT_RELATIONSHIP_TYPE : relationshipType);
        organizationParentRelationship.setOrganization(organization == null ? DEFAULT_ORGANIZATION : organization);
        organizationParentRelationship.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationParentRelationship.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationParentRelationship.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationParentRelationship, organizationParentRelationship.getClass());

        return Arrays.asList(organizationParentRelationship);
    }

}
