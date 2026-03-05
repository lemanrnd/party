package com.pia.orbitant.partymanagement.api.controller;

import com.pia.orbitant.partymanagement.AbstractTestBase;
import com.pia.orbitant.partymanagement.api.request.OrganizationCreate;
import com.pia.orbitant.partymanagement.api.request.OrganizationUpdate;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.entity.*;
import com.pia.orbitant.partymanagement.databuilder.request.OrganizationCreateData;
import com.pia.orbitant.partymanagement.databuilder.request.OrganizationUpdateData;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.RelatedParty;
import com.pia.orbitant.partymanagement.entity.organization.Organization;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationChildRelationship;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationRef;
import com.pia.orbitant.partymanagement.repository.OrganizationRepository;
import org.apache.http.HttpStatus;
import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;

import java.util.*;

import static com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil.generateOffsetDateTime;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.ResultMatcher.matchAll;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class OrganizationApiControllerTest extends AbstractTestBase {

    @Autowired
    private OrganizationRepository organizationRepository;

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
        organizationRepository.deleteAll();
    }

    @Test
    void givenValidOrganizationUrl_whenGetOrganization_thenGetOrganizatiOnSuccessfully()
            throws Exception {
        //given
        Organization organization = OrganizationData.builder().build();
        organization = organizationRepository.save(organization);
        // when
        mvc.perform(
                        get(TestDataUtil.GET_ORGANIZATION_PATH)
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
                                jsonPath("$..tradingName", contains(organization.getTradingName())),
                                jsonPath("$..createdDate").isNotEmpty(),
                                jsonPath("$..createdBy", contains("PartyManagement")),
                                jsonPath("$..@type").isNotEmpty(),
                                jsonPath("$..@type", hasItem(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$..@baseType").isNotEmpty(),
                                jsonPath("$..@baseType", hasItem(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$..@schemaLocation").isNotEmpty(),
                                jsonPath("$..@schemaLocation", hasItem(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidChildAndParentOrganizationUrls_whenDeleteChildOrganization_thenDeleteChildOrganizationSuccessfully_andRemoveChildFromParent()
            throws Exception {
        Organization parentOrganization = OrganizationData.builder()
                .id("12")
                .href("https://serverRoot/tmf-api/party/v4/organization/12")
                .name("parent")
                .build();

        //given
        Organization childOrganization = OrganizationData.builder()
                .id("13")
                .href("https://serverRoot/tmf-api/party/v4/organization/13")
                .organizationParentRelationship(OrganizationParentRelationshipData.builder()
                        .relationshipType("juridical")
                        .organization(OrganizationRefData.builder()
                                .id(parentOrganization.getId())
                                .href(parentOrganization.getHref())
                                .name(parentOrganization.getName())
                                .build())
                        .build())
                .build();
//        childOrganization.assignParentToChilds();
        childOrganization = organizationRepository.save(childOrganization);

        OrganizationRef organizationRef = new OrganizationRef();
        organizationRef.setId(childOrganization.getId());
        organizationRef.setHref(childOrganization.getHref());
        organizationRef.setName(childOrganization.getTradingName());
        organizationRef.setType(childOrganization.getType());
        organizationRef.setBaseType(childOrganization.getBaseType());


        OrganizationChildRelationship organizationChildRelationship = OrganizationChildRelationshipData.builder()
                .relationshipType("juridical")
                .organization(organizationRef)
                .build();
        parentOrganization.setOrganizationChildRelationship(Collections.singletonList(organizationChildRelationship));
//        parentOrganization.assignParentToChilds();
        parentOrganization = organizationRepository.save(parentOrganization);

        Optional<Organization> optionalOrganization = organizationRepository.findById(parentOrganization.getId());
        Assertions.assertNotNull(optionalOrganization.get());
        parentOrganization = optionalOrganization.get();
        Assertions.assertNotNull(parentOrganization.getOrganizationChildRelationship());

        // when
        mvc.perform(
                        delete(TestDataUtil.DELETE_ORGANIZATION_PATH + childOrganization.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("If-Match", childOrganization.getRevision())
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_NO_CONTENT),
                                status().is2xxSuccessful()
                        ));
        //and
        optionalOrganization = organizationRepository.findById(parentOrganization.getId());
        Assertions.assertNotNull(optionalOrganization.get());
        parentOrganization = optionalOrganization.get();
        List<OrganizationChildRelationship> list = parentOrganization.getOrganizationChildRelationship();
        Assertions.assertThrows(LazyInitializationException.class, () -> CollectionUtils.isEmpty(list));
    }

    @Test
    void givenValidOrganizationWithRelatedPlaceRef_whenPostOrganization_thenCreateOrganizationSuccessfully()
            throws Exception {
        // given
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .tradingName("TestOrganizationTradingName")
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
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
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
                                jsonPath("$.tradingName", is("TestOrganizationTradingName")),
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
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidIfMatchHeader_whenPatchOrganization_thenApproveUpdate() throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .tradingName("TestName")
                .build();
        organization = organizationRepository.save(organization);

        OrganizationUpdate organizationUpdate = OrganizationUpdateData.builder()
                .tradingName("newName")
                .build();
        String update = TestDataUtil.prepareRequestBody(organizationUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
                                .content(update))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.id", is(organization.getId())),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.tradingName", is(organizationUpdate.getTradingName())),
                                jsonPath("$.updatedDate").isNotEmpty(),
                                jsonPath("$.updatedBy").isNotEmpty(),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenWrongIfMatchHeader_whenPatchOrganization_thenRejectUpdate() throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .tradingName("TestName")
                .build();
        organization = organizationRepository.save(organization);

        OrganizationUpdate organizationUpdate = OrganizationUpdateData.builder()
                .tradingName("newName")
                .build();
        String update = TestDataUtil.prepareRequestBody(organizationUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision() + 100)
                                .content(update))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_PRECONDITION_FAILED)
                        ));
    }

    @Test
    void givenNonExistIfMatchHeader_whenPatchOrganization_thenRejectUpdate() throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .tradingName("TestName")
                .build();
        organization = organizationRepository.save(organization);

        OrganizationUpdate organizationUpdate = OrganizationUpdateData.builder()
                .tradingName("newName")
                .build();
        String update = TestDataUtil.prepareRequestBody(organizationUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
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
    void givenValidIfMatchHeaderWithJsonpatch_whenPatchOrganization_thenApproveUpdate() throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .tradingName("TestName")
                .build();
        organization = organizationRepository.save(organization);

        String update = "{\n" +
                "    \"op\":\"replace\",\n" +
                "    \"path\":\"/tradingName\",\n" +
                "    \"value\":\"newName\"\n" +
                "}";

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
                                .content(update))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.id", is(organization.getId())),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.tradingName", not(is(organization.getTradingName()))),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenWrongIfMatchHeaderWithJsonpatch_whenPatchOrganization_thenRejectUpdate() throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .tradingName("TestName")
                .build();
        organization = organizationRepository.save(organization);

        String update = "{\n" +
                "    \"op\":\"replace\",\n" +
                "    \"path\":\"/tradingName\",\n" +
                "    \"value\":\"newName\"\n" +
                "}";

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision() + 100)
                                .content(update))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_PRECONDITION_FAILED)
                        ));
    }

    @Test
    void givenNonExistIfMatchHeaderWithJsonpatch_whenPatchOrganization_thenRejectUpdate() throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .tradingName("TestName")
                .build();
        organization = organizationRepository.save(organization);

        String update = "{\n" +
                "    \"op\":\"replace\",\n" +
                "    \"path\":\"/tradingName\",\n" +
                "    \"value\":\"newName\"\n" +
                "}";

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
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
    void givenValidIfMatchHeader_whenDeleteOrganization_thenApproveDelete() throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .tradingName("TestName")
                .build();
        organization = organizationRepository.save(organization);

        //when
        mvc.perform(
                        delete(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("If-Match", organization.getRevision()))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_NO_CONTENT),
                                status().is2xxSuccessful()
                        ));
    }

    @Test
    void givenWrongIfMatchHeader_whenDeleteOrganization_thenRejectDelete() throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .tradingName("TestName")
                .build();
        organization = organizationRepository.save(organization);

        //when
        mvc.perform(
                        delete(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("If-Match", organization.getRevision() + 100))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_PRECONDITION_FAILED)
                        ));
    }

    @Test
    void givenNonExistIfMatchHeader_whenDeleteOrganization_thenRejectDelete() throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .tradingName("TestName")
                .build();
        organization = organizationRepository.save(organization);

        //when
        mvc.perform(
                        delete(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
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
    void givenValidOrganizationWithOrganizationIdentification_whenPostOrganization_thenCreateOrganizationSuccessfully()
            throws Exception {
        // given
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder().organizationCreateIdentification(OrganizationIdentificationData.builderAsListFilledWithRandomData().build()).build();
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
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
                                jsonPath("$.organizationIdentification[0].identificationType", is("type")),
                                jsonPath("$.organizationIdentification[0].identificationId", is("101")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidMarketSegment_whenPostOrganization_thenPostOrganizationSuccessfully()
            throws Exception {

        //given
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .tradingName("TestTradingName")
                .marketSegment(MarketSegmentRefData.builderAsListFilledWithRandomData().build())
                .build();

        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);
        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.tradingName", is("TestTradingName")),
                                jsonPath("$.marketSegment[0].id").isNotEmpty(),
                                jsonPath("$.marketSegment[0].href").isNotEmpty(),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))));
    }

    @Test
    void givenValidOrganizationFullPayload_whenPostOrganization_thenCreateOrganizationSuccessfully()
            throws Exception {
        // given
        Organization organizationForParent = OrganizationData.builder()
                .id("1001")
                .tradingName("TestParentOrganization").build();
        organizationRepository.save(organizationForParent);

        Organization organizationForChild = OrganizationData.builder()
                .id("1002")
                .tradingName("TestChildOrganization").build();
        organizationRepository.save(organizationForChild);


        OrganizationCreate organizationCreate =
                OrganizationCreateData.validBuilder()
                        .attachment(AttachmentRefOrValueData.builderAsListFilledWithRandomData().build())
                        .contactMedium(ContactMediumData.builderAsListFilledWithRandomData().build())
                        .creditRating(PartyCreditProfileData.builderAsListFilledWithRandomData().build())
                        .externalReference(ExternalReferenceData.builderAsListFilledWithRandomData().build())
                        .organizationCreateIdentification(OrganizationIdentificationData.builderAsListFilledWithRandomData().build())
                        .otherName(OrganizationOtherNameData.builderAsListFilledWithRandomData().build())
                        .partyCharacteristic(CharacteristicData.builderAsListFilledWithRandomData().build())
                        .relatedParty(RelatedPartyData.builderAsListFilledWithRandomData().build())
                        .taxExemptionCertificate(TaxExemptionCertificateData.builderAsListFilledWithRandomData().build())
                        .marketSegment(MarketSegmentRefData.builderAsListFilledWithRandomData().build())
                        .tradingName("TestTradingName")
                        .organizationCreateChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                                .organization(OrganizationRefData.builder().id("1001").build()).build()))
                        .organizationCreateParentRelationship(OrganizationParentRelationshipData.builder()
                                .organization(OrganizationRefData.builder().id("1002").build()).build())
                        .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationCreate, organizationCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);
        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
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
                                jsonPath("$.tradingName", is("TestTradingName")),
                                jsonPath("$.attachment[0].id").isNotEmpty(),
                                jsonPath("$.contactMedium[0].mediumType").isNotEmpty(),
                                jsonPath("$.creditRating[0].creditAgencyName").isNotEmpty(),
                                jsonPath("$.externalReference[0].id").isNotEmpty(),
                                jsonPath("$.organizationIdentification[0].identificationId").isNotEmpty(),
                                jsonPath("$.partyCharacteristic[0].name").isNotEmpty(),
                                jsonPath("$.relatedParty[0].id").isNotEmpty(),
                                jsonPath("$.taxExemptionCertificate[0].id").isNotEmpty(),
                                jsonPath("$.marketSegment[0].id").isNotEmpty(),
                                jsonPath("$.organizationParentRelationship.organization.id").isNotEmpty(),
                                jsonPath("$.organizationChildRelationship[0].organization.id").isNotEmpty(),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidOrganizationMergePatchPayload_whenPatchOrganization_thenUpdateOrganizationSuccessfully()
            throws Exception {

        //given
        Organization organization = OrganizationData.builder()
                .id("1001")
                .tradingName("TestTradingName1")
                .status("INITIALIZED").build();
        organization = organizationRepository.save(organization);

        OrganizationUpdate organizationUpdate = OrganizationUpdateData.builder()
                .tradingName("TestTradingName2")
                .status("VALIDATED").build();

        String requestBody = TestDataUtil.prepareRequestBody(organizationUpdate);

        // when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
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
                                jsonPath("$.tradingName", is("TestTradingName2")),
                                jsonPath("$.status", is("VALIDATED")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidOrganizationMergePatchPayload_whenPatchOrganizationChildRelationship_thenUpdateOrganizationSuccessfully()
            throws Exception {

        //given
        Organization organizationForChild1 = OrganizationData.builder()
                .id("1001")
                .tradingName("TestChildOrganization1").build();
        Organization organizationForChild2 = OrganizationData.builder()
                .id("1002")
                .tradingName("TestChildOrganization2").build();
        organizationRepository.save(organizationForChild1);
        organizationRepository.save(organizationForChild2);

        Organization organization = OrganizationData.builder()
                .id("1003")
                .tradingName("TestTradingName1")
                .status("INITIALIZED")
                .organizationChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1001").build()).build()))
                .build();
//        organization.assignParentToChilds();
        organization = organizationRepository.save(organization);

        OrganizationUpdate organizationUpdate = OrganizationUpdateData.builder()
                .tradingName("TestTradingName2")
                .status("VALIDATED")
                .organizationUpdateChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1002").build()).build()))
                .build();

        String requestBody = TestDataUtil.prepareRequestBody(organizationUpdate);

        // when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + "1003")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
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
                                jsonPath("$.tradingName", is("TestTradingName2")),
                                jsonPath("$.organizationChildRelationship[0].organization.id", is("1002")),
                                jsonPath("$.status", is("VALIDATED")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenOrganizationWithDeletedChildRelationshipMergePatchPayload_whenPatchOrganizationChildRelationship_thenRejectUpdateOrganization()
            throws Exception {

        //given
        Organization organizationForChild1 = OrganizationData.builder()
                .id("1001")
                .tradingName("TestChildOrganization1").build();
        Organization organizationForChild2 = OrganizationData.builder()
                .id("1002")
                .tradingName("TestChildOrganization2").build();
        organizationRepository.save(organizationForChild1);
        organizationRepository.save(organizationForChild2);

        Organization organization = OrganizationData.builder()
                .id("1003")
                .tradingName("TestTradingName1")
                .status("INITIALIZED")
                .organizationChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1001").build()).build()))
                .build();
//        organization.assignParentToChilds();
        organization = organizationRepository.save(organization);

        organizationRepository.deleteById("1001");

        OrganizationUpdate organizationUpdate = OrganizationUpdateData.builder()
                .tradingName("TestTradingName2")
                .status("VALIDATED")
                .organizationUpdateChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1002").build()).build()))
                .build();

        String requestBody = TestDataUtil.prepareRequestBody(organizationUpdate);

        // when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + "1003")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Child Organization Not found"))
                        ));
    }

    @Test
    void circularUtil_case_1_MergePatchPayload_whenPatchOrganization_thenUpdateOrganizationSuccessfully()
            throws Exception {

        //scenario:
        //  1-An organization with child exist.
        //  2-A child organization exist. Its parent is an organization that on step 1
        //  3-Updated the organization that on step 1 with new child relationship

        //given

        Organization organizationForParent1 = OrganizationData.builder()
                .id("1000")
                .tradingName("TestParentOrganization1").build();
        organizationRepository.save(organizationForParent1);

        Organization organizationForChild2 = OrganizationData.builder()
                .id("1002")
                .tradingName("TestChildOrganization2").build();
        organizationRepository.save(organizationForChild2);

        Organization organization = OrganizationData.builder()
                .id("1003")
                .tradingName("TestTradingName1")
                .status("INITIALIZED")
                .organizationChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1002").build()).build()))
                .build();
//        organization.assignParentToChilds();
        organization = organizationRepository.save(organization);

        Organization organizationForChild1 = OrganizationData.builder()
                .id("1001")
                .tradingName("TestChildOrganization1")
                .organizationParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1003").build()).build())
                .build();
//        organizationForChild1.assignParentToChilds();
        organizationRepository.save(organizationForChild1);

        OrganizationUpdate organizationUpdate = OrganizationUpdateData.builder()
                .tradingName("TestTradingName2")
                .status("VALIDATED")
                .organizationUpdateChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1002").build()).build()))
                .build();

        String requestBody = TestDataUtil.prepareRequestBody(organizationUpdate);

        // when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + "1003")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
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
                                jsonPath("$.tradingName", is("TestTradingName2")),
                                jsonPath("$.organizationChildRelationship[0].organization.id", is("1002")),
                                jsonPath("$.status", is("VALIDATED")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenOrganizationWithDeletedParentRelationshipMergePatchPayload_whenPatchOrganizationChildRelationship_thenRejectUpdateOrganization()
            throws Exception {

        //given
        Organization organizationForParent1 = OrganizationData.builder()
                .id("1001")
                .tradingName("TestParentOrganization1").build();
        Organization organizationForParent2 = OrganizationData.builder()
                .id("1002")
                .tradingName("TestParentOrganization2").build();
        organizationRepository.save(organizationForParent1);
        organizationRepository.save(organizationForParent2);

        Organization organization = OrganizationData.builder()
                .id("1003")
                .tradingName("TestTradingName1")
                .status("INITIALIZED")
                .organizationParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1001").build()).build())
                .build();
//        organization.assignParentToChilds();
        organization = organizationRepository.save(organization);

        organizationRepository.deleteById("1001");

        OrganizationUpdate organizationUpdate = OrganizationUpdateData.builder()
                .tradingName("TestTradingName2")
                .status("VALIDATED")
                .organizationUpdateParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1002").build()).build())
                .build();

        String requestBody = TestDataUtil.prepareRequestBody(organizationUpdate);

        // when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + "1003")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Parent Organization Not found"))
                        ));
    }

    @Test
    void circularUtil_case_2_MergePatchPayload_whenPatchOrganizationChildRelationship_thenUpdatedOrganizationSuccessfuly()
            throws Exception {

        //scenario:
        //  1-An organization with parent exist.
        //  2-A parent organization exist. Its child is an organization that on step 1
        //  3-Updated the organization that on step 1 with new parent relationship

        //given
        Organization organizationForChild1 = OrganizationData.builder()
                .id("1000")
                .tradingName("TestChildOrganization1").build();
        organizationRepository.save(organizationForChild1);

        Organization organizationForParent2 = OrganizationData.builder()
                .id("1002")
                .tradingName("TestParentOrganization2").build();
        organizationRepository.save(organizationForParent2);

        Organization organization = OrganizationData.builder()
                .id("1003")
                .tradingName("TestTradingName1")
                .status("INITIALIZED")
                .organizationParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1001").build()).build())
                .build();
//        organization.assignParentToChilds();
        organization = organizationRepository.save(organization);

        Organization organizationForParent1 = OrganizationData.builder()
                .id("1001")
                .tradingName("TestParentOrganization1")
                .organizationChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1003").build()).build()))
                .build();
//        organizationForParent1.assignParentToChilds();
        organizationRepository.save(organizationForParent1);

        OrganizationUpdate organizationUpdate = OrganizationUpdateData.builder()
                .tradingName("TestTradingName2")
                .status("VALIDATED")
                .organizationUpdateParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1002").build()).build())
                .build();

        String requestBody = TestDataUtil.prepareRequestBody(organizationUpdate);

        // when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + "1003")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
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
                                jsonPath("$.tradingName", is("TestTradingName2")),
                                jsonPath("$.organizationParentRelationship.organization.id", is("1002")),
                                jsonPath("$.status", is("VALIDATED")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenOrganizationWithChildRelationship_whenDeleteOrganization_thenRejectDeleteOrganization()
            throws Exception {

        //given
        Organization organizationForChild1 = OrganizationData.builder()
                .id("1001")
                .tradingName("TestChildOrganization1").build();
        organizationRepository.save(organizationForChild1);

        Organization organization = OrganizationData.builder()
                .id("1003")
                .tradingName("TestTradingName1")
                .status("INITIALIZED")
                .organizationChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1001").build()).build()))
                .build();
//        organization.assignParentToChilds();
        organization = organizationRepository.save(organization);

        // when
        mvc.perform(
                        delete(TestDataUtil.DELETE_ORGANIZATION_PATH + "1003")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision()))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("The given organization has child relationships!"))
                        ));
    }

    @Test
    void givenOrganizationWithDeletedParentRelationship_whenDeleteOrganization_thenRejectDeleteOrganization()
            throws Exception {

        //given
        Organization organizationForParent1 = OrganizationData.builder()
                .id("1001")
                .tradingName("TestParentOrganization1").build();
        organizationRepository.save(organizationForParent1);

        Organization organization = OrganizationData.builder()
                .id("1003")
                .tradingName("TestTradingName1")
                .status("INITIALIZED")
                .organizationParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1001").build()).build())
                .build();
//        organization.assignParentToChilds();
        organization = organizationRepository.save(organization);

        organizationRepository.deleteById("1001");

        // when
        mvc.perform(
                        delete(TestDataUtil.DELETE_ORGANIZATION_PATH + "1003")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision()))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Parent Organization Not found"))
                        ));
    }

    @Test
    void givenOrganizationPayloadWithNonExistingParent_whenCreateOrganization_thenRejectCreateOrganization()
            throws Exception {

        //given
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .tradingName("TestTradingName")
                .organizationCreateParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("4444").build()).build())
                .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationCreate, organizationCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Parent Organization Not found"))
                        ));
    }

    @Disabled("Check")
    @Test
    void circularUtil_case_3_CreatePayload_whenCreateOrganization_thenRejectCreateOrganization()
            throws Exception {

        //scenario:
        //  1-An organization with child exist.
        //  2-A parent organization exist. Its child is an organization that id=1000
        //  3-Another organization with parent that on step 1 wanted to create with same id as mentioned child organization that on step 1

        //given
        Organization organizationForChild1 = OrganizationData.builder()
                .id("1000")
                .tradingName("TestChildOrganization1").build();
        organizationRepository.save(organizationForChild1);

        Organization organizationForParent1 = OrganizationData.builder()
                .id("1001")
                .tradingName("TestParentOrganization1")
                .organizationChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1000").build()).build()))
                .build();
//        organizationForParent1.assignParentToChilds();
        organizationRepository.save(organizationForParent1);

        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .id("1000")
                .tradingName("TestTradingName")
                .organizationCreateParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1001").build()).build())
                .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationCreate, organizationCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("GENERAL_0001_UNEXPECTED_ERROR")),
                                content().string(containsString("Child has already same parent"))
                        ));
    }

    @Test
    void givenValidCreatePayloadWithNonExistChild_whenCreateOrganization_thenRejectCreateOrganization()
            throws Exception {

        //scenario:
        //  1-An organization wanted to create with non exist child.

        //given
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .id("1000")
                .tradingName("TestTradingName")
                .organizationCreateChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1001").build()).build()))
                .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationCreate, organizationCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Child Organization Not found"))
                        ));
    }

    @Disabled("Check")
    @Test
    void circularUtil_case_4_CreatePayload_whenCreateOrganization_thenRejectCreateOrganization()
            throws Exception {

        //scenario:
        //  1-An organization with parent exist.
        //  2-Another organization with child that on step 1 wanted to create with same id as mentioned parent organization that on step 1

        //given
        Organization organizationForParent1 = OrganizationData.builder()
                .id("1000")
                .tradingName("TestParentOrganization1")
                .build();
        organizationRepository.save(organizationForParent1);

        Organization organizationForChild1 = OrganizationData.builder()
                .id("1001")
                .tradingName("TestChildOrganization1")
                .organizationParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1000").build()).build())
                .build();
//        organizationForChild1.assignParentToChilds();
        organizationRepository.save(organizationForChild1);

        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .id("1000")
                .tradingName("TestTradingName")
                .organizationCreateChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1001").build()).build()))
                .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationCreate, organizationCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("GENERAL_0001_UNEXPECTED_ERROR")),
                                content().string(containsString("Parent has already same child"))
                        ));
    }

    @Test
    void circularUtil_case_5_CreatePayload_whenCreateOrganization_thenRejectCreateOrganization()
            throws Exception {

        //scenario:
        //  1-An organization with parent exist.
        //  3-Another organization with child that on step 1 wanted to create

        //given
        Organization organizationForParent1 = OrganizationData.builder()
                .id("1000")
                .tradingName("TestParentOrganization1")
                .build();
        organizationRepository.save(organizationForParent1);

        Organization organizationForChild1 = OrganizationData.builder()
                .id("1001")
                .tradingName("TestChildOrganization1")
                .organizationParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1000").build()).build())
                .build();
//        organizationForChild1.assignParentToChilds();
        organizationRepository.save(organizationForChild1);

        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .id("1003")
                .tradingName("TestTradingName")
                .organizationCreateChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1001").build()).build()))
                .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationCreate, organizationCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("The child relationship already has a parent!"))
                        ));
    }

    @Test
    void givenValidCreatePayloadWithSameIdParent_whenCreateOrganization_thenRejectCreateOrganization()
            throws Exception {

        //scenario:
        //  1-An organization wanted to create with same parent and children

        //given
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .id("1003")
                .tradingName("TestTradingName")
                .organizationCreateParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1003").build()).build())
                .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationCreate, organizationCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Parent and children can not be same!"))
                        ));
    }

    @Test
    void givenInvalidCreatePayloadWithSameParentAndChild_whenCreateOrganization_thenRejectCreateOrganization()
            throws Exception {

        //scenario:
        //  1-An organization wanted to create with same parent and children

        //given

        Organization organizationForChild1 = OrganizationData.builder()
                .id("1004")
                .tradingName("TestChildOrganization1")
                .build();
        organizationRepository.save(organizationForChild1);

        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .id("1003")
                .tradingName("TestTradingName")
                .organizationCreateParentRelationship(OrganizationParentRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1004").build()).build())
                .organizationCreateChildRelationship(Arrays.asList(OrganizationChildRelationshipData.builder()
                        .organization(OrganizationRefData.builder().id("1004").build()).build()))
                .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationCreate, organizationCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestBody))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_BAD_REQUEST),
                                status().is4xxClientError(),
                                content().string(containsString("400.999")),
                                content().string(containsString("Parent and children can not be same!"))
                        ));
    }

    @Test
    void givenValidGetRequest_whenGetOrganizationList_thenGetOrganizationListPartialSuccessfully() throws Exception {

        //given
        for (int i = 0; i < 100; i++) {
            Organization organization = OrganizationData.builder()
                    .id(String.valueOf(i + 1000))
                    .tradingName("TestTradingName" + i)
                    .build();
            organizationRepository.save(organization);
        }

        int offset = 0;
        int limit = 25;

        //when
        mvc.perform(
                        get(TestDataUtil.GET_ORGANIZATION_PATH + "?offset=" + offset + "&limit=" + limit)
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
                                jsonPath("$..@type", hasItem(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$..@baseType").isNotEmpty(),
                                jsonPath("$..@baseType", hasItem(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$..@schemaLocation").isNotEmpty(),
                                jsonPath("$..@schemaLocation", hasItem(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidGetRequest_whenGetOrganizationList_thenGetOrganizationListSuccessfully() throws Exception {

        //given
        for (int i = 0; i < 25; i++) {
            Organization organization = OrganizationData.builder()
                    .id(String.valueOf(i + 1000))
                    .tradingName("TestTradingName" + i)
                    .build();
            organizationRepository.save(organization);
        }

        int offset = 0;
        int limit = 100;

        //when
        mvc.perform(
                        get(TestDataUtil.GET_ORGANIZATION_PATH + "?offset=" + offset + "&limit=" + limit)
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
                                jsonPath("$..@type", hasItem(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$..@baseType").isNotEmpty(),
                                jsonPath("$..@baseType", hasItem(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$..@schemaLocation").isNotEmpty(),
                                jsonPath("$..@schemaLocation", hasItem(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidGetRequest_whenGetOrganizationList_thenGetOrganizationEmptyListSuccessfully() throws Exception {

        //given
        int offset = 0;
        int limit = 100;

        //when
        mvc.perform(
                        get(TestDataUtil.GET_ORGANIZATION_PATH + "?offset=" + offset + "&limit=" + limit)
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
    void givenValidGetRequest_whenGetOrganizationList_thenGetOrganizationListWithLinkHeadersSuccessfully() throws Exception {

        //this test related to testing isPrevious and isFirst link headers

        //given
        for (int i = 0; i < 100; i++) {
            Organization organization = OrganizationData.builder()
                    .id(String.valueOf(i + 1000))
                    .tradingName("TestTradingName" + i)
                    .build();
            organizationRepository.save(organization);
        }

        int offset = 50;
        int limit = 25;

        //when
        mvc.perform(
                        get(TestDataUtil.GET_ORGANIZATION_PATH + "?offset=" + offset + "&limit=" + limit)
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
                                jsonPath("$..@type", hasItem(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$..@baseType").isNotEmpty(),
                                jsonPath("$..@baseType", hasItem(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$..@schemaLocation").isNotEmpty(),
                                jsonPath("$..@schemaLocation", hasItem(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenInvalidMergePayloadWithNonPatchable_whenPatchOrganization_thenRejectUpdate() throws Exception {

        //given
        Organization organization = OrganizationData.builder()
                .id("1001")
                .tradingName("TestTradingName").build();
        organizationRepository.save(organization);

        String requestBody = "{\"@baseType\":\"baseType1\"" +
                ", \"@type\":\"type1\"" +
                ", \"@schemaLocation\":\"schemaLocation1\" }";

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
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
    void givenValidMergePatchPayloadWithDuplicateRelatedParty_whenPatchOrganization_thenRejectUpdate() throws Exception {

        //given
        Organization organization = OrganizationData.builder()
                .id("1001")
                .tradingName("TestTradingName1")
                .build();
        organizationRepository.save(organization);

        List<RelatedParty> relatedPartyList = new ArrayList<>();
        RelatedParty relatedParty1 = RelatedPartyData.builder().id("1002").role("RelatedPartyRole1").build();
        RelatedParty relatedParty2 = RelatedPartyData.builder().id("1002").role("RelatedPartyRole2").build();
        relatedPartyList.add(relatedParty1);
        relatedPartyList.add(relatedParty2);

        OrganizationUpdate organizationUpdate = OrganizationUpdateData.builder()
                .tradingName("TestTradingName2")
                .relatedParty(relatedPartyList)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(organizationUpdate);

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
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
    void givenValidCreatePayloadWithEndDateWithoutStartDate_whenPostOrganization_thenRejectCreate() throws Exception {

        //given
        TimePeriod tp = new TimePeriod();
        tp.setStartDateTime(null);
        tp.setEndDateTime(generateOffsetDateTime());

        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .tradingName("TestTradingName1")
                .existsDuring(tp)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        //when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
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
    void givenValidCreatePayloadWithEndDateBeforeStartDate_whenPostOrganization_thenRejectCreate() throws Exception {

        //given
        TimePeriod tp = new TimePeriod();
        tp.setStartDateTime(generateOffsetDateTime());
        tp.setEndDateTime(generateOffsetDateTime().minusDays(10));

        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .tradingName("TestTradingName1")
                .existsDuring(tp)
                .build();
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        //when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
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
    void givenValidOrganization_whenGetOrganization_thenGetOrganizationSuccessfully() throws Exception {

        //given
        Organization organization = OrganizationData.builder()
                .id("1001")
                .tradingName("TestTradingName1")
                .build();
        organizationRepository.save(organization);


        //when
        mvc.perform(
                        get(TestDataUtil.GET_ORGANIZATION_PATH + "/" + "1001")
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
                                jsonPath("$.tradingName", is("TestTradingName1")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenDeletedValidOrganization_whenGetOrganization_thenGetOrganizationFailed() throws Exception {

        //given
        Organization organization = OrganizationData.builder()
                .id("1001")
                .tradingName("TestTradingName1")
                .build();
        organizationRepository.save(organization);

        organizationRepository.deleteById("1001");


        //when
        mvc.perform(
                        get(TestDataUtil.GET_ORGANIZATION_PATH + "/" + "1001")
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
    void givenValidJsonPatchPayload_whenPatchOrganization_thenUpdateSuccessfully() throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .tradingName("TestTradingName1")
                .status("INITIALIZED")
                .build();
//        organization.assignParentToChilds();
        organization = organizationRepository.save(organization);

        String jsonPatchPayload = "[{\n" +
                "\t\"op\": \"replace\",\n" +
                "\t\"path\": \"/tradingName\",\n" +
                "\t\"value\": \"TestTradingName2\"\n" +
                "}, {\n" +
                "\t\"op\": \"replace\",\n" +
                "\t\"path\": \"/status\",\n" +
                "\t\"value\": \"validated\"\n" +
                "}]";

        //when
        mvc.perform(
                        patch(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_PATCH_CONTENT_TYPE_HEADER)
                                .header("If-Match", organization.getRevision())
                                .content(jsonPatchPayload))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.id", is(organization.getId())),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.tradingName", is("TestTradingName2")),
                                jsonPath("$.status", is("validated")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidCreateOrganizationPayloadWithoutId_whenPostOrganization_thenCreateOrganizationSuccessfully() throws Exception {

        //given
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .tradingName("TestTradingName")
                .build();

        String requestPayload = TestDataUtil.prepareRequestBody(organizationCreate);

        //when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestPayload))
                //then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.href").isNotEmpty(),
                                jsonPath("$.tradingName", is("TestTradingName")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidOrganizationWithAttachment_whenPostOrganization_thenCreateOrganizationSuccessfully()
            throws Exception {
        // given
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder()
                .attachment(AttachmentRefOrValueData.builderAsListFilledWithRandomData()
                        .documentType("testDocumentType").build()).build();
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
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
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidOrganizationWithAttachment_whenGetOrganization_thenGetDocumentTypeSuccessfully()
            throws Exception {
        //given
        Organization organization = OrganizationData.builder()
                .attachment(AttachmentRefOrValueData.builderAsListFilledWithRandomData()
                        .documentType("testDocumentType").build()).build();
//        organization.assignParentToChilds();
        organization = organizationRepository.save(organization);
        // when
        mvc.perform(
                        get(TestDataUtil.GET_ORGANIZATION_PATH + "/" + organization.getId())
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
                                jsonPath("$.@type", is(TestDataUtil.ORGANIZATION_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.ORGANIZATION_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.ORGANIZATION_SCHEMA_LOCATION))
                        ));
    }

    @Test
    void givenValidOrganizationMinPayload_whenPostOrganizationWithExistId_thenCreateOrganizationFailed()
            throws Exception {
        // given
        Organization existOrganization = new Organization();
        existOrganization.setId("1234");
        existOrganization.setTradingName("existTradingName");
        organizationRepository.save(existOrganization);

        OrganizationCreate organizationCreate =
                OrganizationCreateData.validBuilder()
                        .id("1234")
                        .tradingName("TestTradingName")
                        .build();

        TestDataUtil.fillObjectPrimitivesWithDummyData(organizationCreate, organizationCreate.getClass());
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);
        // when
        mvc.perform(
                        post(TestDataUtil.POST_ORGANIZATION_PATH)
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
}
