package com.pia.orbitant.partymanagement.entity.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.common.core.config.configuredvalue.ConfiguredValue;
import com.pia.orbitant.partymanagement.entity.base.SubEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.*;
import java.util.List;

/**
 * Describes the contact medium characteristics that could be used to contact a party (an individual
 * or an organization)
 */
@Getter
@Setter
@Entity
@ApiModel(
        description =
                "Describes the contact medium characteristics that could be used to contact a party (an individual or an organization)")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
public class MediumCharacteristic extends SubEntity {

    @ApiModelProperty(value = "The city")
    @JsonProperty("city")
    private String city = null;

    @ApiModelProperty(
            value =
                    "The type of contact, for example: phone number such as mobile, fixed home, fixed office. postal address such as shipping instalation…")
    @JsonProperty("contactType")
    @ConfiguredValue(key = "contactType")
    private String contactType = null;

    @ApiModelProperty(value = "The country")
    @JsonProperty("country")
    private String country = null;

    @ApiModelProperty(value = "Full email address in standard format")
    @JsonProperty("emailAddress")
    private String emailAddress = null;

    @ApiModelProperty(value = "The fax number of the contact")
    @JsonProperty("faxNumber")
    private String faxNumber = null;

    @ApiModelProperty(value = "The primary phone number of the contact")
    @JsonProperty("phoneNumber")
    private String phoneNumber = null;

    @ApiModelProperty(value = "Related Entity reference. A related place defines a place described by reference or by value linked to a specific entity.")
    @JsonProperty("place")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = RelatedPlaceRef.class)
    @JoinColumn(name = "medium_characteristic_id", foreignKey = @ForeignKey(name = "fk_medium_characteristic_related_place_ref"))
    private List<RelatedPlaceRef> place = null;

    @ApiModelProperty(value = "Postcode")
    @JsonProperty("postCode")
    private String postCode = null;

    @ApiModelProperty(value = "Identifier as a member of a social network")
    @JsonProperty("socialNetworkId")
    private String socialNetworkId = null;

    @ApiModelProperty(value = "State or province")
    @JsonProperty("stateOrProvince")
    private String stateOrProvince = null;

    @ApiModelProperty(value = "Describes the street")
    @JsonProperty("street1")
    private String street1 = null;

    @ApiModelProperty(value = "Complementary street description")
    @JsonProperty("street2")
    private String street2 = null;

    @ApiModelProperty(value = "The town. A town is a compactly settled area usually larger than a village but smaller than a city (Turkey: Ilce) e.g. Pendik")
    @JsonProperty("town")
    private String town = null;

    @ApiModelProperty(value = "Neighborhood, village or other locality. e.g. Gencosman Mah.")
    @JsonProperty("locality")
    private String locality = null;

    @ApiModelProperty(value = "The street number of the building. e.g. 25")
    @JsonProperty("buildingNumber")
    private String buildingNumber = null;

    @ApiModelProperty(value = "Number of the interior unit within a building, such as a flat, apartment or office number. e.g. Daire:8")
    @JsonProperty("unitNumber")
    private String unitNumber = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "MediumCharacteristic";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(MediumCharacteristic.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "MediumCharacteristic";
}
