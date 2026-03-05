package com.pia.orbitant.partymanagement.databuilder.request;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.entity.common.*;
import com.pia.orbitant.partymanagement.entity.individual.*;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.time.OffsetDateTime;
import java.util.List;

public class IndividualCreateData {

    public static final String DEFAULT_GIVEN_NAME = "John";
    public static final String DEFAULT_FAMILY_NAME = "Create";

    public static final String BASE_TYPE = "Individual";
    public static final String TYPE = "Individual";

    public static final String SCHEMA_LOCATION = "https://host:port" + HrefUtil.getSchemaLocation(Individual.class);

    private IndividualCreateData() {
    }

    @Builder(builderMethodName = "validBuilder")
    private static IndividualCreate buildValid(
            String id,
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

        IndividualCreate individualCreate = new IndividualCreate();
        individualCreate.setId(id);
        individualCreate.setAristocraticTitle(aristocraticTitle);
        individualCreate.setBirthDate(birthDate);
        individualCreate.setCountryOfBirth(countryOfBirth);
        individualCreate.setDeathDate(deathDate);
        individualCreate.setFamilyName(StringUtils.isEmpty(familyName) ? DEFAULT_FAMILY_NAME : familyName);
        individualCreate.setFamilyNamePrefix(familyNamePrefix);
        individualCreate.setFormattedName(formattedName);
        individualCreate.setFullName(fullName);
        individualCreate.setGender(gender);
        individualCreate.setGeneration(generation);
        individualCreate.setGivenName(StringUtils.isEmpty(givenName) ? DEFAULT_GIVEN_NAME : givenName);
        individualCreate.setLegalName(legalName);
        individualCreate.setLocation(location);
        individualCreate.setMaritalStatus(maritalStatus);
        individualCreate.setMiddleName(middleName);
        individualCreate.setNationality(nationality);
        individualCreate.setPlaceOfBirth(placeOfBirth);
        individualCreate.setPreferredGivenName(preferredGivenName);
        individualCreate.setTitle(title);
        individualCreate.setAttachment(attachment);
        individualCreate.setContactMedium(contactMedium);
        individualCreate.setCreditRating(creditRating);
        individualCreate.setDisability(disability);
        individualCreate.setExternalReference(externalReference);
        individualCreate.setIndividualIdentification(individualIdentification);
        individualCreate.setLanguageAbility(languageAbility);
        individualCreate.setOtherName(otherName);
        individualCreate.setPartyCharacteristic(partyCharacteristic);
        individualCreate.setRelatedParty(relatedParty);
        individualCreate.setSkill(skill);
        individualCreate.setStatus(status);
        individualCreate.setTaxExemptionCertificate(taxExemptionCertificate);
        individualCreate.setMarketSegment(marketSegment);
        individualCreate.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        individualCreate.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        individualCreate.setType(StringUtils.isEmpty(type) ? TYPE : type);

        return individualCreate;
    }


    @Builder(builderMethodName = "invalidBuilder")
    private static IndividualCreate buildInvalid(
            String id,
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

        IndividualCreate individualCreate = new IndividualCreate();
        individualCreate.setId(id);
        individualCreate.setAristocraticTitle(aristocraticTitle);
        individualCreate.setBirthDate(birthDate);
        individualCreate.setCountryOfBirth(countryOfBirth);
        individualCreate.setDeathDate(deathDate);
        individualCreate.setFamilyName(null);
        individualCreate.setFamilyNamePrefix(familyNamePrefix);
        individualCreate.setFormattedName(formattedName);
        individualCreate.setFullName(fullName);
        individualCreate.setGender(gender);
        individualCreate.setGeneration(generation);
        individualCreate.setGivenName(null);
        individualCreate.setLegalName(legalName);
        individualCreate.setLocation(location);
        individualCreate.setMaritalStatus(maritalStatus);
        individualCreate.setMiddleName(middleName);
        individualCreate.setNationality(nationality);
        individualCreate.setPlaceOfBirth(placeOfBirth);
        individualCreate.setPreferredGivenName(preferredGivenName);
        individualCreate.setTitle(title);
        individualCreate.setAttachment(attachment);
        individualCreate.setContactMedium(contactMedium);
        individualCreate.setCreditRating(creditRating);
        individualCreate.setDisability(disability);
        individualCreate.setExternalReference(externalReference);
        individualCreate.setIndividualIdentification(individualIdentification);
        individualCreate.setLanguageAbility(languageAbility);
        individualCreate.setOtherName(otherName);
        individualCreate.setPartyCharacteristic(partyCharacteristic);
        individualCreate.setRelatedParty(relatedParty);
        individualCreate.setSkill(skill);
        individualCreate.setStatus(status);
        individualCreate.setTaxExemptionCertificate(taxExemptionCertificate);
        individualCreate.setMarketSegment(marketSegment);
        individualCreate.setBaseType(baseType);
        individualCreate.setSchemaLocation(schemaLocation);
        individualCreate.setType(type);

        return individualCreate;
    }
}
