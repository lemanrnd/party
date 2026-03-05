package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.Characteristic;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class CharacteristicData {

    public static final String DEFAULT_NAME = "MyCharacteristicName";
    public static final String DEFAULT_VALUE = "MyCharacteristicValue";

    public static final String BASE_TYPE = "Characteristic";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(Characteristic.class);
    public static final String TYPE = "Characteristic";

    private CharacteristicData() {
    }

    @Builder(builderMethodName = "builder")
    public static Characteristic build(
            String name,
            String valueType,
            String value,
            String baseType,
            String schemaLocation,
            String type) {

        Characteristic characteristic = new Characteristic();
        characteristic.setName(StringUtils.isEmpty(name) ? DEFAULT_NAME : name);
        characteristic.setValueType(valueType);
        characteristic.setValue(StringUtils.isEmpty(value) ? DEFAULT_VALUE : value);
        characteristic.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        characteristic.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        characteristic.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return characteristic;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<Characteristic> buildAsListFilledWithRandomData(
            String name,
            String valueType,
            String value,
            String baseType,
            String schemaLocation,
            String type) {

        Characteristic characteristic = new Characteristic();
        characteristic.setName(StringUtils.isEmpty(name) ? DEFAULT_NAME : name);
        characteristic.setValueType(valueType);
        characteristic.setValue(StringUtils.isEmpty(value) ? DEFAULT_VALUE : value);
        characteristic.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        characteristic.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        characteristic.setType(StringUtils.isEmpty(type) ? TYPE : type);
        TestDataUtil.fillObjectPrimitivesWithDummyData(characteristic, characteristic.getClass());
        return Arrays.asList(characteristic);
    }
}
