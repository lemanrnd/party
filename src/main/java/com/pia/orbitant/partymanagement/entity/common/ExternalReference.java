package com.pia.orbitant.partymanagement.entity.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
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
 * External reference of the individual or reference in other system
 */
@Getter
@Setter
@Entity
@ApiModel(description = "External reference of the individual or reference in other system")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "external_reference_individual_id_idx", columnList = "individual_id"),
        @Index(name = "external_reference_organization_id_idx", columnList = "organization_id")
})
public class ExternalReference extends SubEntity {

    @JsonProperty("id")
    @ApiModelProperty(required = true, value = "Unique identifier of an external reference.")
    @NotBlank
    @NotNull
    private String id;

    @ApiModelProperty(required = true, value = "Type of the external reference")
    @JsonProperty("externalReferenceType")
    @NotBlank
    @NotNull
    private String externalReferenceType = null;

    @ApiModelProperty(required = true, value = "External reference name")
    @JsonProperty("name")
    @NotBlank
    @NotNull
    private String name = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "ExternalReference";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(ExternalReference.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "ExternalReference";
}
