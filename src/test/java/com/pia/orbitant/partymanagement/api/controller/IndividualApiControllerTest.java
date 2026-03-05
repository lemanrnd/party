package com.pia.orbitant.partymanagement.api.controller;

import com.pia.orbitant.partymanagement.AbstractTestBase;
import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.api.request.IndividualUpdate;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.entity.*;
import com.pia.orbitant.partymanagement.databuilder.request.IndividualCreateData;
import com.pia.orbitant.partymanagement.databuilder.request.IndividualUpdateData;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.RelatedParty;
import com.pia.orbitant.partymanagement.entity.individual.*;
import com.pia.orbitant.partymanagement.repository.IndividualRepository;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil.generateOffsetDateTime;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.ResultMatcher.matchAll;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class IndividualApiControllerTest extends AbstractTestBase {

    @Autowired
    private IndividualRepository individualRepository;

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
        individualRepository.deleteAll();
    }

    @Test
    void givenValidIndividualUrl_whenGetIndividual_thenGetIndividualSuccessfully()
            throws Exception {
        //given
        Individual individual = IndividualData.builder().build();
        individual = individualRepository.save(individual);
        // when
        mvc.perform(
                        get(TestDataUtil.GET_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$..id").isNotEmpty(),
                                jsonPath("$..href").isNotEmpty(),
                                jsonPath("$..givenName", contains(individual.getGivenName())),
                                jsonPath("$..createdBy", contains(individual.getCreatedBy())),
                                jsonPath("$..createdBy", contains("PartyManagement")),
                                jsonPath("$..@type").isNotEmpty(),
                                jsonPath("$..@type", hasItem(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$..@baseType").isNotEmpty(),
                                jsonPath("$..@baseType", hasItem(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$..@schemaLocation").isNotEmpty(),
                                jsonPath("$..@schemaLocation", hasItem(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenInvalidIndividualIdentification_whenPostIndividual_thenPostIndividualFailed()
            throws Exception {

        //given
        IndividualCreate individualCreate = IndividualCreateData.validBuilder().individualIdentification(IndividualIdentificationData.builderAsListFilledWithInvalidData()).build();

        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);
        // when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                content().string(containsString("There is a duplicate identification data in the request."))
                        ));
    }

    @Test
    void givenValidIndividualIdentification_whenPostIndividual_thenPostIndividualSuccessfully()
            throws Exception {

        //given
        IndividualCreate individualCreate = IndividualCreateData.validBuilder().individualIdentification(IndividualIdentificationData.builderAsListFilledWithValidData()).build();

        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);
        // when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.givenName", is("John")),
                                jsonPath("$.familyName", is("Create")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))));
    }

    @Test
    void givenValidIndividualWithRelatedPlaceRef_whenPostIndividual_thenCreateIndividualSuccessfully()
            throws Exception {
        // given
        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .givenName("TestIndividualGivenName")
                .familyName("TestIndividualFamilyName")
                .contactMedium(ContactMediumData.builderAsListFilledWithRandomData()
                        .characteristic(MediumCharacteristicData.builder()
                                .place(RelatedPlaceRefData.builderAsListFilledWithRandomData()
                                        .id("1001")
                                        .name("TestPlaceName")
                                        .href("https://serverRoot/tmf-api/geoAdrressManagement/v4/address/12")
                                        .referredType("TestPlaceReferredType")
                                        .role("TestPlaceRole")
                                        .build())
                                .build())
                        .build())
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);
        // when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.givenName", is("TestIndividualGivenName")),
                                jsonPath("$.familyName", is("TestIndividualFamilyName")),
                                jsonPath("$.contactMedium[0].characteristic.place[0].id").isNotEmpty(),
                                jsonPath("$.contactMedium[0].characteristic.place[0].id", is("1001")),
                                jsonPath("$.contactMedium[0].characteristic.place[0].name").isNotEmpty(),
                                jsonPath("$.contactMedium[0].characteristic.place[0].name", is("TestPlaceName")),
                                jsonPath("$.contactMedium[0].characteristic.place[0].href").isNotEmpty(),
                                jsonPath("$.contactMedium[0].characteristic.place[0].href", is("https://serverRoot/tmf-api/geoAdrressManagement/v4/address/12")),
                                jsonPath("$.contactMedium[0].characteristic.place[0].role").isNotEmpty(),
                                jsonPath("$.contactMedium[0].characteristic.place[0].role", is("TestPlaceRole")),
                                jsonPath("$.contactMedium[0].characteristic.place[0].@referredType").isNotEmpty(),
                                jsonPath("$.contactMedium[0].characteristic.place[0].@referredType", is("TestPlaceReferredType")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidIfMatchHeader_whenPatchIndividual_thenApproveUpdate() throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .givenName("TestName")
                .familyName("TestFamilyName")
                .build();
        individual = individualRepository.save(individual);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestName")
                .familyName(individual.getFamilyName())
                .build();
        String update = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(update))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.id", is(individual.getId())),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.givenName", is(individualUpdate.getGivenName())),
                                jsonPath("$.familyName", is(individualUpdate.getFamilyName())),
                                jsonPath("$.updatedDate").isNotEmpty(),
                                jsonPath("$.updatedBy").isNotEmpty(),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenWrongIfMatchHeader_whenPatchIndividual_thenRejectUpdate() throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .givenName("TestName")
                .familyName("TestFamilyName")
                .build();
        individual = individualRepository.save(individual);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestName")
                .familyName(individual.getFamilyName())
                .build();
        String update = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision() + 100)
                                .content(update))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_PRECONDITION_FAILED)
                        ));
    }

    @Test
    void givenNonExistIfMatchHeader_whenPatchIndividual_thenRejectUpdate() throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .givenName("TestName")
                .familyName("TestFamilyName")
                .build();
        individual = individualRepository.save(individual);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestName")
                .familyName(individual.getFamilyName())
                .build();
        String update = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .content(update))
                //then
                .andExpect(
                        matchAll(
                                status().is(org.springframework.http.HttpStatus.PRECONDITION_REQUIRED.value()),
                                status().is4xxClientError(),
                                content().string(containsString("400.428")),
                                content().string(containsString("Resubmit the request with valid/supported If-Match header"))
                        ));
    }

    @Test
    void givenValidIfMatchHeaderWithJsonpatch_whenPatchIndividual_thenApproveUpdate() throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .givenName("TestName")
                .familyName("TestFamilyName")
                .build();
        individual = individualRepository.save(individual);

        String update = "{\n" +
                "    \"op\":\"replace\",\n" +
                "    \"path\":\"/givenName\",\n" +
                "    \"value\":\"newName\"\n" +
                "}";

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(update))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.id", is(individual.getId())),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.givenName", not(is(individual.getGivenName()))),
                                jsonPath("$.familyName", is(individual.getFamilyName())),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenWrongIfMatchHeaderWithJsonpatch_whenPatchIndividual_thenRejectUpdate() throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .givenName("TestName")
                .familyName("TestFamilyName")
                .build();
        individual = individualRepository.save(individual);

        String update = "{\n" +
                "    \"op\":\"replace\",\n" +
                "    \"path\":\"/givenName\",\n" +
                "    \"value\":\"newName\"\n" +
                "}";

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision() + 100)
                                .content(update))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_PRECONDITION_FAILED)
                        ));
    }

    @Test
    void givenNonExistIfMatchHeaderWithJsonpatch_whenPatchIndividual_thenRejectUpdate() throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .givenName("TestName")
                .familyName("TestFamilyName")
                .build();
        individual = individualRepository.save(individual);

        String update = "{\n" +
                "    \"op\":\"replace\",\n" +
                "    \"path\":\"/givenName\",\n" +
                "    \"value\":\"newName\"\n" +
                "}";

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_PATCH_CONTENT_TYPE_HEADER)
                                .content(update))
                //then
                .andExpect(
                        matchAll(
                                status().is(org.springframework.http.HttpStatus.PRECONDITION_REQUIRED.value()),
                                status().is4xxClientError(),
                                content().string(containsString("400.428")),
                                content().string(containsString("Resubmit the request with valid/supported If-Match header"))
                        ));
    }

    @Test
    void givenValidIfMatchHeader_whenDeleteIndividual_thenApproveDelete() throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .givenName("TestName")
                .familyName("TestFamilyName")
                .build();
        individual = individualRepository.save(individual);

        //when
        mvc.perform(
                        delete(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("If-Match", individual.getRevision()))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_NO_CONTENT),
                                status().is2xxSuccessful()
                        ));
    }

    @Test
    void givenWrongIfMatchHeader_whenDeleteIndividual_thenRejectDelete() throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .givenName("TestName")
                .familyName("TestFamilyName")
                .build();
        individual = individualRepository.save(individual);

        //when
        mvc.perform(
                        delete(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("If-Match", individual.getRevision() + 100))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_PRECONDITION_FAILED)
                        ));
    }

    @Test
    void givenNonExistIfMatchHeader_whenDeleteIndividual_thenRejectDelete() throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .givenName("TestName")
                .familyName("TestFamilyName")
                .build();
        individual = individualRepository.save(individual);

        //when
        mvc.perform(
                        delete(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER))
                //then
                .andExpect(
                        matchAll(
                                status().is(org.springframework.http.HttpStatus.PRECONDITION_REQUIRED.value()),
                                status().is4xxClientError(),
                                content().string(containsString("400.428")),
                                content().string(containsString("Resubmit the request with valid/supported If-Match header"))
                        ));
    }

    @Test
    void givenValidMarketSegment_whenPostIndividual_thenPostIndividualSuccessfully()
            throws Exception {

        //given
        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .familyName("TestFamilyName")
                .givenName("TestGivenName")
                .marketSegment(MarketSegmentRefData.builderAsListFilledWithRandomData().build())
                .build();

        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);
        // when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.givenName", is("TestGivenName")),
                                jsonPath("$.familyName", is("TestFamilyName")),
                                jsonPath("$.marketSegment[0].id").isNotEmpty(),
                                jsonPath("$.marketSegment[0].href").isNotEmpty(),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))));
    }

    @Test
    void givenValidIndividualFullPayload_whenPostIndividual_thenCreateIndividualSuccessfully()
            throws Exception {
        // given
        IndividualCreate individualCreate =
                IndividualCreateData.validBuilder()
                        .attachment(AttachmentRefOrValueData.builderAsListFilledWithRandomData().build())
                        .contactMedium(ContactMediumData.builderAsListFilledWithRandomData().build())
                        .creditRating(PartyCreditProfileData.builderAsListFilledWithRandomData().build())
                        .disability(DisabilityData.builderAsListFilledWithRandomData().build())
                        .externalReference(ExternalReferenceData.builderAsListFilledWithRandomData().build())
                        .individualIdentification(IndividualIdentificationData.builderAsListFilledWithRandomData().build())
                        .languageAbility(LanguageAbilityData.builderAsListFilledWithRandomData().build())
                        .otherName(IndividualOtherNameData.builderAsListFilledWithRandomData().build())
                        .partyCharacteristic(CharacteristicData.builderAsListFilledWithRandomData().build())
                        .relatedParty(RelatedPartyData.builderAsListFilledWithRandomData().build())
                        .skill(SkillData.builderAsListFilledWithRandomData().build())
                        .taxExemptionCertificate(TaxExemptionCertificateData.builderAsListFilledWithRandomData().build())
                        .marketSegment(MarketSegmentRefData.builderAsListFilledWithRandomData().build())
                        .familyName("TestFamilyName")
                        .givenName("TestGivenName")
                        .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(individualCreate, individualCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);
        // when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName")),
                                jsonPath("$.givenName", is("TestGivenName")),
                                jsonPath("$.attachment[0].id").isNotEmpty(),
                                jsonPath("$.contactMedium[0].mediumType").isNotEmpty(),
                                jsonPath("$.creditRating[0].creditAgencyName").isNotEmpty(),
                                jsonPath("$.disability[0].disabilityCode").isNotEmpty(),
                                jsonPath("$.externalReference[0].id").isNotEmpty(),
                                jsonPath("$.individualIdentification[0].identificationId").isNotEmpty(),
                                jsonPath("$.languageAbility[0].languageCode").isNotEmpty(),
                                jsonPath("$.partyCharacteristic[0].name").isNotEmpty(),
                                jsonPath("$.relatedParty[0].id").isNotEmpty(),
                                jsonPath("$.skill[0].skillCode").isNotEmpty(),
                                jsonPath("$.taxExemptionCertificate[0].id").isNotEmpty(),
                                jsonPath("$.marketSegment[0].id").isNotEmpty(),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidIndividualMergePatchPayload_whenPatchIndividual_thenUpdateIndividualSuccessfully()
            throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .status("INITIALIZED").build();
        individual = individualRepository.save(individual);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .familyName("TestFamilyName2")
                .givenName("TestGivenName2")
                .status("VALIDATED").build();

        String requestBody = TestDataUtil.prepareRequestBody(individualUpdate);

        // when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName2")),
                                jsonPath("$.givenName", is("TestGivenName2")),
                                jsonPath("$.status", is("VALIDATED")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidGetRequest_whenGetIndividualList_thenGetIndividualListPartialSuccessfully() throws Exception {

        //given
        for (int i = 0; i < 100; i++) {
            Individual individual = IndividualData.builder()
                    .id(String.valueOf(i + 1000))
                    .familyName("TestFamilyName" + i)
                    .givenName("TestGivenName" + i).build();
            individualRepository.save(individual);
        }

        int offset = 0;
        int limit = 25;

        //when
        mvc.perform(
                        get(TestDataUtil.GET_INDIVIDUAL_PATH + "?offset=" + offset + "&limit=" + limit)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_PARTIAL_CONTENT),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$..@type").isNotEmpty(),
                                jsonPath("$..@type", hasItem(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$..@baseType").isNotEmpty(),
                                jsonPath("$..@baseType", hasItem(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$..@schemaLocation").isNotEmpty(),
                                jsonPath("$..@schemaLocation", hasItem(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidGetRequest_whenGetIndividualList_thenGetIndividualListSuccessfully() throws Exception {

        //given
        for (int i = 0; i < 25; i++) {
            Individual individual = IndividualData.builder()
                    .id(String.valueOf(i + 1000))
                    .familyName("TestFamilyName" + i)
                    .givenName("TestGivenName" + i).build();
            individualRepository.save(individual);
        }

        int offset = 0;
        int limit = 100;

        //when
        mvc.perform(
                        get(TestDataUtil.GET_INDIVIDUAL_PATH + "?offset=" + offset + "&limit=" + limit)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$..@type").isNotEmpty(),
                                jsonPath("$..@type", hasItem(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$..@baseType").isNotEmpty(),
                                jsonPath("$..@baseType", hasItem(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$..@schemaLocation").isNotEmpty(),
                                jsonPath("$..@schemaLocation", hasItem(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidGetRequest_whenGetIndividualList_thenGetIndividualEmptyListSuccessfully() throws Exception {

        //given
        int offset = 0;
        int limit = 100;

        //when
        mvc.perform(
                        get(TestDataUtil.GET_INDIVIDUAL_PATH + "?offset=" + offset + "&limit=" + limit)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type")
                        ));
    }

    @Test
    void givenValidGetRequest_whenGetIndividualList_thenGetIndividualListWithLinkHeadersSuccessfully() throws Exception {

        //this test related to testing isPrevious and isFirst link headers

        //given
        for (int i = 0; i < 100; i++) {
            Individual individual = IndividualData.builder()
                    .id(String.valueOf(i + 1000))
                    .familyName("TestFamilyName" + i)
                    .givenName("TestGivenName" + i).build();
            individualRepository.save(individual);
        }

        int offset = 50;
        int limit = 25;

        //when
        mvc.perform(
                        get(TestDataUtil.GET_INDIVIDUAL_PATH + "?offset=" + offset + "&limit=" + limit)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_PARTIAL_CONTENT),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$..@type").isNotEmpty(),
                                jsonPath("$..@type", hasItem(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$..@baseType").isNotEmpty(),
                                jsonPath("$..@baseType", hasItem(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$..@schemaLocation").isNotEmpty(),
                                jsonPath("$..@schemaLocation", hasItem(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenInvalidMergePayloadWithNonPatchable_whenPatchIndividual_thenRejectUpdate() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName")
                .givenName("TestGivenName").build();
        individualRepository.save(individual);

        String requestBody = "{\"@baseType\":\"baseType1\"" +
                ", \"@type\":\"type1\"" +
                ", \"@schemaLocation\":\"schemaLocation1\" }";

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Non patchable attributes in the request:@baseType,@type,@schemaLocation"))
                        ));
    }

    @Test
    void givenValidMergePatchPayloadWithDuplicateSkill_whenPatchIndividual_thenRejectUpdate() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .build();
        individualRepository.save(individual);

        List<Skill> skillList = new ArrayList<>();
        Skill skill1 = SkillData.builder().skillCode("SK1").skillName("Skill1").build();
        Skill skill2 = SkillData.builder().skillCode("SK1").skillName("Skill2").build();
        skillList.add(skill1);
        skillList.add(skill2);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestGivenName2")
                .familyName("TestFamilyName2")
                .skill(skillList)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Duplicate skill code"))
                        ));
    }

    @Test
    void givenValidIndividual_whenPatchIndividualWithSkills_thenUpdateMustReturnSuccessfully() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .build();
        individualRepository.save(individual);

        List<Skill> skillList = new ArrayList<>();
        Skill skill1 = SkillData.builder().skillCode("SK1").skillName("Skill1").build();
        Skill skill2 = SkillData.builder().skillCode("SK2").skillName("Skill2").build();
        skillList.add(skill1);
        skillList.add(skill2);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestGivenName2")
                .familyName("TestFamilyName2")
                .skill(skillList)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName2")),
                                jsonPath("$.givenName", is("TestGivenName2")),
                                jsonPath("$.skill[0].skillCode").isNotEmpty(),
                                jsonPath("$.skill[1].skillCode").isNotEmpty(),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidMergePatchPayloadWithDuplicateDisability_whenPatchIndividual_thenRejectUpdate() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .build();
        individualRepository.save(individual);

        List<Disability> disabilityList = new ArrayList<>();
        Disability disability1 = DisabilityData.builder().disabilityCode("DB1").disabilityName("Disability1").build();
        Disability disability2 = DisabilityData.builder().disabilityCode("DB1").disabilityName("Disability2").build();
        disabilityList.add(disability1);
        disabilityList.add(disability2);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestGivenName2")
                .familyName("TestFamilyName2")
                .disability(disabilityList)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Duplicate disability code"))
                        ));
    }

    @Test
    void givenValidMergePatchPayloadWithDisability_whenPatchIndividual_thenUpdateSuccessfully() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .build();
        individualRepository.save(individual);

        List<Disability> disabilityList = new ArrayList<>();
        Disability disability1 = DisabilityData.builder().disabilityCode("DB1").disabilityName("Disability1").build();
        Disability disability2 = DisabilityData.builder().disabilityCode("DB2").disabilityName("Disability2").build();
        disabilityList.add(disability1);
        disabilityList.add(disability2);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestGivenName2")
                .familyName("TestFamilyName2")
                .disability(disabilityList)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName2")),
                                jsonPath("$.givenName", is("TestGivenName2")),
                                jsonPath("$.disability[0].disabilityCode").isNotEmpty(),
                                jsonPath("$.disability[1].disabilityCode").isNotEmpty(),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidIndividual_whenUpdateWithDuplicateLanguageAbility_thenUpdateMustReturnWithRejection() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .build();
        individualRepository.save(individual);

        List<LanguageAbility> languageAbilityList = new ArrayList<>();
        LanguageAbility languageAbility1 = LanguageAbilityData.builder().languageCode("LNG1").languageName("Language1").build();
        LanguageAbility languageAbility2 = LanguageAbilityData.builder().languageCode("LNG1").languageName("Language2").build();
        languageAbilityList.add(languageAbility1);
        languageAbilityList.add(languageAbility2);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestGivenName2")
                .familyName("TestFamilyName2")
                .languageAbility(languageAbilityList)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Duplicate language code"))
                        ));
    }

    @Test
    void givenValidMergePatchPayloadWithLanguageAbility_whenPatchIndividual_thenUpdateSuccessfully() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .build();
        individualRepository.save(individual);

        List<LanguageAbility> languageAbilityList = new ArrayList<>();
        LanguageAbility languageAbility1 = LanguageAbilityData.builder().languageCode("LNG1").languageName("Language1").build();
        LanguageAbility languageAbility2 = LanguageAbilityData.builder().languageCode("LNG2").languageName("Language2").build();
        languageAbilityList.add(languageAbility1);
        languageAbilityList.add(languageAbility2);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestGivenName2")
                .familyName("TestFamilyName2")
                .languageAbility(languageAbilityList)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName2")),
                                jsonPath("$.givenName", is("TestGivenName2")),
                                jsonPath("$.languageAbility[0].languageCode").isNotEmpty(),
                                jsonPath("$.languageAbility[1].languageCode").isNotEmpty(),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidMergePatchPayloadWithDuplicateRelatedParty_whenPatchIndividual_thenRejectUpdate() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .build();
        individualRepository.save(individual);

        List<RelatedParty> relatedPartyList = new ArrayList<>();
        RelatedParty relatedParty1 = RelatedPartyData.builder().id("1002").role("RelatedPartyRole1").build();
        RelatedParty relatedParty2 = RelatedPartyData.builder().id("1002").role("RelatedPartyRole2").build();
        relatedPartyList.add(relatedParty1);
        relatedPartyList.add(relatedParty2);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestGivenName2")
                .familyName("TestFamilyName2")
                .relatedParty(relatedPartyList)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("There is a same relatedParty id value in the request."))
                        ));
    }

    @Test
    void givenValidMergePatchPayloadWithRelatedParty_whenPatchIndividual_thenUpdateSuccessfully() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .build();
        individualRepository.save(individual);

        List<RelatedParty> relatedPartyList = new ArrayList<>();
        RelatedParty relatedParty1 = RelatedPartyData.builder().id("1002").role("RelatedPartyRole1").build();
        RelatedParty relatedParty2 = RelatedPartyData.builder().id("1003").role("RelatedPartyRole2").build();
        relatedPartyList.add(relatedParty1);
        relatedPartyList.add(relatedParty2);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestGivenName2")
                .familyName("TestFamilyName2")
                .relatedParty(relatedPartyList)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName2")),
                                jsonPath("$.givenName", is("TestGivenName2")),
                                jsonPath("$.relatedParty[0].id").isNotEmpty(),
                                jsonPath("$.relatedParty[1].id").isNotEmpty(),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidMergePatchPayloadWithIdentification_whenPatchIndividual_thenUpdateSuccessfully() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .individualIdentification(IndividualIdentificationData.builderAsListFilledWithValidData())
                .build();
        individualRepository.save(individual);

        TimePeriod tp1 = new TimePeriod();
        tp1.setStartDateTime(generateOffsetDateTime());
        tp1.setEndDateTime(generateOffsetDateTime().plusDays(10L));

        TimePeriod tp2 = new TimePeriod();
        tp2.setStartDateTime(null);
        tp2.setEndDateTime(null);

        TimePeriod tp3 = new TimePeriod();
        tp3.setStartDateTime(generateOffsetDateTime());
        tp3.setEndDateTime(generateOffsetDateTime().plusDays(20L));

        List<IndividualIdentification> individualIdentificationList = new ArrayList<>();
        IndividualIdentification individualIdentification1 = IndividualIdentificationData.builder()
                .identificationId("1001")
                .identificationType("type1")
                .issuingAuthority("authority1")
                .issuingDate(generateOffsetDateTime())
                .validFor(tp1)
                .documentNumber("doc1").build();
        IndividualIdentification individualIdentification2 = IndividualIdentificationData.builder()
                .identificationId("1002")
                .identificationType("type2")
                .validFor(tp2).build();
        IndividualIdentification individualIdentification3 = IndividualIdentificationData.builder()
                .identificationId("1003")
                .identificationType("type3")
                .issuingAuthority("authority2")
                .issuingDate(generateOffsetDateTime().plusDays(10L))
                .validFor(tp3)
                .documentNumber("doc2").build();
        individualIdentificationList.add(individualIdentification1);
        individualIdentificationList.add(individualIdentification2);
        individualIdentificationList.add(individualIdentification3);

        IndividualUpdate individualUpdate = IndividualUpdateData.builder()
                .givenName("TestGivenName2")
                .familyName("TestFamilyName2")
                .individualIdentification(individualIdentificationList)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName2")),
                                jsonPath("$.givenName", is("TestGivenName2")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidCreatePayloadWithDeathDateBeforeBirthDate_whenPostIndividual_thenRejectCreate() throws Exception {

        //given
        OffsetDateTime birthDate = generateOffsetDateTime();
        OffsetDateTime deathDate = generateOffsetDateTime().minusDays(10);

        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .givenName("TestGivenName1")
                .familyName("TestFamilyName1")
                .birthDate(birthDate)
                .deathDate(deathDate)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        //when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Death date can not be before than birth date."))
                        ));
    }

    @Test
    void givenValidCreatePayloadWithValidBirthAndDeathDay_whenPostIndividual_thenCreateSuccessfully() throws Exception {

        //given
        OffsetDateTime birthDate = generateOffsetDateTime();
        OffsetDateTime deathDate = generateOffsetDateTime().plusYears(80L);

        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .givenName("TestGivenName1")
                .familyName("TestFamilyName1")
                .birthDate(birthDate)
                .deathDate(deathDate)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        //when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName1")),
                                jsonPath("$.givenName", is("TestGivenName1")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidCreatePayloadWithNullBirthAndDeathDay_whenPostIndividual_thenCreateSuccessfully() throws Exception {

        //given
        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .givenName("TestGivenName1")
                .familyName("TestFamilyName1")
                .birthDate(null)
                .deathDate(null)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        //when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName1")),
                                jsonPath("$.givenName", is("TestGivenName1")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidCreatePayloadWithDeathDateWithoutBirthDate_whenPostIndividual_thenRejectCreate() throws Exception {

        //given
        OffsetDateTime deathDate = generateOffsetDateTime();

        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .givenName("TestGivenName1")
                .familyName("TestFamilyName1")
                .birthDate(null)
                .deathDate(deathDate)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        //when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("It is now allowed to add death date without birth date."))
                        ));
    }

    @Test
    void givenValidCreatePayloadWithEndDateWithoutStartDate_whenPostIndividual_thenRejectCreate() throws Exception {

        //given
        TimePeriod tp = new TimePeriod();
        tp.setStartDateTime(null);
        tp.setEndDateTime(generateOffsetDateTime());

        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .givenName("TestGivenName1")
                .familyName("TestFamilyName1")
                .skill(SkillData.builderAsListFilledWithRandomData().validFor(tp).build())
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        //when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("There is an empty start date with filled end date."))
                        ));
    }

    @Test
    void givenValidCreatePayloadWithEndDateBeforeStartDate_whenPostIndividual_thenRejectCreate() throws Exception {

        //given
        TimePeriod tp = new TimePeriod();
        tp.setStartDateTime(generateOffsetDateTime());
        tp.setEndDateTime(generateOffsetDateTime().minusDays(10));

        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .givenName("TestGivenName1")
                .familyName("TestFamilyName1")
                .skill(SkillData.builderAsListFilledWithRandomData().validFor(tp).build())
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        //when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("There is an end date which is before than start date."))
                        ));
    }

    @Test
    void givenValidIndividual_whenGetIndividual_thenGetIndividualSuccessfully() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .build();
        individualRepository.save(individual);


        //when
        mvc.perform(
                        get(TestDataUtil.GET_INDIVIDUAL_PATH + "/" + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName1")),
                                jsonPath("$.givenName", is("TestGivenName1")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenDeletedValidIndividual_whenGetIndividual_thenGetIndividualFailed() throws Exception {

        //given
        Individual individual = IndividualData.builder()
                .id("1001")
                .familyName("TestFamilyName1")
                .givenName("TestGivenName1")
                .build();
        individualRepository.save(individual);

        individualRepository.deleteById("1001");


        //when
        mvc.perform(
                        get(TestDataUtil.GET_INDIVIDUAL_PATH + "/" + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_NOT_FOUND),
                                status().is4xxClientError()
                        ));
    }

    @Test
    void givenValidIndividualWithNullTypeAndNullBaseType_whenPostIndividual_thenCreateIndividualSuccessfully() throws Exception {

        //given

        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .baseType(null)
                .type(null)
                .familyName("TestFamilyName")
                .givenName("TestGivenName")
                .build();

        String requestPayload = TestDataUtil.prepareRequestBody(individualCreate);

        //when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestPayload))

                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.familyName", is("TestFamilyName")),
                                jsonPath("$.givenName", is("TestGivenName")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidJsonPatchPayload_whenPatchIndividual_thenUpdateSuccessfully() throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .givenName("TestGivenName1")
                .familyName("TestFamilyName1")
                .status("INITIALIZED")
                .build();
        individual = individualRepository.save(individual);

        String jsonPatchPayload = "[{\n" +
                "\t\"op\": \"replace\",\n" +
                "\t\"path\": \"/givenName\",\n" +
                "\t\"value\": \"TestGivenName2\"\n" +
                "}, {\n" +
                "\t\"op\": \"replace\",\n" +
                "\t\"path\": \"/familyName\",\n" +
                "\t\"value\": \"TestFamilyName2\"\n" +
                "}, {\n" +
                "\t\"op\": \"replace\",\n" +
                "\t\"path\": \"/status\",\n" +
                "\t\"value\": \"validated\"\n" +
                "}]";

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", individual.getRevision())
                                .content(jsonPatchPayload))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.id", is(individual.getId())),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.givenName", is("TestGivenName2")),
                                jsonPath("$.familyName", is("TestFamilyName2")),
                                jsonPath("$.status", is("validated")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidIndividualWithAttachment_whenPostIndividual_thenCreateIndividualSuccessfully()
            throws Exception {
        // given
        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .attachment(AttachmentRefOrValueData.builderAsListFilledWithRandomData()
                        .documentType("testDocumentType").build()).build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.attachment[0].documentType").isNotEmpty(),
                                jsonPath("$.attachment[0].documentType", is("testDocumentType")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidIndividualWithAttachment_whenGetIndividual_thenGetDocumentTypeSuccessfully()
            throws Exception {
        //given
        Individual individual = IndividualData.builder()
                .attachment(AttachmentRefOrValueData.builderAsListFilledWithRandomData()
                        .documentType("testDocumentType").build()).build();
        individual = individualRepository.save(individual);
        // when
        mvc.perform(
                        get(TestDataUtil.GET_INDIVIDUAL_PATH + "/" + individual.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                status().is2xxSuccessful(),
                                content().string(not(equalTo("error"))),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.attachment[0].documentType").isNotEmpty(),
                                jsonPath("$.attachment[0].documentType", is("testDocumentType")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidIndividualMinPayload_whenPostIndividualWithExistId_thenCreateIndividualFailed()
            throws Exception {
        // given
        Individual existIndividual = new Individual();
        existIndividual.setId("1234");
        existIndividual.setFamilyName("existFamilyName");
        existIndividual.setGivenName("existGivenName");
        individualRepository.save(existIndividual);

        IndividualCreate individualCreate =
                IndividualCreateData.validBuilder()
                        .id("1234")
                        .familyName("TestFamilyName")
                        .givenName("TestGivenName")
                        .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(individualCreate, individualCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);
        // when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CONFLICT),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                content().string(containsString("400.409"))
                        ));
    }

    @Test
    void givenValidIndividualIdentificationWithIssuingCountry_whenPostIndividual_thenPostIndividualSuccessfully()
            throws Exception {

        //given
        IndividualIdentification individualIdentification = new IndividualIdentification();
        individualIdentification.setIdentificationId("ID12345");
        individualIdentification.setIdentificationType("passport");
        individualIdentification.setIssuingCountry("USA");
        IndividualCreate individualCreate = IndividualCreateData.validBuilder().individualIdentification(Collections.singletonList(individualIdentification)).build();

        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);
        // when
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.givenName", is("John")),
                                jsonPath("$.familyName", is("Create")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.individualIdentification[0].issuingCountry").isNotEmpty(),
                                jsonPath("$.individualIdentification[0].issuingCountry",is("USA"))));
    }

}
