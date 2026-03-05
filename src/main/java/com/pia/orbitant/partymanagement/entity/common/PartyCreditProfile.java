package com.pia.orbitant.partymanagement.entity.common;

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
 * An individual might be evaluated for its worthiness and this evaluation might be based on a
 * credit rating given by a credit agency.
 */
@Getter
@Setter
@Entity
@ApiModel(
        description =
                "An individual might be evaluated for its worthiness and this evaluation might be based on a credit rating given by a credit agency.")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "party_credit_profile_individual_id_idx", columnList = "individual_id"),
        @Index(name = "party_credit_profile_organization_id_idx", columnList = "organization_id")
})
public class PartyCreditProfile extends SubEntity {

    @ApiModelProperty(required = true, value = "Name of the credit agency giving the score")
    @JsonProperty("creditAgencyName")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "creditAgencyName")
    private String creditAgencyName = null;

    @ApiModelProperty(value = "Type of the credit agency giving the score")
    @JsonProperty("creditAgencyType")
    @ConfiguredValue(key = "creditAgencyType")
    private String creditAgencyType = null;

    @ApiModelProperty(value = "Reference corresponding to the credit rating")
    @JsonProperty("ratingReference")
    private String ratingReference = null;

    @ApiModelProperty(
            required = true,
            value =
                    "A measure of a party’s creditworthiness calculated on the basis of a combination of factors such as their income and credit history")
    @JsonProperty("ratingScore")
    @NotNull
    private Integer ratingScore = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "PartyCreditProfile";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(PartyCreditProfile.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "PartyCreditProfile";
}
