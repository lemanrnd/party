package com.pia.orbitant.partymanagement.entity.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.entity.base.SubEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * Organization Related Entity reference. A related party defines party or party role linked to a specific
 * entity.
 */
@Getter
@Setter
@Entity
@ApiModel(
        description =
                "Organization Related Entity reference. A related party defines party or party role linked to a specific entity.")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Table(indexes = {
        @Index(name = "related_party_individual_id_idx", columnList = "individual_id"),
        @Index(name = "related_party_organization_id_idx", columnList = "organization_id")
})
public class RelatedParty extends SubEntity {

    @ApiModelProperty(required = true, value = "Unique Identifier of a related entity.")
    @JsonProperty("id")
    @NotBlank
    @NotNull
    private String id = null;

    @ApiModelProperty(value = "Reference of the related entity.")
    @JsonProperty("href")
    private String href = null;

    @ApiModelProperty(value = "Name of the related entity.")
    @JsonProperty("name")
    private String name = null;

    @ApiModelProperty(required = true, value = "Role played by the related party")
    @JsonProperty("role")
    @NotBlank
    @NotNull
    private String role = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "RelatedParty";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(RelatedParty.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "RelatedParty";

    @ApiModelProperty(
            value = "The actual type of the target instance when needed for disambiguation.")
    @JsonProperty("@referredType")
    private String referredType = "ReferredType";
}
