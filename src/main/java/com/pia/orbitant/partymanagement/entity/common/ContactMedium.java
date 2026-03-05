package com.pia.orbitant.partymanagement.entity.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.common.core.config.configuredvalue.ConfiguredValue;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.entity.base.SubEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.*;
import javax.validation.Valid;


/**
 * Indicates the contact medium that could be used to contact the party.
 */
@Getter
@Setter
@Entity
@ApiModel(description = "Indicates the contact medium that could be used to contact the party.")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "contact_medium_individual_id_idx", columnList = "individual_id"),
        @Index(name = "contact_medium_organization_id_idx", columnList = "organization_id")
})
public class ContactMedium extends SubEntity {

    @ApiModelProperty(
            value =
                    "Type of the contact medium, such as: email address, telephone number, postal address")
    @JsonProperty("mediumType")
    @ConfiguredValue(key = "mediumType")
    private String mediumType = null;

    @ApiModelProperty(value = "If true, indicates that is the preferred contact medium")
    @JsonProperty("preferred")
    private Boolean preferred = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("characteristic")
    @JoinColumn(name = "medium_characteristic_id", foreignKey = @ForeignKey(name = "fk_contact_medium_characteristic"))
    @OneToOne(
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = MediumCharacteristic.class)
    private MediumCharacteristic characteristic = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "ContactMedium";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(ContactMedium.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "ContactMedium";
}
