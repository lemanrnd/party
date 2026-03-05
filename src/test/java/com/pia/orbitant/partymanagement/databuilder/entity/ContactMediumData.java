package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.ContactMedium;
import com.pia.orbitant.partymanagement.entity.common.MediumCharacteristic;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class ContactMediumData {

    public static final String DEFAULT_MEDIUM_TYPE = "TelephoneNumber";
    public static final MediumCharacteristic DEFAULT_MEDIUM_CHARACTERISTIC =
            MediumCharacteristicData.builder().build();

    public static final String BASE_TYPE = "ContactMedium";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(ContactMedium.class);
    public static final String TYPE = "ContactMedium";

    private ContactMediumData() {
    }

    @Builder(builderMethodName = "builder")
    public static ContactMedium build(
            String mediumType,
            Boolean preferred,
            MediumCharacteristic characteristic,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        ContactMedium contactMedium = new ContactMedium();
        contactMedium.setMediumType(StringUtils.isEmpty(mediumType) ? DEFAULT_MEDIUM_TYPE : mediumType);
        contactMedium.setPreferred(preferred);
        contactMedium.setCharacteristic(
                characteristic == null ? DEFAULT_MEDIUM_CHARACTERISTIC : characteristic);
        contactMedium.setValidFor(validFor);
        contactMedium.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        contactMedium.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        contactMedium.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return contactMedium;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<ContactMedium> buildAsListFilledWithRandomData(
            String mediumType,
            Boolean preferred,
            MediumCharacteristic characteristic,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        ContactMedium contactMedium = new ContactMedium();
        contactMedium.setMediumType(StringUtils.isEmpty(mediumType) ? DEFAULT_MEDIUM_TYPE : mediumType);
        contactMedium.setPreferred(preferred);
        contactMedium.setCharacteristic(
                characteristic == null ? DEFAULT_MEDIUM_CHARACTERISTIC : characteristic);
        contactMedium.setValidFor(validFor);
        contactMedium.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        contactMedium.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        contactMedium.setType(StringUtils.isEmpty(type) ? TYPE : type);
        TestDataUtil.fillObjectPrimitivesWithDummyData(contactMedium, contactMedium.getClass());
        return Arrays.asList(contactMedium);
    }
}
