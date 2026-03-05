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
import java.util.List;

@Getter
@Setter
@ApiModel(description = "The event data structure")
@Validated
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationListEventPayload {

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("organization")
    private List<Organization> organization = null;
}
