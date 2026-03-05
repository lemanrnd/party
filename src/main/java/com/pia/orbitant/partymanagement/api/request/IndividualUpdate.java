package com.pia.orbitant.partymanagement.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.config.blankvalidator.NullableOrNotBlank;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

/**
 * Individual represents a single human being (a man, woman or child). The individual can be a
 * customer, an employee or any other person that the organization needs to store information about.
 * Skipped properties: id,href
 */
@Getter
@Setter
@ApiModel(
        description =
                "Individual represents a single human being (a man, woman or child). The individual can be a customer, an employee or any other person that the organization needs to store information about. Skipped properties: id,href",
        value = "IndividualUpdate")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")

public class IndividualUpdate extends BaseIndividualRequest {

    @ApiModelProperty(
            value =
                    "Contains the non-chosen or inherited name. Also known as last name in the Western context")
    @NullableOrNotBlank
    @JsonProperty("familyName")
    private String familyName = null;

    @ApiModelProperty(value = "First name of the individual")
    @NullableOrNotBlank
    @JsonProperty("givenName")
    private String givenName = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = null;

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = null;

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = null;

}
