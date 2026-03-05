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

/**
 * Keeps track of other names, for example the old name of a woman before marriage or an artist
 * name.
 */
@Getter
@Setter
@Entity
@ApiModel(
        description =
                "Keeps track of other names, for example the old name of a woman before marriage or an artist name.")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "individual_other_name_individual_id_idx", columnList = "individual_id")
})
public class IndividualOtherName extends SubEntity {

    @ApiModelProperty(value = "e.g. Baron, Graf, Earl,…")
    @JsonProperty("aristocraticTitle")
    @ConfiguredValue(key = "aristocraticTitle")
    private String aristocraticTitle = null;

    @ApiModelProperty(
            value =
                    "Contains the non-chosen or inherited name. Also known as last name in the Western context")
    @JsonProperty("familyName")
    private String familyName = null;

    @ApiModelProperty(value = "Family name prefix")
    @JsonProperty("familyNamePrefix")
    private String familyNamePrefix = null;

    @ApiModelProperty(
            value =
                    ". A fully formatted name in one string with all of its pieces in their proper place and all of the necessary punctuation. Useful for specific contexts (Chinese, Japanese, Korean,…)")
    @JsonProperty("formattedName")
    private String formattedName = null;

    @ApiModelProperty(value = "Full name flatten (first, middle, and last names)")
    @JsonProperty("fullName")
    private String fullName = null;

    @ApiModelProperty(value = "e.g. Sr, Jr…")
    @JsonProperty("generation")
    @ConfiguredValue(key = "generation")
    private String generation = null;

    @ApiModelProperty(value = "First name")
    @JsonProperty("givenName")
    private String givenName = null;

    @ApiModelProperty(value = "Legal name or birth name (name one has for official purposes)")
    @JsonProperty("legalName")
    private String legalName = null;

    @ApiModelProperty(value = "Middle name or initial")
    @JsonProperty("middleName")
    private String middleName = null;

    @ApiModelProperty(
            value =
                    "Contains the chosen name by which the person prefers to be addressed. Note: This name may be a name other than a given name, such as a nickname")
    @JsonProperty("preferredGivenName")
    private String preferredGivenName = null;

    @ApiModelProperty(value = "Use for titles (aristrocatic, social, ...): Pr, Dr, Sir,....")
    @JsonProperty("title")
    @ConfiguredValue(key = "title")
    private String title = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "IndividualOtherName";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(IndividualOtherName.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "IndividualOtherName";
}
