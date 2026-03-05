package com.pia.orbitant.partymanagement.entity.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.entity.base.BaseRefEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Generated;
import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@Entity
@Validated
@JsonInclude(JsonInclude.Include.NON_NULL)
@Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2020-08-06T16:18:12.665+03:00[Europe/Istanbul]")
@ApiModel(description = "Related Entity reference. A related place defines a place described by reference or by value linked to a specific entity. The polymorphic attributes @type, @schemaLocation & @referredType are related to the place entity and not the RelatedPlaceRef class itself")
@Table(indexes = {
        @Index(name = "related_place_ref_medium_characteristic_id_idx", columnList = "medium_characteristic_id")
})
public class RelatedPlaceRef extends BaseRefEntity {

    @JsonProperty("name")
    @ApiModelProperty(value = "A user-friendly name for the place, such as [Paris Store], [London Store], [Main Home]")
    private String name = null;

    @NotNull
    @NotBlank
    @JsonProperty("role")
    @ApiModelProperty(required = true, value = "")
    private String role = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "RelatedPlaceRef";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(RelatedPlaceRef.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "RelatedPlaceRef";

    @JsonProperty("@referredType")
    @ApiModelProperty(value = "The actual type of the target instance when needed for disambiguation.")
    private String referredType = null;
}