package com.pia.orbitant.partymanagement.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.bohnman.squiggly.Squiggly;
import com.github.bohnman.squiggly.util.SquigglyUtils;
import com.pia.orbitant.common.core.config.responsefilter.OrbitantSquigglyFieldFilter;
import com.pia.orbitant.common.core.event.EventSubscriptionInput;
import com.pia.orbitant.partymanagement.api.request.OrganizationUpdate;
import com.pia.orbitant.partymanagement.api.request.OrganizationCreate;
import com.pia.orbitant.partymanagement.databuilder.entity.OrganizationData;
import com.pia.orbitant.partymanagement.databuilder.request.OrganizationUpdateData;
import com.pia.orbitant.partymanagement.databuilder.request.OrganizationCreateData;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.organization.Organization;
import com.pia.orbitant.partymanagement.event.organization.OrganizationListEvent;
import com.pia.orbitant.partymanagement.event.organization.OrganizationRetrieveEvent;
import com.pia.orbitant.partymanagement.event.organization.OrganizationAttributeValueChangeEvent;
import com.pia.orbitant.partymanagement.event.organization.OrganizationCreateEvent;
import com.pia.orbitant.partymanagement.event.organization.OrganizationDeleteEvent;
import com.pia.orbitant.partymanagement.event.organization.OrganizationStateChangeEvent;
import com.pia.orbitant.partymanagement.repository.OrganizationRepository;
import lombok.Getter;
import org.apache.http.HttpStatus;
import org.assertj.core.api.Assertions;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.springframework.test.web.servlet.ResultMatcher.matchAll;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class OrganizationEventApiTest extends AbstractEventTest {

    private static final String FILTER_FIELDS = "id,tradingName";
    private static final String EVENT_FIELDS = "&fields=event.organization.tradingName,event.organization.id";

    private static final String QUERY_ORGANIZATION_CREATE_EVENT = "eventType=OrganizationCreateEvent&fields=event.organization.tradingName,event.organization.id";
    private static final String CALLBACK_ORGANIZATION_URL_FOR_CREATE = "http://localhost:1234/listen/organization/create";
    private static final String QUERY_ORGANIZATION_ATTRIBUTE_VALUE_CHANGE_EVENT = "eventType=OrganizationAttributeValueChangeEvent&fields=event.organization.tradingName,event.organization.id";
    private static final String CALLBACK_ORGANIZATION_URL_FOR_PATCH = "http://localhost:1234/listen/organization/patch";
    private static final String QUERY_ORGANIZATION_STATE_CHANGE_EVENT = "eventType=OrganizationStateChangeEvent&fields=event.organization.tradingName,event.organization.id";
    private static final String CALLBACK_ORGANIZATION_URL_FOR_CHANGE_STATUS = "http://localhost:1234/listen/organization/updatestatus";
    private static final String QUERY_ORGANIZATION_DELETE_EVENT = "eventType=OrganizationDeleteEvent&fields=event.organization.tradingName,event.organization.id";
    private static final String CALLBACK_ORGANIZATION_URL_FOR_DELETE = "http://localhost:1234/listen/organization/delete";

    private static final String QUERY_ORGANIZATION_LIST_EVENT = "eventType=OrganizationListEvent";
    private static final String CALLBACK_ORGANIZATION_URL_FOR_LIST = "http://localhost:1234/listen/organization/list";
    private static final String QUERY_ORGANIZATION_RETRIEVE_EVENT = "eventType=OrganizationRetrieveEvent";
    private static final String CALLBACK_ORGANIZATION_URL_FOR_RETRIEVE = "http://localhost:1234/listen/organization/retrieve";


    @Getter
    private List<String> eventsList = Arrays.asList("PAM_EVENTS", "PAM_CREATE_EVENT", "PAM_DELETE_EVENT", "PAM_STATE_EVENT", "PAM_ATTRIBUTE_EVENT", "PAM_LIST_EVENT", "PAM_RETRIEVE_EVENT");

    @Autowired
    private OrganizationRepository organizationRepository;


    @AfterEach
    protected void afterEach() {
        super.afterEach();
        organizationRepository.deleteAll();
    }

    @Test
    void whenQueryFieldsAreValid_thenOrganizationEventCreationMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_ORGANIZATION_CREATE_EVENT);
        input.setCallback(CALLBACK_ORGANIZATION_URL_FOR_CREATE);

        mvc.perform(
                post("/hub")
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                        .content(TestDataUtil.prepareRequestBody(input)))
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$.id").isNotEmpty()
                        ));
        OrganizationCreate create = OrganizationCreateData.validBuilder().build();
        mvc.perform(
                post(TestDataUtil.POST_ORGANIZATION_PATH)
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                        .content(TestDataUtil.prepareRequestBody(create)))
                .andDo(result -> {
                    Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                            Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).
                                    filteredOn(record -> record.key().contains(OrganizationCreateEvent.class.getSimpleName()))
                                    .hasSize(1)
                    );

                    Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                        List<String> eventPublishingTestModelList = callQuery(CALLBACK_ORGANIZATION_URL_FOR_CREATE, "POST");
                        assert !eventPublishingTestModelList.isEmpty();
                        Organization organization = objectMapper.readValue(result.getResponse().getContentAsString(), Organization.class);
                        for (String eventModel : eventPublishingTestModelList) {
                            final OrganizationCreateEvent organizationCreateEvent = objectMapper.readValue(eventModel, OrganizationCreateEvent.class);
                            final Organization publishedOrganization = organizationCreateEvent.getEvent().getOrganization();
                            assert publishedOrganization.getId().equalsIgnoreCase(organization.getId());
                            assert publishedOrganization.getTradingName().equalsIgnoreCase(organization.getTradingName());
                            assert publishedOrganization.getIndustry() == null;
                        }
                    });

                });
    }

    @Test
    void whenQueryFieldsAreValid_thenOrganizationEventPatchMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_ORGANIZATION_ATTRIBUTE_VALUE_CHANGE_EVENT);
        input.setCallback(CALLBACK_ORGANIZATION_URL_FOR_PATCH);

        mvc.perform(
                post("/hub")
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                        .content(TestDataUtil.prepareRequestBody(input)))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$.id").isNotEmpty()
                        ));

        Organization organization = OrganizationData.builder().build();
        organization = organizationRepository.save(organization);
        OrganizationUpdate update = OrganizationUpdateData.builder().build();
        update.setTradingName(organization.getTradingName());

        mvc.perform(
                patch(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                        .header("If-Match", organization.getRevision())
                        .content(TestDataUtil.prepareRequestBody(update))).andExpect(
                matchAll(
                        status().is(HttpStatus.SC_OK),
                        jsonPath("$.id").isNotEmpty(),
                        jsonPath("$.href").isNotEmpty()
                )
        ).andDo(result -> {
            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                    Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).
                            filteredOn(record -> record.key().contains(OrganizationAttributeValueChangeEvent.class.getSimpleName()))
                            .hasSize(1)
            );

            final Organization organizationUpdated = objectMapper.readValue(result.getResponse().getContentAsString(), Organization.class);
            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                List<String> eventPublishingTestModelList = callQuery(CALLBACK_ORGANIZATION_URL_FOR_PATCH, "POST");
                assert !eventPublishingTestModelList.isEmpty();
                for (String eventPublishingTestModel : eventPublishingTestModelList) {
                    final OrganizationAttributeValueChangeEvent organizationEvent = objectMapper.readValue(eventPublishingTestModel, OrganizationAttributeValueChangeEvent.class);
                    final Organization publishedOrganization = organizationEvent.getEvent().getOrganization();
                    assert publishedOrganization.getId().equalsIgnoreCase(organizationUpdated.getId());
                    assert publishedOrganization.getTradingName().equalsIgnoreCase(organizationUpdated.getTradingName());
                    assert publishedOrganization.getIndustry() == null;
                }
            });

        });
    }

    @Test
    void whenQueryFieldsAreValidAndFiltered_thenOrganizationEventStatusChangeMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_ORGANIZATION_STATE_CHANGE_EVENT);
        input.setCallback(CALLBACK_ORGANIZATION_URL_FOR_CHANGE_STATUS);

        mvc.perform(
                post("/hub")
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                        .content(TestDataUtil.prepareRequestBody(input)))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$.id").isNotEmpty()
                        ));


        Organization organization = OrganizationData.builder().build();
        organization = organizationRepository.save(organization);
        OrganizationUpdate update = OrganizationUpdateData.builder().build();
        update.setStatus(organization.getStatus() + "test");
        mvc.perform(
                patch(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                        .header("If-Match", organization.getRevision())
                        .content(TestDataUtil.prepareRequestBody(update))).andExpect(
                matchAll(
                        status().is(HttpStatus.SC_OK),
                        jsonPath("$.id").isNotEmpty(),
                        jsonPath("$.href").isNotEmpty()
                )
        ).andDo(result -> {
            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                    Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).
                            filteredOn(record -> record.key().contains(OrganizationStateChangeEvent.class.getSimpleName()))
                            .hasSize(1)
            );

            final Organization organizationUpdated = objectMapper.readValue(result.getResponse().getContentAsString(), Organization.class);
            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                List<String> eventPublishingTestModelList = callQuery(CALLBACK_ORGANIZATION_URL_FOR_CHANGE_STATUS, "POST");
                assert !eventPublishingTestModelList.isEmpty();
                for (String eventPublishingTestModel : eventPublishingTestModelList) {
                    final OrganizationStateChangeEvent organizationEvent = objectMapper.readValue(eventPublishingTestModel, OrganizationStateChangeEvent.class);
                    final Organization publishedOrganization = organizationEvent.getEvent().getOrganization();
                    assert publishedOrganization.getId().equalsIgnoreCase(organizationUpdated.getId());
                    assert publishedOrganization.getTradingName().equalsIgnoreCase(organizationUpdated.getTradingName());
                    assert publishedOrganization.getIndustry() == null;
                }
            });

        });
    }

    @Test
    void whenQueryFieldsAreValidAndFiltered_thenOrganizationDeleteEventMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_ORGANIZATION_DELETE_EVENT);
        input.setCallback(CALLBACK_ORGANIZATION_URL_FOR_DELETE);

        mvc.perform(
                post("/hub")
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                        .content(TestDataUtil.prepareRequestBody(input)))
                .andDo(MockMvcResultHandlers.print())
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$.id").isNotEmpty()
                        ));
        final Organization organization = OrganizationData.builder().build();
        organizationRepository.save(organization);
        mvc.perform(
                delete(TestDataUtil.PATCH_ORGANIZATION_PATH + organization.getId())
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("If-Match", organization.getRevision())
        ).andExpect(
                matchAll(
                        status().is(HttpStatus.SC_NO_CONTENT)
                )
        ).andDo(result -> {
            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                    Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).
                            filteredOn(record -> record.key().contains(OrganizationDeleteEvent.class.getSimpleName()))
                            .hasSize(1)
            );

            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                List<String> eventPublishingTestModelList = callQuery(CALLBACK_ORGANIZATION_URL_FOR_DELETE, "POST");
                assert !eventPublishingTestModelList.isEmpty();
                for (String eventPublishingTestModel : eventPublishingTestModelList) {
                    final OrganizationDeleteEvent organizationEvent = objectMapper.readValue(eventPublishingTestModel, OrganizationDeleteEvent.class);
                    final Organization publishedOrganization = organizationEvent.getEvent().getOrganization();
                    assert publishedOrganization.getId().equalsIgnoreCase(organization.getId());
                    assert publishedOrganization.getTradingName().equalsIgnoreCase(organization.getTradingName());
                    assert publishedOrganization.getIndustry() == null;

                }

            });
        });
    }

    @Test
    void givenValidQuery_whenEventFieldsAreExist_thenOrganizationListEventMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_ORGANIZATION_LIST_EVENT + EVENT_FIELDS);
        input.setCallback(CALLBACK_ORGANIZATION_URL_FOR_LIST + "1");

        mvc.perform(
                        post("/hub")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(TestDataUtil.prepareRequestBody(input)))
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$.id").isNotEmpty()
                        ));
        Organization organization1 = OrganizationData.builder().id("1001")
                .href("/api/partyManagement/v4/organization/1001").build();
        organizationRepository.save(organization1);
        Organization organization2 = OrganizationData.builder().id("1002")
                .href("/api/partyManagement/v4/organization/1002").build();
        organizationRepository.save(organization2);
        mvc.perform(
                        get(TestDataUtil.GET_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                status().is2xxSuccessful(),
                                jsonPath("$[*].id").isNotEmpty(),
                                jsonPath("$[*].createdBy").isNotEmpty(),
                                jsonPath("$[*].createdDate").isNotEmpty()
                        )
                )
                .andDo(result -> {
                    Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                            Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).
                                    filteredOn(record -> record.key().contains(OrganizationListEvent.class.getSimpleName()))
                                    .hasSize(1)
                    );

                    Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                        List<String> eventPublishingTestModelList = callQuery(CALLBACK_ORGANIZATION_URL_FOR_LIST + "1", "POST");
                        assert !eventPublishingTestModelList.isEmpty();
                        for (String eventModel : eventPublishingTestModelList) {
                            final OrganizationListEvent organizationListEvent = objectMapper.readValue(eventModel, OrganizationListEvent.class);
                            assert organizationListEvent != null;
                            ObjectMapper objMapper = Squiggly.init(objectMapper.copy(), OrbitantSquigglyFieldFilter.customizeFilter(FILTER_FIELDS, false));
                            assert SquigglyUtils.stringify(objMapper, Arrays.asList(organization1, organization2)).equals(objectMapper
                                    .writeValueAsString(organizationListEvent.getEvent().getOrganization()));
                        }
                    });

                });
    }

    @Test
    void givenValidQuery_whenEventFieldsAreNotExist_thenOrganizationListEventMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_ORGANIZATION_LIST_EVENT);
        input.setCallback(CALLBACK_ORGANIZATION_URL_FOR_LIST + "2");

        mvc.perform(
                        post("/hub")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(TestDataUtil.prepareRequestBody(input)))
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$.id").isNotEmpty()
                        ));
        Organization organization1 = OrganizationData.builder().id("1001")
                .href("/api/partyManagement/v4/organization/1001").build();
        organizationRepository.save(organization1);
        Organization organization2 = OrganizationData.builder().id("1002")
                .href("/api/partyManagement/v4/organization/1002").build();
        organizationRepository.save(organization2);
        mvc.perform(
                        get(TestDataUtil.GET_ORGANIZATION_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_OK),
                                status().is2xxSuccessful(),
                                jsonPath("$[*].id").isNotEmpty(),
                                jsonPath("$[*].createdBy").isNotEmpty(),
                                jsonPath("$[*].createdDate").isNotEmpty()
                        )
                )
                .andDo(result -> {
                    Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                            Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).
                                    filteredOn(record -> record.key().contains(OrganizationListEvent.class.getSimpleName()))
                                    .hasSize(1)
                    );

                    Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                        List<String> eventPublishingTestModelList = callQuery(CALLBACK_ORGANIZATION_URL_FOR_LIST + "2", "POST");
                        assert !eventPublishingTestModelList.isEmpty();
                        for (String eventModel : eventPublishingTestModelList) {
                            final OrganizationListEvent organizationListEvent = objectMapper.readValue(eventModel, OrganizationListEvent.class);
                            assert organizationListEvent != null;
                            assert objectMapper.writeValueAsString(Arrays.asList(organization1, organization2)).equals(objectMapper
                                    .writeValueAsString(organizationListEvent.getEvent().getOrganization()));
                        }
                    });
                });
    }

    @Test
    void givenValidQuery_whenEventFieldsAreExist_thenOrganizationRetrieveEventMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_ORGANIZATION_RETRIEVE_EVENT + EVENT_FIELDS);
        input.setCallback(CALLBACK_ORGANIZATION_URL_FOR_RETRIEVE + "1");

        mvc.perform(
                        post("/hub")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(TestDataUtil.prepareRequestBody(input)))
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$.id").isNotEmpty()
                        ));
        Organization organization = OrganizationData.builder().id("1001")
                .href("/api/partyManagement/v4/organization/1001").build();
        organizationRepository.save(organization);
        mvc.perform(
                get(TestDataUtil.GET_ORGANIZATION_PATH + "/" + organization.getId())
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
        ).andExpect(
                matchAll(
                        status().is(HttpStatus.SC_OK),
                        status().is2xxSuccessful(),
                        jsonPath("$.id").isNotEmpty(),
                        jsonPath("$.createdBy").isNotEmpty(),
                        jsonPath("$.createdDate").isNotEmpty()
                )
        ).andDo(retrieveResult -> {

            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                    org.assertj.core.api.Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).filteredOn(
                            record -> record.key().contains(OrganizationRetrieveEvent.class.getSimpleName())).hasSize(1));

            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                List<String> eventPublishingTestModelList = callQuery(CALLBACK_ORGANIZATION_URL_FOR_RETRIEVE + "1", "POST");
                assert !eventPublishingTestModelList.isEmpty();
                for (String eventPublishingTestModel : eventPublishingTestModelList) {
                    final OrganizationRetrieveEvent organizationRetrieveEvent = objectMapper.readValue(eventPublishingTestModel, OrganizationRetrieveEvent.class);
                    assert organizationRetrieveEvent != null;
                    assert organizationRetrieveEvent.getEvent().getOrganization() != null;
                    ObjectMapper mapper = Squiggly.init(objectMapper.copy(),
                            OrbitantSquigglyFieldFilter.customizeFilter(FILTER_FIELDS, false));
                    assert SquigglyUtils.stringify(mapper, organization).equals(objectMapper
                            .writeValueAsString(organizationRetrieveEvent.getEvent().getOrganization()));
                }
            });
        });
    }

    @Test
    void givenValidQuery_whenEventFieldsAreNotExist_thenOrganizationRetrieveEventMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_ORGANIZATION_RETRIEVE_EVENT);
        input.setCallback(CALLBACK_ORGANIZATION_URL_FOR_RETRIEVE + "2");

        mvc.perform(
                        post("/hub")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(TestDataUtil.prepareRequestBody(input)))
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$.id").isNotEmpty()
                        ));
        Organization organization = OrganizationData.builder().id("1001")
                .href("/api/partyManagement/v4/organization/1001").build();
        organizationRepository.save(organization);
        mvc.perform(
                get(TestDataUtil.GET_ORGANIZATION_PATH + "/" + organization.getId())
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
        ).andExpect(
                matchAll(
                        status().is(HttpStatus.SC_OK),
                        status().is2xxSuccessful(),
                        jsonPath("$.id").isNotEmpty(),
                        jsonPath("$.createdBy").isNotEmpty(),
                        jsonPath("$.createdDate").isNotEmpty()
                )
        ).andDo(retrieveResult -> {

            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                    org.assertj.core.api.Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).filteredOn(
                            record -> record.key().contains(OrganizationRetrieveEvent.class.getSimpleName())).hasSize(1));

            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                List<String> eventPublishingTestModelList = callQuery(CALLBACK_ORGANIZATION_URL_FOR_RETRIEVE + "2", "POST");
                assert !eventPublishingTestModelList.isEmpty();
                for (String eventPublishingTestModel : eventPublishingTestModelList) {
                    final OrganizationRetrieveEvent organizationRetrieveEvent = objectMapper.readValue(eventPublishingTestModel, OrganizationRetrieveEvent.class);
                    assert organizationRetrieveEvent != null;
                    assert organizationRetrieveEvent.getEvent().getOrganization() != null;
                    assert objectMapper.writeValueAsString(organization).equals(objectMapper
                            .writeValueAsString(organizationRetrieveEvent.getEvent().getOrganization()));
                }
            });
        });
    }
}