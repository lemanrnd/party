package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.*;
import com.pia.orbitant.partymanagement.entity.individual.*;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.List;

public class IndividualData {

    public static final String DEFAULT_ID = "1005";
    public static final String DEFAULT_HREF = "https://host:port/api/partyManagement/v4/individual/1005";
    public static final String DEFAULT_FAMILY_NAME = "Toy";
    public static final String DEFAULT_GIVEN_NAME = "Maria";

    public static final String BASE_TYPE = "Individual";
    public static final String SCHEMA_LOCATION = "https://host:port" + HrefUtil.getSchemaLocation(Individual.class);
    public static final String TYPE = "Individual";

    private IndividualData() {
    }

    @Builder(builderMethodName = "builder")
    public static Individual build(
            String id,
            String href,
            String tenantId,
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

        Individual individual = new Individual();
        individual.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        individual.setHref(StringUtils.isEmpty(href) ? DEFAULT_HREF : href);
        individual.setTenantId(tenantId);
        individual.setAristocraticTitle(aristocraticTitle);
        individual.setBirthDate(birthDate);
        individual.setCountryOfBirth(countryOfBirth);
        individual.setDeathDate(deathDate);
        individual.setFamilyName(StringUtils.isEmpty(familyName) ? DEFAULT_FAMILY_NAME : familyName);
        individual.setFamilyNamePrefix(familyNamePrefix);
        individual.setFormattedName(formattedName);
        individual.setFullName(fullName);
        individual.setGender(gender);
        individual.setGeneration(generation);
        individual.setGivenName(StringUtils.isEmpty(givenName) ? DEFAULT_GIVEN_NAME : givenName);
        individual.setLegalName(legalName);
        individual.setLocation(location);
        individual.setMaritalStatus(maritalStatus);
        individual.setMiddleName(middleName);
        individual.setNationality(nationality);
        individual.setPlaceOfBirth(placeOfBirth);
        individual.setPreferredGivenName(preferredGivenName);
        individual.setTitle(title);
        individual.setAttachment(attachment);
        individual.setContactMedium(contactMedium);
        individual.setCreditRating(creditRating);
        individual.setDisability(disability);
        individual.setExternalReference(externalReference);
        individual.setIndividualIdentification(individualIdentification);
        individual.setLanguageAbility(languageAbility);
        individual.setOtherName(otherName);
        individual.setPartyCharacteristic(partyCharacteristic);
        individual.setRelatedParty(relatedParty);
        individual.setSkill(skill);
        individual.setStatus(status);
        individual.setTaxExemptionCertificate(taxExemptionCertificate);
        individual.setMarketSegment(marketSegment);
        individual.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        individual.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        individual.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return individual;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<Individual> buildAsListFilledWithRandomData(
            String id,
            String href,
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

        Individual individual = new Individual();
        individual.setId(StringUtils.isEmpty(id) ? DEFAULT_ID : id);
        individual.setHref(StringUtils.isEmpty(href) ? DEFAULT_HREF : href);
        individual.setAristocraticTitle(aristocraticTitle);
        individual.setBirthDate(birthDate);
        individual.setCountryOfBirth(countryOfBirth);
        individual.setDeathDate(deathDate);
        individual.setFamilyName(StringUtils.isEmpty(familyName) ? DEFAULT_FAMILY_NAME : familyName);
        individual.setFamilyNamePrefix(familyNamePrefix);
        individual.setFormattedName(formattedName);
        individual.setFullName(fullName);
        individual.setGender(gender);
        individual.setGeneration(generation);
        individual.setGivenName(StringUtils.isEmpty(givenName) ? DEFAULT_GIVEN_NAME : givenName);
        individual.setLegalName(legalName);
        individual.setLocation(location);
        individual.setMaritalStatus(maritalStatus);
        individual.setMiddleName(middleName);
        individual.setNationality(nationality);
        individual.setPlaceOfBirth(placeOfBirth);
        individual.setPreferredGivenName(preferredGivenName);
        individual.setTitle(title);
        individual.setAttachment(attachment);
        individual.setContactMedium(contactMedium);
        individual.setCreditRating(creditRating);
        individual.setDisability(disability);
        individual.setExternalReference(externalReference);
        individual.setIndividualIdentification(individualIdentification);
        individual.setLanguageAbility(languageAbility);
        individual.setOtherName(otherName);
        individual.setPartyCharacteristic(partyCharacteristic);
        individual.setRelatedParty(relatedParty);
        individual.setSkill(skill);
        individual.setStatus(status);
        individual.setTaxExemptionCertificate(taxExemptionCertificate);
        individual.setMarketSegment(marketSegment);
        individual.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        individual.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        individual.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(individual, individual.getClass());

        return Arrays.asList(individual);
    }
}
