package com.pia.orbitant.partymanagement.entity.individual;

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

import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.Table;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * Lack or inadequate strength or ability.
 */
@Getter
@Setter
@Entity
@ApiModel(description = "Lack or inadequate strength or ability.")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "disability_individual_id_idx", columnList = "individual_id")
})
public class Disability extends SubEntity {

    @ApiModelProperty(required = true, value = "Code of the disability")
    @JsonProperty("disabilityCode")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "disabilityCode")
    private String disabilityCode = null;

    @ApiModelProperty(required = true, value = "Name of the disability")
    @JsonProperty("disabilityName")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "disabilityName")
    private String disabilityName = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "Disability";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(Disability.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "Disability";

}
