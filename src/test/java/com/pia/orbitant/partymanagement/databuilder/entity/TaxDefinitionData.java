package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.TaxDefinition;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class TaxDefinitionData {

    public static final String DEFAULT_ID = "def_id";
    public static final String DEFAULT_TAX_TYPE = "tax_type";

    public static final String BASE_TYPE = "TaxDefinition";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(TaxDefinition.class);
    public static final String TYPE = "TaxDefinition";
    public static final String REFERRED_TYPE = "TaxDefinition";

    private TaxDefinitionData() {
    }

    @Builder(builderMethodName = "builder")
    public static TaxDefinition build(
            String id,
            String name,
            String taxType,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        TaxDefinition taxDefinition = new TaxDefinition();
        taxDefinition.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        taxDefinition.setName(name);
        taxDefinition.setTaxType(StringUtils.isEmpty(taxType) ? DEFAULT_TAX_TYPE : taxType);
        taxDefinition.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        taxDefinition.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        taxDefinition.setType(StringUtils.isEmpty(type) ? TYPE : type);
        taxDefinition.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : referredType);
        return taxDefinition;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<TaxDefinition> buildAsListFilledWithRandomData(
            String id,
            String name,
            String taxType,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        TaxDefinition taxDefinition = new TaxDefinition();
        taxDefinition.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        taxDefinition.setName(name);
        taxDefinition.setTaxType(StringUtils.isEmpty(taxType) ? DEFAULT_TAX_TYPE : taxType);
        taxDefinition.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        taxDefinition.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        taxDefinition.setType(StringUtils.isEmpty(type) ? TYPE : type);
        taxDefinition.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : referredType);

        TestDataUtil.fillObjectPrimitivesWithDummyData(taxDefinition, taxDefinition.getClass());

        return Arrays.asList(taxDefinition);
    }

}
