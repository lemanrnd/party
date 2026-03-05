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

import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * Describes a given characteristic of an object or entity through a name/value pair.
 */
@Getter
@Setter
@Entity
@ApiModel(
        description =
                "Describes a given characteristic of an object or entity through a name/value pair.")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "characteristic_individual_id_idx", columnList = "individual_id"),
        @Index(name = "characteristic_organization_id_idx", columnList = "organization_id")
})
public class Characteristic extends SubEntity {

    private static final long serialVersionUID = 4890994586719587918L;

    @ApiModelProperty(required = true, value = "Name of the characteristic")
    @JsonProperty("name")
    @NotBlank
    @NotNull
    private String name = null;

    @ApiModelProperty(value = "Data type of the value of the characteristic")
    @JsonProperty("valueType")
    @ConfiguredValue(key = "valueType")
    private String valueType = null;

    @ApiModelProperty(required = true, value = "")
    @JsonProperty("value")
    @NotBlank
    @NotNull
    private String value = null; // changed from Any to String

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "Characteristic";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(Characteristic.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "Characteristic";
}
