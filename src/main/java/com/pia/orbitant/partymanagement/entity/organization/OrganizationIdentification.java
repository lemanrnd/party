package com.pia.orbitant.partymanagement.entity.organization;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.common.core.config.configuredvalue.ConfiguredValue;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.entity.base.SubEntity;
import com.pia.orbitant.partymanagement.entity.common.AttachmentRefOrValue;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.OffsetDateTime;


/**
 * Represents our registration of information used as proof of identity by an organization
 */
@Getter
@Setter
@ApiModel(
        description =
                "Represents our registration of information used as proof of identity by an organization")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Entity
@Table(indexes = {
        @Index(name = "organization_identification_organization_id_idx", columnList = "organization_id")
})
public class OrganizationIdentification extends SubEntity {

    @ApiModelProperty(required = true, value = "Identifier")
    @JsonProperty("identificationId")
    @NotBlank
    @NotNull
    private String identificationId = null;

    @ApiModelProperty(
            required = true,
            value =
                    "Type of identification information used to identify the company in a country or internationally")
    @JsonProperty("identificationType")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "organizationIdentificationType")
    private String identificationType = null;

    @ApiModelProperty(value = "Authority which has issued the identifier (chamber of commerce...)")
    @JsonProperty("issuingAuthority")
    @ConfiguredValue(key = "organizationIssuingAuthority")
    private String issuingAuthority = null;

    @ApiModelProperty(value = "Date at which the identifier was issued")
    @Valid
    @JsonProperty("issuingDate")
    private OffsetDateTime issuingDate = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("attachment")
    @JoinColumn(name = "attachment_ref_or_value_id", foreignKey = @ForeignKey(name = "fk_organization_identification_attachment_ref_or_value"))
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = AttachmentRefOrValue.class)
    private AttachmentRefOrValue attachment = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @ApiModelProperty(value = "The identity card document number")
    @JsonProperty("documentNumber")
    private String documentNumber = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "OrganizationIdentification";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(OrganizationIdentification.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "OrganizationIdentification";
}
