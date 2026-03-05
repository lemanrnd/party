package com.pia.orbitant.partymanagement.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.config.configuredvalue.ConfiguredValue;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.entity.common.ExternalReference;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationChildRelationship;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationIdentification;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationOtherName;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationParentRelationship;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.validation.Valid;
import java.util.List;

@Getter
@Setter
@Validated
public abstract class BaseOrganizationRequest extends BaseRequest {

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

    @ApiModelProperty(value = "Industry information for related entity.")
    @JsonProperty("industry")
    private String industry = null;

    @Valid
    @JsonProperty("existsDuring")
    private TimePeriod existsDuring = null;

    @Valid
    @JsonProperty("externalReference")
    private List<ExternalReference> externalReference = null;

    @Valid
    @JsonProperty("organizationChildRelationship")
    private List<OrganizationChildRelationship> organizationChildRelationship = null;

    @Valid
    @JsonProperty("organizationIdentification")
    private List<OrganizationIdentification> organizationIdentification = null;

    @Valid
    @JsonProperty("organizationParentRelationship")
    private OrganizationParentRelationship organizationParentRelationship = null;

    @Valid
    @JsonProperty("otherName")
    private List<OrganizationOtherName> otherName = null;

    @Valid
    @JsonProperty("status")
    @ConfiguredValue(key = "organizationStatus")
    private String status = null;

}
