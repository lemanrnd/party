package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.Quantity;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.AttachmentRefOrValue;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class AttachmentRefOrValueData {

    public static final String DEFAULT_ID = "1001";

    public static final String BASE_TYPE = "AttachmentRefOrValue";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(AttachmentRefOrValue.class);
    public static final String TYPE = "AttachmentRefOrValue";
    public static final String REFERRED_TYPE = "AttachmentRefOrValue";

    private AttachmentRefOrValueData() {
    }

    @Builder(builderMethodName = "builder")
    public static AttachmentRefOrValue build(
            String id,
            String href,
            String attachmentType,
            String content,
            String description,
            String documentType,
            String mimeType,
            String name,
            String url,
            Quantity size,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        AttachmentRefOrValue attachmentRefOrValue = new AttachmentRefOrValue();
        attachmentRefOrValue.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        attachmentRefOrValue.setHref(href);
        attachmentRefOrValue.setAttachmentType(attachmentType);
        attachmentRefOrValue.setContent(content);
        attachmentRefOrValue.setDescription(description);
        attachmentRefOrValue.setDocumentType(documentType);
        attachmentRefOrValue.setMimeType(mimeType);
        attachmentRefOrValue.setName(name);
        attachmentRefOrValue.setUrl(url);
        attachmentRefOrValue.setSize(size);
        attachmentRefOrValue.setValidFor(validFor);
        attachmentRefOrValue.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        attachmentRefOrValue.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        attachmentRefOrValue.setType(StringUtils.isEmpty(type) ? TYPE : type);
        attachmentRefOrValue.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : referredType);
        return attachmentRefOrValue;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<AttachmentRefOrValue> buildAsListFilledWithRandomData(
            String id,
            String href,
            String attachmentType,
            String content,
            String description,
            String documentType,
            String mimeType,
            String name,
            String url,
            Quantity size,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type,
            String referredType) {

        AttachmentRefOrValue attachmentRefOrValue = new AttachmentRefOrValue();
        attachmentRefOrValue.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        attachmentRefOrValue.setHref(href);
        attachmentRefOrValue.setAttachmentType(attachmentType);
        attachmentRefOrValue.setContent(content);
        attachmentRefOrValue.setDescription(description);
        attachmentRefOrValue.setDocumentType(documentType);
        attachmentRefOrValue.setMimeType(mimeType);
        attachmentRefOrValue.setName(name);
        attachmentRefOrValue.setUrl(url);
        attachmentRefOrValue.setSize(size);
        attachmentRefOrValue.setValidFor(validFor);
        attachmentRefOrValue.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        attachmentRefOrValue.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        attachmentRefOrValue.setType(StringUtils.isEmpty(type) ? TYPE : type);
        attachmentRefOrValue.setReferredType(StringUtils.isEmpty(referredType) ? REFERRED_TYPE : referredType);

        TestDataUtil.fillObjectPrimitivesWithDummyData(attachmentRefOrValue, attachmentRefOrValue.getClass());

        return Arrays.asList(attachmentRefOrValue);
    }

}
