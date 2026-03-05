package com.pia.orbitant.partymanagement.entity.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.entity.base.SubEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.*;
import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * A tax exemption certificate represents a tax exemption granted to a party (individual or
 * organization) by a tax jurisdiction which may be a city, state, country,... An exemption has a
 * certificate identifier (received from the jurisdiction that levied the tax) and a validity
 * period. An exemption is per tax types and determines for each type of tax what portion of the tax
 * is exempted (partial by percentage or complete) via the tax definition.
 */
@Getter
@Setter
@Entity
@ApiModel(
        description =
                "A tax exemption certificate represents a tax exemption granted to a party (individual or organization) by a tax jurisdiction which may be a city, state, country,... An exemption has a certificate identifier (received from the jurisdiction that levied the tax) and a validity period. An exemption is per tax types and determines for each type of tax what portion of the tax is exempted (partial by percentage or complete) via the tax definition.")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "tax_exemption_certificate_individual_id_idx", columnList = "individual_id"),
        @Index(name = "tax_exemption_certificate_organization_id_idx", columnList = "organization_id")
})
public class TaxExemptionCertificate extends SubEntity {

    @ApiModelProperty(required = true, value = "Unique identifier of the certificate of the tax exemption")
    @JsonProperty("id")
    @NotBlank
    @NotNull
    private String id = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("attachment")
    @JoinColumn(name = "attachment_ref_or_value_id", foreignKey = @ForeignKey(name = "fk_tax_exemption_certificate_attachment_ref_or_value"))
    @OneToOne(
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = AttachmentRefOrValue.class)
    private AttachmentRefOrValue attachment = null;

    @Valid
    @ApiModelProperty(value = "")
    @JsonProperty("taxDefinition")
    @NotNull
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, targetEntity = TaxDefinition.class)
    @JoinColumn(name = "tax_exemption_certificate_id", foreignKey = @ForeignKey(name = "fk_tax_exemption_certificate_tax_definition"))
    private List<TaxDefinition> taxDefinition = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "TaxExemptionCertificate";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(TaxExemptionCertificate.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "TaxExemptionCertificate";
}
