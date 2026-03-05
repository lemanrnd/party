package com.pia.orbitant.partymanagement.event.organization.payload;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.partymanagement.entity.organization.Organization;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.validation.Valid;

@Getter
@Setter
@ApiModel(description = "The event data structure")
@Validated
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationRetrieveEventPayload {

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("organization")
    private Organization organization = null;
}
