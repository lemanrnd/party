package com.pia.orbitant.partymanagement.databuilder.request;

import com.pia.orbitant.partymanagement.api.request.IndividualUpdate;
import com.pia.orbitant.partymanagement.entity.common.*;
import com.pia.orbitant.partymanagement.entity.individual.*;
import lombok.Builder;

import java.time.OffsetDateTime;
import java.util.List;

public class IndividualUpdateData {

    private IndividualUpdateData() {
    }

    @Builder
    public static IndividualUpdate build(
            String aristocraticTitle,
            OffsetDateTime birthDate,
            String countryOfBirth,
            OffsetDateTime deathDate,
            String familyName,
            String familyNamePrefix,
            String formattedName,
            String fullName,
            String gender,
            String generation,
            String givenName,
            String legalName,
            String location,
            String maritalStatus,
            String middleName,
            String nationality,
            String placeOfBirth,
            String preferredGivenName,
            String title,
            List<AttachmentRefOrValue> attachment,
            List<ContactMedium> contactMedium,
            List<PartyCreditProfile> creditRating,
            List<Disability> disability,
            List<ExternalReference> externalReference,
            List<IndividualIdentification> individualIdentification,
            List<LanguageAbility> languageAbility,
            List<IndividualOtherName> otherName,
            List<Characteristic> partyCharacteristic,
            List<RelatedParty> relatedParty,
            List<Skill> skill,
            String status,
            List<TaxExemptionCertificate> taxExemptionCertificate,
            List<MarketSegmentRef> marketSegment,
            String baseType,
            String schemaLocation,
            String type) {

        IndividualUpdate individualUpdate = new IndividualUpdate();
        individualUpdate.setAristocraticTitle(aristocraticTitle);
        individualUpdate.setBirthDate(birthDate);
        individualUpdate.setCountryOfBirth(countryOfBirth);
        individualUpdate.setDeathDate(deathDate);
        individualUpdate.setFamilyName(familyName);
        individualUpdate.setFamilyNamePrefix(familyNamePrefix);
        individualUpdate.setFormattedName(formattedName);
        individualUpdate.setFullName(fullName);
        individualUpdate.setGender(gender);
        individualUpdate.setGeneration(generation);
        individualUpdate.setGivenName(givenName);
        individualUpdate.setLegalName(legalName);
        individualUpdate.setLocation(location);
        individualUpdate.setMaritalStatus(maritalStatus);
        individualUpdate.setMiddleName(middleName);
        individualUpdate.setNationality(nationality);
        individualUpdate.setPlaceOfBirth(placeOfBirth);
        individualUpdate.setPreferredGivenName(preferredGivenName);
        individualUpdate.setTitle(title);
        individualUpdate.setAttachment(attachment);
        individualUpdate.setContactMedium(contactMedium);
        individualUpdate.setCreditRating(creditRating);
        individualUpdate.setDisability(disability);
        individualUpdate.setExternalReference(externalReference);
        individualUpdate.setIndividualIdentification(individualIdentification);
        individualUpdate.setLanguageAbility(languageAbility);
        individualUpdate.setOtherName(otherName);
        individualUpdate.setPartyCharacteristic(partyCharacteristic);
        individualUpdate.setRelatedParty(relatedParty);
        individualUpdate.setSkill(skill);
        individualUpdate.setStatus(status);
        individualUpdate.setTaxExemptionCertificate(taxExemptionCertificate);
        individualUpdate.setMarketSegment(marketSegment);
        individualUpdate.setBaseType(baseType);
        individualUpdate.setSchemaLocation(schemaLocation);
        individualUpdate.setType(type);
        return individualUpdate;
    }
}
