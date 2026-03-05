package com.pia.orbitant.partymanagement.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.config.configuredvalue.ConfiguredValue;
import com.pia.orbitant.partymanagement.entity.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.Embeddable;


/**
 * An amount in a given unit
 */
@Getter
@Setter
@Validated
@Embeddable
@NoArgsConstructor
@ApiModel(description = "An amount in a given unit")
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
public class Quantity extends BaseEntity {
    @ApiModelProperty(value = "Numeric value in a given unit")
    @JsonProperty("amount")
    private Float amount = 1.0f;

    @ApiModelProperty(value = "Unit")
    @JsonProperty("units")
    @ConfiguredValue(key = "units")
    private String units = null;
}
