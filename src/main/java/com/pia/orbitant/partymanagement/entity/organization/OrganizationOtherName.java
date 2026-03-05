package com.pia.orbitant.partymanagement.entity.organization;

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
 * Keeps track of other names, for example the old name of an organization.
 */
@Getter
@Setter
@ApiModel(description = "Keeps track of other names, for example the old name of an organization.")
@Validated
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Entity
@Table(indexes = {
        @Index(name = "organization_other_name_organization_id_idx", columnList = "organization_id")
})
public class OrganizationOtherName extends SubEntity {

    @ApiModelProperty(value = "Organization name (department name for example)")
    @JsonProperty("name")
    private String name = null;

    @ApiModelProperty(value = "Co. , Inc. , Ltd. , Pty Ltd. , Plc; , Gmbh")
    @JsonProperty("nameType")
    @ConfiguredValue(key = "nameType")
    private String nameType = null;

    @ApiModelProperty(value = "The name that the organization trades under")
    @JsonProperty("tradingName")
    private String tradingName = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("validFor")
    private TimePeriod validFor = null;

    @ApiModelProperty(value = "When sub-classing, this defines the super-class")
    @JsonProperty("@baseType")
    private String baseType = "OrganizationOtherName";

    @ApiModelProperty(
            value = "A URI to a JSON-Schema file that defines additional attributes and relationships")
    @JsonProperty("@schemaLocation")
    private String schemaLocation = HrefUtil.getSchemaLocation(OrganizationOtherName.class);

    @ApiModelProperty(value = "When sub-classing, this defines the sub-class entity name")
    @JsonProperty("@type")
    private String type = "OrganizationOtherName";
}
