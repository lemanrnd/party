package com.pia.orbitant.partymanagement.entity.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.entity.base.BaseRefEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.Table;

@Getter
@Setter
@Entity
@ApiModel(
        description =
                "A list of market segment references provides references to the corresponding market segment.")
@Validated
@Table(indexes = {
        @Index(name = "market_segment_ref_individual_id_idx", columnList = "individual_id"),
        @Index(name = "market_segment_ref_organization_id_idx", columnList = "organization_id")
})
public class MarketSegmentRef extends BaseRefEntity {

    @ApiModelProperty(value = "Market segment reference name")
    @JsonProperty("name")
    private String name = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "MarketSegment";

    @ApiModelProperty(value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(MarketSegmentRef.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "MarketSegment";

    @ApiModelProperty(
            value = "The actual type of the target instance when needed for disambiguation.")
    @JsonProperty("@referredType")
    private String referredType = "ReferredType";
}
