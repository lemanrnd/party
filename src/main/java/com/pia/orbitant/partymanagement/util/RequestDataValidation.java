package com.pia.orbitant.partymanagement.util;

import com.google.common.base.Strings;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.PathNotFoundException;
import com.pia.orbitant.common.core.exception.common.ExceptionFactory;
import com.pia.orbitant.common.core.exception.common.OrbitantException;
import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.api.request.IndividualUpdate;
import com.pia.orbitant.partymanagement.api.request.OrganizationUpdate;
import com.pia.orbitant.partymanagement.entity.individual.*;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.util.CollectionUtils;

import java.time.OffsetDateTime;
import java.util.*;

@Slf4j
public class RequestDataValidation {

    private RequestDataValidation() {
    }

    public static void checkValidation(String requestPayload) throws OrbitantException {
        checkForDuplicateRelatedParty(requestPayload);
        checkLogicalDate(requestPayload);
    }


    public static void checkUniquenessOfIndividualCreate(IndividualCreate individualCreate) throws OrbitantException {
        checkDisabilityUniquenessOfIndividualCreate(individualCreate);
        checkSkillUniquenessOfIndividualCreate(individualCreate);
        checkLanguageUniquenessOfIndividualCreate(individualCreate);
    }

    public static void checkUniquenessOfIndividualUpdate(IndividualUpdate individualUpdate) throws OrbitantException {
        checkDisabilityUniquenessOfIndividualUpdate(individualUpdate);
        checkSkillUniquenessOfIndividualUpdate(individualUpdate);
        checkLanguageUniquenessOfIndividualUpdate(individualUpdate);
    }

    public static void checkForNonPatchableAttributesInIndividualUpdate(
            IndividualUpdate individualUpdate) throws OrbitantException {

        List<String> nonPatchableAttributes = new ArrayList<>();

        if (individualUpdate.getBaseType() != null) {
            nonPatchableAttributes.add("@baseType");
        }
        if (individualUpdate.getType() != null) {
            nonPatchableAttributes.add("@type");
        }
        if (individualUpdate.getSchemaLocation() != null) {
            nonPatchableAttributes.add("@schemaLocation");
        }
        if (!CollectionUtils.isEmpty(nonPatchableAttributes)) {
            throw ExceptionFactory.BadRequest.throwOtherBadRequestException("Non patchable attributes in the request:" + String.join(",", nonPatchableAttributes));
        }
    }

    private static void checkSkillUniquenessOfIndividualCreate(IndividualCreate individualCreate) throws OrbitantException {
        if (!CollectionUtils.isEmpty(individualCreate.getSkill())) {
            checkSkillUniqueness(individualCreate.getSkill());
        }
    }

    private static void checkSkillUniquenessOfIndividualUpdate(IndividualUpdate individualUpdate) throws OrbitantException {
        if (!CollectionUtils.isEmpty(individualUpdate.getSkill())) {
            checkSkillUniqueness(individualUpdate.getSkill());
        }
    }

    private static void checkDisabilityUniquenessOfIndividualCreate(IndividualCreate individualCreate) throws OrbitantException {
        if (!CollectionUtils.isEmpty(individualCreate.getDisability())) {
            checkDisabilityUniqueness(individualCreate.getDisability());
        }
    }

    private static void checkDisabilityUniquenessOfIndividualUpdate(IndividualUpdate individualUpdate) throws OrbitantException {
        if (!CollectionUtils.isEmpty(individualUpdate.getDisability())) {
            checkDisabilityUniqueness(individualUpdate.getDisability());
        }
    }

    private static void checkLanguageUniquenessOfIndividualUpdate(IndividualUpdate individualUpdate) throws OrbitantException {
        if (!CollectionUtils.isEmpty(individualUpdate.getLanguageAbility())) {
            checkLanguageUniqueness(individualUpdate.getLanguageAbility());
        }
    }

    private static void checkLanguageUniquenessOfIndividualCreate(IndividualCreate individualCreate) throws OrbitantException {
        if (!CollectionUtils.isEmpty(individualCreate.getLanguageAbility())) {
            checkLanguageUniqueness(individualCreate.getLanguageAbility());
        }
    }

    private static void checkLanguageUniqueness(List<LanguageAbility> languageAbilities) throws OrbitantException {
        Map<String, Integer> controlMap = new HashMap<>();
        for (LanguageAbility languageAbility : languageAbilities) {
            if (controlMap.containsKey(languageAbility.getLanguageCode())) {
                throw ExceptionFactory.BadRequest.throwOtherBadRequestException("Duplicate language code " + languageAbility.getLanguageCode());
            }
            controlMap.put(languageAbility.getLanguageCode(), 1);
        }
    }

    private static void checkDisabilityUniqueness(List<Disability> disabilities) throws OrbitantException {
        Map<String, Integer> controlMap = new HashMap<>();
        for (Disability disability : disabilities) {
            if (controlMap.containsKey(disability.getDisabilityCode())) {
                throw ExceptionFactory.BadRequest.throwOtherBadRequestException("Duplicate disability code " + disability.getDisabilityCode());
            }
            controlMap.put(disability.getDisabilityCode(), 1);
        }
    }

    private static void checkSkillUniqueness(List<Skill> skills) throws OrbitantException {
        Map<String, Integer> controlMap = new HashMap<>();
        for (Skill skill : skills) {
            if (controlMap.containsKey(skill.getSkillCode())) {
                throw ExceptionFactory.BadRequest.throwOtherBadRequestException("Duplicate skill code " + skill.getSkillCode());
            }
            controlMap.put(skill.getSkillCode(), 1);
        }
    }


    public static void checkForNonPatchableAttributesInOrganizationUpdate(
            OrganizationUpdate organizationUpdate) throws OrbitantException {

        List<String> nonPatchableAttributes = new ArrayList<>();

        if (organizationUpdate.getBaseType() != null) {
            nonPatchableAttributes.add("@baseType");
        }
        if (organizationUpdate.getType() != null) {
            nonPatchableAttributes.add("@type");
        }
        if (organizationUpdate.getSchemaLocation() != null) {
            nonPatchableAttributes.add("@schemaLocation");
        }
        if (!CollectionUtils.isEmpty(nonPatchableAttributes)) {
            throw ExceptionFactory.BadRequest.throwOtherBadRequestException("Non patchable attributes in the request:" + String.join(",", nonPatchableAttributes));
        }
    }

    private static void checkForDuplicateRelatedParty(String requestPayload)
            throws OrbitantException {
        try {
            List<String> relatedPartyIdList = JsonPath.read(requestPayload, "$.relatedParty[*].id");
            if (relatedPartyIdList.stream().distinct().count() != relatedPartyIdList.size()) {
                throw ExceptionFactory.BadRequest.throwOtherBadRequestException("There is a same relatedParty id value in the request.");
            }
        } catch (PathNotFoundException e) {
            log.warn("No relatedParty at JSON path");
        }
    }

    public static void checkValidIdentification(Individual individual)
            throws OrbitantException {
        Set<HashMap<String, String>> allFields = new HashSet<>();
        if (!CollectionUtils.isEmpty(individual.getIndividualIdentification())) {
            Set<String> ignoredFields = new HashSet<>();
            for (IndividualIdentification individualIdentification : individual.getIndividualIdentification()) {
                HashMap<String, String> fields = new HashMap<>();

                fields.put("identificationId", individualIdentification.getIdentificationId());
                fields.put("identificationType", individualIdentification.getIdentificationType());

                checkIssuingAuthority(individualIdentification, "issuingAuthority", ignoredFields, fields);
                checkIssuingDate(individualIdentification, "issuingDate", ignoredFields, fields);
                checkStartAndEndDate(individualIdentification, "startDateTime", "endDateTime", ignoredFields, fields);
                checkDocumentNumber(individualIdentification, "documentNumber", ignoredFields, fields);

                findIgnoredFields(ignoredFields, allFields, fields);

                if (allFields.contains(fields)) {
                    throw ExceptionFactory.BadRequest.throwOtherBadRequestException("There is a duplicate identification data in the request.");
                } else {
                    allFields.add(fields);
                }
            }
        }
    }

    private static void checkIssuingAuthority(IndividualIdentification individualIdentification, String issuingAuthority,
                                              Set<String> ignoredFields, HashMap<String, String> fields) {
        if (Strings.isNullOrEmpty(individualIdentification.getIssuingAuthority())) {
            ignoredFields.add(issuingAuthority);
        } else if (!ignoredFields.contains(issuingAuthority)) {
            fields.put(issuingAuthority, individualIdentification.getIssuingAuthority());
        }
    }

    private static void checkIssuingDate(IndividualIdentification individualIdentification, String issuingDate,
                                         Set<String> ignoredFields, HashMap<String, String> fields) {
        if (individualIdentification.getIssuingDate() == null) {
            ignoredFields.add(issuingDate);
        } else if (!ignoredFields.contains(issuingDate)) {
            fields.put(issuingDate, individualIdentification.getIssuingDate().toString());
        }
    }

    private static void checkStartAndEndDate(IndividualIdentification individualIdentification, String startDateTime, String endDateTime,
                                             Set<String> ignoredFields, HashMap<String, String> fields) {
        if (individualIdentification.getValidFor() == null) {
            ignoredFields.add(startDateTime);
            ignoredFields.add(endDateTime);
        } else {
            if (individualIdentification.getValidFor().getStartDateTime() == null) {
                ignoredFields.add(startDateTime);
            } else if (!ignoredFields.contains(startDateTime)) {
                fields.put(startDateTime, individualIdentification.getValidFor().getStartDateTime().toString());
            }
            if (individualIdentification.getValidFor().getEndDateTime() == null) {
                ignoredFields.add(endDateTime);
            } else if (!ignoredFields.contains(endDateTime)) {
                fields.put(endDateTime, individualIdentification.getValidFor().getEndDateTime().toString());
            }
        }
    }

    private static void checkDocumentNumber(IndividualIdentification individualIdentification, String documentNumber,
                                            Set<String> ignoredFields, HashMap<String, String> fields) {
        if (Strings.isNullOrEmpty(individualIdentification.getDocumentNumber())) {
            ignoredFields.add(documentNumber);
        } else if (!ignoredFields.contains(documentNumber)) {
            fields.put(documentNumber, individualIdentification.getDocumentNumber());
        }
    }

    private static void findIgnoredFields(Set<String> ignoredFields, Set<HashMap<String, String>> allFields, HashMap<String, String> fields) {
        if (!CollectionUtils.isEmpty(ignoredFields)) {
            Set<HashMap<String, String>> refreshFields = new HashSet<>();
            for (HashMap<String, String> field : allFields) {
                for (String ignoredField : ignoredFields) {
                    if (!CollectionUtils.isEmpty(field) && (fields.size() == allFields.size())) {
                        field.remove(ignoredField);
                    }
                }
                refreshFields.add(field);
            }
            allFields.clear();
            allFields.addAll(refreshFields);
        }
    }

    private static void checkLogicalDate(String requestPayload) throws OrbitantException {
        JSONObject jsonObject = new JSONObject(requestPayload);
        String birth;
        OffsetDateTime birthDate = null;
        String death;
        OffsetDateTime deathDate = null;
        List<LinkedHashMap<String, String>> validList = JsonPath.read(requestPayload, "$..validFor");
        LinkedHashMap<String, String> existence = null;

        if (jsonObject.has("birthDate")) {
            birth = JsonPath.read(requestPayload, "$.birthDate");
            birthDate = OffsetDateTime.parse(birth);
        } else {
            log.warn("No birthDate at JSON path.");
        }

        if (jsonObject.has("deathDate")) {
            death = JsonPath.read(requestPayload, "$.deathDate");
            deathDate = OffsetDateTime.parse(death);
        } else {
            log.warn("No deathDate at JSON path.");
        }

        if (jsonObject.has("existsDuring")) {
            existence = JsonPath.read(requestPayload, "$.existsDuring");
        } else {
            log.warn("No existsDuring at JSON path.");
        }

        // check birth-death
        if (deathDate != null && birthDate == null) {
            throw ExceptionFactory.BadRequest.throwOtherBadRequestException("It is now allowed to add death date without birth date.");
        }
        if (deathDate != null && deathDate.isBefore(birthDate)) {
            throw ExceptionFactory.BadRequest.throwOtherBadRequestException("Death date can not be before than birth date.");
        }

        // check start-end
        checkStartAndEnd(validList, existence);
    }

    private static void checkStartAndEnd(List<LinkedHashMap<String, String>> validList, LinkedHashMap<String, String> existence) throws OrbitantException {
        if (CollectionUtils.isEmpty(validList) && !CollectionUtils.isEmpty(existence)) {
            validList = Collections.singletonList(existence);
        } else if (!CollectionUtils.isEmpty(existence)) {
            validList.add(existence);
        }

        for (LinkedHashMap<String, String> valid : validList) {
            String start = valid.get("startDateTime");
            String end = valid.get("endDateTime");
            OffsetDateTime startDate = null;
            OffsetDateTime endDate = null;
            if (!Strings.isNullOrEmpty(start)) {
                startDate = OffsetDateTime.parse(start);
            }
            if (!Strings.isNullOrEmpty(end)) {
                endDate = OffsetDateTime.parse(end);
            }
            if (endDate != null && startDate == null) {
                throw ExceptionFactory.BadRequest.throwOtherBadRequestException("There is an empty start date with filled end date.");
            }
            if (endDate != null && endDate.isBefore(startDate)) {
                throw ExceptionFactory.BadRequest.throwOtherBadRequestException("There is an end date which is before than start date.");
            }
        }
    }
}
