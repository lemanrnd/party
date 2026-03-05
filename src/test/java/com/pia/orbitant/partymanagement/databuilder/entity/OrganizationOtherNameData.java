package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationOtherName;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class OrganizationOtherNameData {

    public static final String BASE_TYPE = "OrganizationOtherName";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(OrganizationOtherName.class);
    public static final String TYPE = "OrganizationOtherName";

    private OrganizationOtherNameData() {
    }

    @Builder(builderMethodName = "builder")
    public static OrganizationOtherName build(
            String name,
            String nameType,
            String tradingName,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        OrganizationOtherName organizationOtherName = new OrganizationOtherName();
        organizationOtherName.setName(name);
        organizationOtherName.setNameType(nameType);
        organizationOtherName.setTradingName(tradingName);
        organizationOtherName.setValidFor(validFor);
        organizationOtherName.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationOtherName.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationOtherName.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return organizationOtherName;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<OrganizationOtherName> buildAsListFilledWithRandomData(
            String name,
            String nameType,
            String tradingName,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        OrganizationOtherName organizationOtherName = new OrganizationOtherName();
        organizationOtherName.setName(name);
        organizationOtherName.setNameType(nameType);
        organizationOtherName.setTradingName(tradingName);
        organizationOtherName.setValidFor(validFor);
        organizationOtherName.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        organizationOtherName.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        organizationOtherName.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationOtherName, organizationOtherName.getClass());

        return Arrays.asList(organizationOtherName);
    }

}
