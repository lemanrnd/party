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
 * Skills evaluated for an individual with a level and possibly with a limited validity when an
 * obsolescence is defined (Ex: the first-aid certificate first level is limited to one year and an
 * update training is required each year to keep the level).
 */
@Getter
@Setter
@Entity
@ApiModel(
        description =
                "Skills evaluated for an individual with a level and possibly with a limited validity when an obsolescence is defined (Ex: the first-aid certificate first level is limited to one year and an update training is required each year to keep the level).")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "skill_individual_id_idx", columnList = "individual_id")
})
public class Skill extends SubEntity {

    @ApiModelProperty(value = "A free text comment linked to the evaluation done")
    @JsonProperty("comment")
    private String comment = null;

    @ApiModelProperty(value = "Level of expertise in a skill evaluated for an individual")
    @JsonProperty("evaluatedLevel")
    @ConfiguredValue(key = "evaluatedLevel")
    private String evaluatedLevel = null;

    @ApiModelProperty(required = true, value = "Code of the skill")
    @JsonProperty("skillCode")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "skillCode")
    private String skillCode = null;

    @ApiModelProperty(required = true, value = "Name of the skill such as Java language,…")
    @JsonProperty("skillName")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "skillName")
    private String skillName = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "Skill";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(Skill.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "Skill";
}
