package com.pia.orbitant.partymanagement.entity.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.common.core.config.blankvalidator.NullableOrNotBlank;
import com.pia.orbitant.partymanagement.data.Quantity;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.entity.base.SubEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.Table;
import javax.validation.Valid;


/**
 * An attachment by value or by reference. An attachment complements the description of an element,
 * for example through a document, a video, a picture.
 */
@Getter
@Setter
@Entity
@Validated
@JsonInclude(JsonInclude.Include.NON_NULL)
@ApiModel(
        description =
                "An attachment by value or by reference. An attachment complements the description of an element, for example through a document, a video, a picture.")
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "attachment_ref_or_value_individual_id_idx", columnList = "individual_id"),
        @Index(name = "attachment_ref_or_value_organization_id_idx", columnList = "organization_id")
})
public class AttachmentRefOrValue extends SubEntity {
    private static final long serialVersionUID = -1253074840715356735L;

    @JsonProperty("id")
    @ApiModelProperty(allowEmptyValue = false, value = "Unique identifier of a attachment.")
    @NullableOrNotBlank
    private String id;

    @ApiModelProperty(value = "URI for this Attachment")
    @JsonProperty("href")
    private String href = null;

    @ApiModelProperty(value = "Attachment type such as video, picture")
    @JsonProperty("attachmentType")
    private String attachmentType = null;

    @ApiModelProperty(
            value = "The actual contents of the attachment object, if embedded, encoded as base64")
    @JsonProperty("content")
    private String content = null;

    @ApiModelProperty(value = "A narrative text describing the content of the attachment")
    @JsonProperty("description")
    private String description = null;

    @ApiModelProperty(value = "The type of the document")
    @JsonProperty("documentType")
    private String documentType = null;

    @ApiModelProperty(
            value = "Attachment mime type such as extension file for video, picture and document")
    @JsonProperty("mimeType")
    private String mimeType = null;

    @ApiModelProperty(value = "The name of the attachment")
    @JsonProperty("name")
    private String name = null;

    @ApiModelProperty(value = "Uniform Resource Locator, is a web page address (a subset of URI)")
    @JsonProperty("url")
    private String url = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("size")
    private Quantity size = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "Attachment";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(AttachmentRefOrValue.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "Attachment";

    @ApiModelProperty(
            value = "The actual type of the target instance when needed for disambiguation.")
    @JsonProperty("@referredType")
    private String referredType = "referredType";
}
