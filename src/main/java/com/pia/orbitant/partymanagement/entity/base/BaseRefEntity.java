package com.pia.orbitant.partymanagement.entity.base;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.MappedSuperclass;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@MappedSuperclass
public class BaseRefEntity extends SubEntity {

    @NotBlank
    @NotNull
    @JsonProperty("id")
    private String id = null;

    @NotBlank
    @NotNull
    @JsonProperty("href")
    @ApiModelProperty(value = "Reference of the resource")
    private String href = null;
}
