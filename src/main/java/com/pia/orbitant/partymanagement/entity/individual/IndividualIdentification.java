package com.pia.orbitant.partymanagement.entity.individual;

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
 * Represents our registration of information used as proof of identity by an individual (passport,
 * national identity card, drivers license, social security number, birth certificate)
 */
@Getter
@Setter
@Entity
@ApiModel(
        description =
                "Represents our registration of information used as proof of identity by an individual (passport, national identity card, drivers license, social security number, birth certificate)")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "individual_identification_individual_id_idx", columnList = "individual_id")
})
public class IndividualIdentification extends SubEntity {

    @ApiModelProperty(required = true, value = "Identifier")
    @JsonProperty("identificationId")
    @NotBlank
    @NotNull
    private String identificationId = null;

    @ApiModelProperty(
            required = true,
            value =
                    "Identification type (passport, national identity card, drivers license, social security number, birth certificate)")
    @JsonProperty("identificationType")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "individualIdentificationType")
    private String identificationType = null;

    @ApiModelProperty(
            value = "Authority which has issued the identifier, such as: social security, town hall")
    @JsonProperty("issuingAuthority")
    private String issuingAuthority = null;

    @ApiModelProperty(value = "Date at which the identifier was issued")
    @Valid
    @JsonProperty("issuingDate")
    private OffsetDateTime issuingDate = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("attachment")
    @JoinColumn(name = "attachment_ref_or_value_id", foreignKey = @ForeignKey(name = "fk_individual_identification_attachment_ref_or_value"))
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
    private String baseType = "IndividualIdentification";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(IndividualIdentification.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "IndividualIdentification";

    @ApiModelProperty(value = "Country which has issued the identifier")
    @JsonProperty("issuingCountry")
    private String issuingCountry;
}
