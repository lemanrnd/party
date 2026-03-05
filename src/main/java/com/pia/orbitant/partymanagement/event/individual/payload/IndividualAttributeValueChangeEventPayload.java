package com.pia.orbitant.partymanagement.event.individual.payload;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.partymanagement.entity.individual.Individual;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Generated;
import javax.validation.Valid;

/**
 * The event data structure
 */
@Getter
@Setter
@ApiModel(description = "The event data structure")
@Validated
@NoArgsConstructor
@AllArgsConstructor
@Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
public class IndividualAttributeValueChangeEventPayload {
    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("individual")
    private Individual individual = null;
}
