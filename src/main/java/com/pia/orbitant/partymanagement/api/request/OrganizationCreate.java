package com.pia.orbitant.partymanagement.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.entity.organization.Organization;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Generated;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * Organization represents a group of people identified by shared interests or purpose. Examples
 * include business, department and enterprise. Because of the complex nature of many businesses,
 * both organizations and organization units are represented by the same data. Skipped properties:
 * id,href
 */
@Getter
@Setter
@ApiModel(
        description =
                "Organization represents a group of people identified by shared interests or purpose. Examples include business, department and enterprise. Because of the complex nature of many businesses, both organizations and organization units are represented by the same data. Skipped properties: id,href",
        value = "Organization_Create")
@Validated
@Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
public class OrganizationCreate extends BaseOrganizationRequest {

    private static final String TYPE_NAME = Organization.class.getSimpleName();

    @ApiModelProperty(value = "Unique identifier of the organization")
    @JsonProperty("id")
    private String id = null;

    @ApiModelProperty(required = true, value = "Name that the organization (unit) trades under")
    @NotBlank
    @NotNull
    @JsonProperty("tradingName")
    private String tradingName = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = TYPE_NAME;

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(Organization.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = TYPE_NAME;

}
