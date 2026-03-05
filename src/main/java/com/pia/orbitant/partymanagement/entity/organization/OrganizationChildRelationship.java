package com.pia.orbitant.partymanagement.entity.organization;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.common.core.config.configuredvalue.ConfiguredValue;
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

/**
 * Child references of an organization in a structure of organizations.
 */
@Getter
@Setter
@ApiModel(description = "Child references of an organization in a structure of organizations.")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Entity
@Table(indexes = {
        @Index(name = "organization_child_relationship_organization_id_idx", columnList = "organization_id")
})
public class OrganizationChildRelationship extends SubEntity {

    @ApiModelProperty(
            required = true,
            value =
                    "Type of the relationship. Could be juridical, hierarchical, geographical, functional for example.")
    @JsonProperty("relationshipType")
    @NotBlank
    @NotNull
    @ConfiguredValue(key = "relationshipType")
    private String relationshipType = null;

    @ApiModelProperty(required = true, value = "")
    @Valid
    @JsonProperty("organization")
    @NotNull
    @JoinColumn(name = "organization_ref_id", foreignKey = @ForeignKey(name = "fk_organization_child_relationship_organization_ref"))
    @OneToOne(
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            targetEntity = OrganizationRef.class)
    private OrganizationRef organization = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "OrganizationChildRelationship";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(OrganizationChildRelationship.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "OrganizationChildRelationship";
}
