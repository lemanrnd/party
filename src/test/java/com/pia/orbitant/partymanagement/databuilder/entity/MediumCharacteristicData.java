package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.MediumCharacteristic;
import com.pia.orbitant.partymanagement.entity.common.RelatedPlaceRef;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class MediumCharacteristicData {

    public static final String BASE_TYPE = "MediumCharacteristic";
    public static final String SCHEMA_LOCATION =
            "https://host:port/" + HrefUtil.getSchemaLocation(MediumCharacteristic.class);
    public static final String TYPE = "MediumCharacteristic";

    private MediumCharacteristicData() {
    }

    @Builder(builderMethodName = "builder")
    public static MediumCharacteristic build(
            String city,
            String contactType,
            String country,
            String emailAddress,
            String faxNumber,
            String phoneNumber,
            List<RelatedPlaceRef> place,
            String postCode,
            String socialNetworkId,
            String stateOrProvince,
            String street1,
            String street2,
            String town,
            String locality,
            String buildingNumber,
            String unitNumber,
            String baseType,
            String schemaLocation,
            String type) {

        MediumCharacteristic mediumCharacteristic = new MediumCharacteristic();
        mediumCharacteristic.setCity(city);
        mediumCharacteristic.setContactType(contactType);
        mediumCharacteristic.setCountry(country);
        mediumCharacteristic.setEmailAddress(emailAddress);
        mediumCharacteristic.setFaxNumber(faxNumber);
        mediumCharacteristic.setPhoneNumber(phoneNumber);
        mediumCharacteristic.setPlace(place);
        mediumCharacteristic.setPostCode(postCode);
        mediumCharacteristic.setSocialNetworkId(socialNetworkId);
        mediumCharacteristic.setStateOrProvince(stateOrProvince);
        mediumCharacteristic.setStreet1(street1);
        mediumCharacteristic.setStreet2(street2);
        mediumCharacteristic.setTown(town);
        mediumCharacteristic.setLocality(locality);
        mediumCharacteristic.setBuildingNumber(buildingNumber);
        mediumCharacteristic.setUnitNumber(unitNumber);
        mediumCharacteristic.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        mediumCharacteristic.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        mediumCharacteristic.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return mediumCharacteristic;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<MediumCharacteristic> buildAsListFilledWithRandomData(
            String city,
            String contactType,
            String country,
            String emailAddress,
            String faxNumber,
            String phoneNumber,
            List<RelatedPlaceRef> place,
            String postCode,
            String socialNetworkId,
            String stateOrProvince,
            String street1,
            String street2,
            String town,
            String locality,
            String buildingNumber,
            String unitNumber,
            String baseType,
            String schemaLocation,
            String type) {

        MediumCharacteristic mediumCharacteristic = new MediumCharacteristic();
        mediumCharacteristic.setCity(city);
        mediumCharacteristic.setContactType(contactType);
        mediumCharacteristic.setCountry(country);
        mediumCharacteristic.setEmailAddress(emailAddress);
        mediumCharacteristic.setFaxNumber(faxNumber);
        mediumCharacteristic.setPhoneNumber(phoneNumber);
        mediumCharacteristic.setPlace(place);
        mediumCharacteristic.setPostCode(postCode);
        mediumCharacteristic.setSocialNetworkId(socialNetworkId);
        mediumCharacteristic.setStateOrProvince(stateOrProvince);
        mediumCharacteristic.setStreet1(street1);
        mediumCharacteristic.setStreet2(street2);
        mediumCharacteristic.setTown(town);
        mediumCharacteristic.setLocality(locality);
        mediumCharacteristic.setBuildingNumber(buildingNumber);
        mediumCharacteristic.setUnitNumber(unitNumber);
        mediumCharacteristic.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        mediumCharacteristic.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        mediumCharacteristic.setType(StringUtils.isEmpty(type) ? TYPE : type);
        TestDataUtil.fillObjectPrimitivesWithDummyData(mediumCharacteristic, mediumCharacteristic.getClass());
        return Arrays.asList(mediumCharacteristic);
    }
}
