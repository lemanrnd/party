package com.pia.orbitant.partymanagement.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.persistence.Embeddable;
import javax.validation.Valid;
import java.time.OffsetDateTime;

/**
 * A period of time, either as a deadline (endDateTime only) a startDateTime only, or both
 */
@Getter
@Setter
@Validated
@Embeddable
@NoArgsConstructor
@ApiModel(
        description =
                "A period of time, either as a deadline (endDateTime only) a startDateTime only, or both")
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
public class TimePeriod {
    @ApiModelProperty(value = "End of the time period, using IETC-RFC-3339 format")
    @Valid
    @JsonProperty("endDateTime")
    private OffsetDateTime endDateTime = null;

    @ApiModelProperty(
            value =
                    "Start of the time period, using IETC-RFC-3339 format. If you define a start, you must also define an end")
    @Valid
    @JsonProperty("startDateTime")
    private OffsetDateTime startDateTime = null;
}
