package com.pia.orbitant.partymanagement.entity.organization;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.config.blankvalidator.NullableOrNotBlank;
import com.pia.orbitant.common.core.config.configuredvalue.ConfiguredValue;
import com.pia.orbitant.partymanagement.data.TimePeriod;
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
import java.util.ArrayList;
import java.util.List;

/**
 * Organization represents a group of people identified by shared interests or purpose. Examples
 * include business, department and enterprise. Because of the complex nature of many businesses,
 * both organizations and organization units are represented by the same data.
 */
@Getter
@Setter
@Entity
@Validated
@JsonInclude(JsonInclude.Include.NON_EMPTY)

@ApiModel(
        description =
                "Organization represents a group of people identified by shared interests or purpose. Examples include business, department and enterprise. Because of the complex nature of many businesses, both organizations and organization units are represented by the same data.")
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
public class Organization extends TrackableEntity {

    @Id
    @ApiModelProperty(required = true, value = "Unique identifier of the individual")
    @JsonProperty("id")
    private String id = null;

    @ApiModelProperty(value = "Hyperlink to access the organization")
    @JsonProperty("href")
    @Transient
    private String href = null;

    @NullableOrNotBlank
    @JsonIgnore
    @ApiModelProperty(hidden = true)
    private String tenantId;

    @ApiModelProperty(value = "If value is true, the organization is the head office")
    @JsonProperty("isHeadOffice")
    private Boolean isHeadOffice = null;

    @ApiModelProperty(
            value =
                    "If value is true, the organization is a legal entity known by a national referential.")
    @JsonProperty("isLegalEntity")
    private Boolean isLegalEntity = null;

    @ApiModelProperty(value = "Organization name (department name for example)")
    @JsonProperty("name")
    private String name = null;

    @ApiModelProperty(value = "Type of the name : Co, Inc, Ltd,…")
    @JsonProperty("nameType")
    @ConfiguredValue(key = "nameType")
    private String nameType = null;

    @ApiModelProperty(value = "Type of Organization (company, department...)")
    @JsonProperty("organizationType")
    @ConfiguredValue(key = "organizationType")
    private String organizationType = null;

    @ApiModelProperty(required = true, value = "Name that the organization (unit) trades under")
    @JsonProperty("tradingName")
    @NotBlank
    @NotNull
    private String tradingName = null;

    @ApiModelProperty(value = "Industry information for related entity.")
    @JsonProperty("industry")
    private String industry = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("attachment")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = AttachmentRefOrValue.class)
    @JoinColumn(name = "organization_id", foreignKey = @ForeignKey(name = "fk_attachment_ref_or_value_organization"))
    private List<AttachmentRefOrValue> attachment = new ArrayList();

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("contactMedium")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = ContactMedium.class)
    @JoinColumn(name = "organization_id", foreignKey = @ForeignKey(name = "fk_contact_medium_organization"))
    private List<ContactMedium> contactMedium = new ArrayList();

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("creditRating")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = PartyCreditProfile.class)
    @JoinColumn(name = "organization_id", foreignKey = @ForeignKey(name = "fk_party_credit_profile_organization"))
    private List<PartyCreditProfile> creditRating = new ArrayList();

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("existsDuring")
    private TimePeriod existsDuring = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("externalReference")
    @JoinColumn(name = "organization_id", foreignKey = @ForeignKey(name = "fk_external_reference_organization"))
    @OneToMany(
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = ExternalReference.class)
    private List<ExternalReference> externalReference = new ArrayList();

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("organizationChildRelationship")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = OrganizationChildRelationship.class)
    @JoinColumn(name = "organization_id", foreignKey = @ForeignKey(name = "fk_organization_child_relationship_organization"))
    private List<OrganizationChildRelationship> organizationChildRelationship = new ArrayList();

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("organizationIdentification")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = OrganizationIdentification.class)
    @JoinColumn(name = "organization_id", foreignKey = @ForeignKey(name = "fk_organization_identification_organization"))
    private List<OrganizationIdentification> organizationIdentification = new ArrayList();

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("organizationParentRelationship")
    @JoinColumn(
            name = "organization_parent_relationship_id",
            foreignKey = @ForeignKey(name = "fk_organization_organization_parent_relationship"))
    @OneToOne(
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = OrganizationParentRelationship.class)
    private OrganizationParentRelationship organizationParentRelationship = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("otherName")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = OrganizationOtherName.class)
    @JoinColumn(
            name = "organization_id",
            foreignKey = @ForeignKey(name = "fk_organization_other_name_organization"))
    private List<OrganizationOtherName> otherName = new ArrayList();

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("partyCharacteristic")
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = Characteristic.class)
    @JoinColumn(name = "organization_id", foreignKey = @ForeignKey(name = "fk_characteristic_organization"))
    private List<Characteristic> partyCharacteristic = new ArrayList();

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("relatedParty")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = RelatedParty.class)
    @JoinColumn(name = "organization_id", foreignKey = @ForeignKey(name = "fk_related_party_organization"))
    private List<RelatedParty> relatedParty = new ArrayList();

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("status")
    @ConfiguredValue(key = "organizationStatus")
    private String status = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("taxExemptionCertificate")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = TaxExemptionCertificate.class)
    @JoinColumn(name = "organization_id", foreignKey = @ForeignKey(name = "fk_tax_exemption_certificate_organization"))
    private List<TaxExemptionCertificate> taxExemptionCertificate = new ArrayList();

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("marketSegment")
    @OneToMany(cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = MarketSegmentRef.class)
    @JoinColumn(name = "organization_id", foreignKey = @ForeignKey(name = "fk_market_segment_ref_organization"))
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
