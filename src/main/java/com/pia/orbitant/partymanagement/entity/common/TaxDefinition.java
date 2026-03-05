package com.pia.orbitant.partymanagement.entity.common;

import com.fasterxml.jackson.annotation.JsonInclude;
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
 * Reference of a tax definition. A tax is levied by an authorized tax jurisdiction. There are many
 * different types of tax (Federal Tax levied by the US Government, State Tax levied by the State of
 * California,…).
 */
@Getter
@Setter
@Entity
@Validated
@JsonInclude(JsonInclude.Include.NON_NULL)
@ApiModel(
        description =
                "Reference of a tax definition. A tax is levied by an authorized tax jurisdiction. There are many different types of tax (Federal Tax levied by the US Government, State Tax levied by the State of California,…).")
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "tax_definition_tax_exemption_certificate_id_idx", columnList = "tax_exemption_certificate_id")
})
public class TaxDefinition extends SubEntity {

    @ApiModelProperty(required = true, value = "Unique identifier of the tax.")
    @JsonProperty("id")
    @NotBlank
    @NotNull
    private String id = null;

    @ApiModelProperty(value = "Tax name.")
    @JsonProperty("name")
    private String name = null;

    @ApiModelProperty(required = true, value = "Type of  the tax.")
    @JsonProperty("taxType")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "taxType")
    private String taxType = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "TaxDefinition";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(TaxDefinition.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "TaxDefinition";

    @ApiModelProperty(
            value = "The actual type of the target instance when needed for disambiguation.")
    @JsonProperty("@referredType")
    private String referredType = "referredType";
}
