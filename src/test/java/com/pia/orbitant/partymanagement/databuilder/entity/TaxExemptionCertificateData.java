package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.AttachmentRefOrValue;
import com.pia.orbitant.partymanagement.entity.common.TaxDefinition;
import com.pia.orbitant.partymanagement.entity.common.TaxExemptionCertificate;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class TaxExemptionCertificateData {

    public static final String DEFAULT_ID = "def_id";
    public static final List<TaxDefinition> DEFAULT_TAX_DEFINITION =
            TaxDefinitionData.builderAsListFilledWithRandomData().build();


    public static final String BASE_TYPE = "TaxExemptionCertificate";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(TaxExemptionCertificate.class);
    public static final String TYPE = "TaxExemptionCertificate";

    private TaxExemptionCertificateData() {
    }

    @Builder(builderMethodName = "builder")
    public static TaxExemptionCertificate build(
            String id,
            AttachmentRefOrValue attachment,
            List<TaxDefinition> taxDefinition,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        TaxExemptionCertificate taxExemptionCertificate = new TaxExemptionCertificate();
        taxExemptionCertificate.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        taxExemptionCertificate.setAttachment(attachment);
        taxExemptionCertificate.setTaxDefinition(taxDefinition == null ? DEFAULT_TAX_DEFINITION : taxDefinition);
        taxExemptionCertificate.setValidFor(validFor);
        taxExemptionCertificate.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        taxExemptionCertificate.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        taxExemptionCertificate.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return taxExemptionCertificate;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<TaxExemptionCertificate> buildAsListFilledWithRandomData(
            String id,
            AttachmentRefOrValue attachment,
            List<TaxDefinition> taxDefinition,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        TaxExemptionCertificate taxExemptionCertificate = new TaxExemptionCertificate();
        taxExemptionCertificate.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        taxExemptionCertificate.setAttachment(attachment);
        taxExemptionCertificate.setTaxDefinition(taxDefinition == null ? DEFAULT_TAX_DEFINITION : taxDefinition);
        taxExemptionCertificate.setValidFor(validFor);
        taxExemptionCertificate.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        taxExemptionCertificate.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        taxExemptionCertificate.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(taxExemptionCertificate, taxExemptionCertificate.getClass());

        return Arrays.asList(taxExemptionCertificate);
    }
}
