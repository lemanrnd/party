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
 * Ability of an individual to understand or converse in a language.
 */
@Getter
@Setter
@Entity
@ApiModel(description = "Ability of an individual to understand or converse in a language.")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "language_ability_individual_id_idx", columnList = "individual_id")
})
public class LanguageAbility extends SubEntity {

    @ApiModelProperty(
            value =
                    "A “true” value specifies whether the language is considered by the individual as his favourite one")
    @JsonProperty("isFavouriteLanguage")
    private Boolean isFavouriteLanguage = null;

    @ApiModelProperty(required = true, value = "Language code (RFC 5646)")
    @JsonProperty("languageCode")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "languageCode")
    private String languageCode = null;

    @ApiModelProperty(required = true, value = "Language name")
    @JsonProperty("languageName")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "languageName")
    private String languageName = null;

    @ApiModelProperty(value = "Listening proficiency evaluated for this language")
    @JsonProperty("listeningProficiency")
    @ConfiguredValue(key = "proficiency")
    private String listeningProficiency = null;

    @ApiModelProperty(value = "Reading proficiency evaluated for this language")
    @JsonProperty("readingProficiency")
    @ConfiguredValue(key = "proficiency")
    private String readingProficiency = null;

    @ApiModelProperty(value = "Speaking proficiency evaluated for this language")
    @JsonProperty("speakingProficiency")
    @ConfiguredValue(key = "proficiency")
    private String speakingProficiency = null;

    @ApiModelProperty(value = "Writing proficiency evaluated for this language")
    @JsonProperty("writingProficiency")
    @ConfiguredValue(key = "proficiency")
    private String writingProficiency = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "LanguageAbility";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(LanguageAbility.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "LanguageAbility";
}
