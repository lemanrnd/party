package com.pia.orbitant.partymanagement.event.organization;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.event.AbstractEvent;
import com.pia.orbitant.partymanagement.event.organization.payload.OrganizationRetrieveEventPayload;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.validation.Valid;

@Getter
@Setter
@ApiModel(description = "The notification data structure")
@Validated
public class OrganizationRetrieveEvent extends AbstractEvent {

    @ApiModelProperty(value = "Reference of the ProcessFlow")
    @JsonProperty("href")
    private String href = null;

    @ApiModelProperty(value = "Identifier of the Process flow")
    @JsonProperty("id")
    private String id = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("event")
    private OrganizationRetrieveEventPayload event = null;
}
