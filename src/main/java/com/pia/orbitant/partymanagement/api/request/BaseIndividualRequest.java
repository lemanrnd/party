package com.pia.orbitant.partymanagement.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.config.configuredvalue.ConfiguredValue;
import com.pia.orbitant.partymanagement.entity.common.ExternalReference;
import com.pia.orbitant.partymanagement.entity.individual.*;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.validation.Valid;
import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@Validated
public abstract class BaseIndividualRequest extends BaseRequest {

    @ApiModelProperty(value = "e.g. Baron, Graf, Earl,…")
    @JsonProperty("aristocraticTitle")
    @ConfiguredValue(key = "aristocraticTitle")
    private String aristocraticTitle = null;

    @ApiModelProperty(value = "Birth date")
    @Valid
    @JsonProperty("birthDate")
    private OffsetDateTime birthDate = null;

    @ApiModelProperty(value = "Country where the individual was born")
    @JsonProperty("countryOfBirth")
    private String countryOfBirth = null;

    @ApiModelProperty(value = "Date of death")
    @Valid
    @JsonProperty("deathDate")
    private OffsetDateTime deathDate = null;

    @ApiModelProperty(value = "Family name prefix")
    @JsonProperty("familyNamePrefix")
    private String familyNamePrefix = null;

    @ApiModelProperty(
            value =
                    "A fully formatted name in one string with all of its pieces in their proper place and all of the necessary punctuation. Useful for specific contexts (Chinese, Japanese, Korean,…)")
    @JsonProperty("formattedName")
    private String formattedName = null;

    @ApiModelProperty(value = "Full name flatten (first, middle, and last names)")
    @JsonProperty("fullName")
    private String fullName = null;

    @ApiModelProperty(value = "Gender")
    @JsonProperty("gender")
    @ConfiguredValue(key = "gender")
    private String gender = null;

    @ApiModelProperty(value = "e.g.. Sr, Jr, III (the third),…")
    @JsonProperty("generation")
    @ConfiguredValue(key = "generation")
    private String generation = null;

    @ApiModelProperty(value = "Legal name or birth name (name one has for official purposes)")
    @JsonProperty("legalName")
    private String legalName = null;

    @ApiModelProperty(
            value =
                    "Temporary current location od the individual (may be used if the individual has approved its sharing)")
    @JsonProperty("location")
    private String location = null;

    @ApiModelProperty(value = "Marital status (married, divorced, widow ...)")
    @JsonProperty("maritalStatus")
    @ConfiguredValue(key = "maritalStatus")
    private String maritalStatus = null;

    @ApiModelProperty(value = "Middles name or initial")
    @JsonProperty("middleName")
    private String middleName = null;

    @ApiModelProperty(value = "Nationality")
    @JsonProperty("nationality")
    private String nationality = null;

    @ApiModelProperty(value = "Reference to the place where the individual was born")
    @JsonProperty("placeOfBirth")
    private String placeOfBirth = null;

    @ApiModelProperty(
            value =
                    "Contains the chosen name by which the individual prefers to be addressed. Note: This name may be a name other than a given name, such as a nickname")
    @JsonProperty("preferredGivenName")
    private String preferredGivenName = null;

    @ApiModelProperty(value = "Useful for titles (aristocratic, social,...) Pr, Dr, Sir, ...")
    @JsonProperty("title")
    @ConfiguredValue(key = "title")
    private String title = null;

    @Valid
    @JsonProperty("disability")
    private List<Disability> disability = null;

    @Valid
    @JsonProperty("externalReference")
    private List<ExternalReference> externalReference = null;

    @Valid
    @JsonProperty("individualIdentification")
    private List<IndividualIdentification> individualIdentification = null;

    @Valid
    @JsonProperty("languageAbility")
    private List<LanguageAbility> languageAbility = null;

    @Valid
    @JsonProperty("otherName")
    private List<IndividualOtherName> otherName = null;

    @Valid
    @JsonProperty("skill")
    private List<Skill> skill = null;

    @Valid
    @JsonProperty("status")
    @ConfiguredValue(key = "individualStatus")
    private String status = null;

}
