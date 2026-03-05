package com.pia.orbitant.partymanagement.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pia.orbitant.partymanagement.entity.common.*;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import javax.validation.Valid;
import java.util.List;

@Getter
@Setter
@Validated
public abstract class BaseRequest {

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("partyCharacteristic")
    private List<Characteristic> partyCharacteristic = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("relatedParty")
    private List<RelatedParty> relatedParty = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("taxExemptionCertificate")
    private List<TaxExemptionCertificate> taxExemptionCertificate = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("marketSegment")
    private List<MarketSegmentRef> marketSegment = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("attachment")
    private List<AttachmentRefOrValue> attachment = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("contactMedium")
    private List<ContactMedium> contactMedium = null;

    @ApiModelProperty(value = "")
    @Valid
    @JsonProperty("creditRating")
    private List<PartyCreditProfile> creditRating = null;

}
