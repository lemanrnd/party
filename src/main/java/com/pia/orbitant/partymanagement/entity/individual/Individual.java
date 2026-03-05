package com.pia.orbitant.partymanagement.entity.individual;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.config.blankvalidator.NullableOrNotBlank;
import com.pia.orbitant.common.core.config.configuredvalue.ConfiguredValue;
import com.pia.orbitant.partymanagement.entity.base.TrackableEntity;
import com.pia.orbitant.partymanagement.entity.common.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Individual represents a single human being (a man, woman or child). The individual can be a
 * customer, an employee or any other person that the organization needs to store information about.
 */
@Getter
@Setter
@Entity
@Validated
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@ApiModel(
        description =
                "Individual represents a single human being (a man, woman or child). The individual can be a customer, an employee or any other person that the organization needs to store information about.")
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
public class Individual extends TrackableEntity {

    private static final long serialVersionUID = -1769438495607040010L;

    @Id
    @ApiModelProperty(required = true, value = "Unique identifier of the individual")
    @JsonProperty("id")
    private String id = null;

    @ApiModelProperty(value = "Hyperlink to access the individual")
    @JsonProperty("href")
    @Transient
    private String href = null;

    @NullableOrNotBlank
    @JsonIgnore
    @ApiModelProperty(hidden = true)
    private String tenantId;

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

    @ApiModelProperty(
            value =
                    "Contains the non-chosen or inherited name. Also known as last name in the Western context")
    @JsonProperty("familyName")
    @NotBlank
    @NotNull
    private String familyName = null;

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

    @ApiModelProperty(value = "First name of the individual")
    @JsonProperty("givenName")
    @NotBlank
    @NotNull
    private String givenName = null;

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
    @JsonProperty("attachment")
    @ApiModelProperty(value = "")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = AttachmentRefOrValue.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_attachment_ref_or_value_individual"))
    private List<AttachmentRefOrValue> attachment = new ArrayList();

    @Valid
    @JsonProperty("contactMedium")
    @ApiModelProperty(value = "")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = ContactMedium.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_contact_medium_individual"))
    private List<ContactMedium> contactMedium = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("creditRating")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = PartyCreditProfile.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_party_credit_profile_contact_medium"))
    private List<PartyCreditProfile> creditRating = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("disability")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = Disability.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_disability_individual"))
    private List<Disability> disability = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("externalReference")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = ExternalReference.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_external_reference_individual"))
    private List<ExternalReference> externalReference = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("individualIdentification")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = IndividualIdentification.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_individual_identification_individual"))
    private List<IndividualIdentification> individualIdentification = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("languageAbility")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = LanguageAbility.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_language_ability_individual"))
    private List<LanguageAbility> languageAbility = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("otherName")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = IndividualOtherName.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_individual_other_name_individual"))
    private List<IndividualOtherName> otherName = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("partyCharacteristic")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = Characteristic.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_party_characteristic_individual"))
    private List<Characteristic> partyCharacteristic = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("relatedParty")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = RelatedParty.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_related_party_individual"))
    private List<RelatedParty> relatedParty = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("skill")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = Skill.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_skill_individual"))
    private List<Skill> skill = new ArrayList();

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("status")
    @ConfiguredValue(key = "individualStatus")
    private String status = null;

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("taxExemptionCertificate")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = TaxExemptionCertificate.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_individual_tax_exemption_certificate_individual"))
    private List<TaxExemptionCertificate> taxExemptionCertificate = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("marketSegment")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = MarketSegmentRef.class)
    @JoinColumn(name = "individual_id", foreignKey = @ForeignKey(name = "fk_market_segment_ref_individual"))
    private List<MarketSegmentRef> marketSegment = new ArrayList();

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
