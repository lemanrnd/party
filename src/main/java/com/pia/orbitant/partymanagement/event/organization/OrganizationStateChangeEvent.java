package com.pia.orbitant.partymanagement.event.organization;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.common.core.event.AbstractEvent;
import com.pia.orbitant.partymanagement.event.organization.payload.OrganizationStateChangeEventPayload;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Generated;
import javax.validation.Valid;

/**
 * The notification data structure
 */
@Getter
@Setter
@ApiModel(description = "The notification data structure")
@Validated
@Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
public class OrganizationStateChangeEvent extends AbstractEvent {

    @ApiModelProperty(value = "Reference of the ProcessFlow")
    @JsonProperty("href")
    private String href = null;

    @ApiModelProperty(value = "Identifier of the Process flow")
    @JsonProperty("id")
    private String id = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("event")
    private OrganizationStateChangeEventPayload event = null;
}
