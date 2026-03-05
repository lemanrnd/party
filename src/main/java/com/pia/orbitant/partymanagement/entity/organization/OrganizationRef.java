package com.pia.orbitant.partymanagement.entity.organization;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.entity.base.SubEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.Entity;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * OrganizationRef
 */
@Getter
@Setter
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Entity
public class OrganizationRef extends SubEntity {

    @ApiModelProperty(required = true, value = "Unique identifier of a related entity.")
    @JsonProperty("id")
    @NotBlank
    @NotNull
    private String id = null;

    @ApiModelProperty(value = "Reference of the related entity.")
    @JsonProperty("href")
    private String href = null;

    @ApiModelProperty(value = "Name of the related entity.")
    @JsonProperty("name")
    private String name = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "OrganizationRef";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(OrganizationRef.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "OrganizationRef";

    @ApiModelProperty(
            value = "The actual type of the target instance when needed for disambiguation.")
    @JsonProperty("@referredType")
    private String referredType = "referredType";
}
