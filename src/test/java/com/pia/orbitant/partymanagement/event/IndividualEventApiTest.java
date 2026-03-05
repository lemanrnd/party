package com.pia.orbitant.partymanagement.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.bohnman.squiggly.Squiggly;
import com.github.bohnman.squiggly.util.SquigglyUtils;
import com.pia.orbitant.common.core.config.responsefilter.OrbitantSquigglyFieldFilter;
import com.pia.orbitant.common.core.event.EventSubscriptionInput;
import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.api.request.IndividualUpdate;
import com.pia.orbitant.partymanagement.databuilder.entity.IndividualData;
import com.pia.orbitant.partymanagement.databuilder.request.IndividualCreateData;
import com.pia.orbitant.partymanagement.databuilder.request.IndividualUpdateData;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.individual.Individual;
import com.pia.orbitant.partymanagement.event.individual.*;
import com.pia.orbitant.partymanagement.repository.IndividualRepository;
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

class IndividualEventApiTest extends AbstractEventTest {

    private static final String FILTER_FIELDS = "id,familyName";
    private static final String EVENT_FIELDS = "&fields=event.individual.familyName,event.individual.id";

    private static final String QUERY_INDIVIDUAL_CREATE_EVENT = "eventType=IndividualCreateEvent&fields=event.individual.familyName,event.individual.id";
    private static final String CALLBACK_INDIVIDUAL_URL_FOR_CREATE = "http://localhost:1234/listen/individual/create";
    private static final String QUERY_INDIVIDUAL_ATTRIBUTE_VALUE_CHANGE_EVENT = "eventType=IndividualAttributeValueChangeEvent&fields=event.individual.familyName,event.individual.id";
    private static final String CALLBACK_INDIVIDUAL_URL_FOR_PATCH = "http://localhost:1234/listen/individual/patch";
    private static final String QUERY_INDIVIDUAL_STATE_CHANGE_EVENT = "eventType=IndividualStateChangeEvent&fields=event.individual.familyName,event.individual.id";
    private static final String CALLBACK_INDIVIDUAL_URL_FOR_CHANGE_STATUS = "http://localhost:1234/listen/individual/updatestatus";
    private static final String QUERY_INDIVIDUAL_DELETE_EVENT = "eventType=IndividualDeleteEvent&fields=event.individual.familyName,event.individual.id";
    private static final String CALLBACK_INDIVIDUAL_URL_FOR_DELETE = "http://localhost:1234/listen/individual/delete";

    private static final String QUERY_INDIVIDUAL_LIST_EVENT = "eventType=IndividualListEvent";
    private static final String CALLBACK_INDIVIDUAL_URL_FOR_LIST = "http://localhost:1234/listen/individual/list";
    private static final String QUERY_INDIVIDUAL_RETRIEVE_EVENT = "eventType=IndividualRetrieveEvent";
    private static final String CALLBACK_INDIVIDUAL_URL_FOR_RETRIEVE = "http://localhost:1234/listen/individual/retrieve";


    @Getter
    private List<String> eventsList = Arrays.asList("PAM_EVENTS", "PAM_CREATE_EVENT", "PAM_DELETE_EVENT", "PAM_STATE_EVENT", "PAM_ATTRIBUTE_EVENT", "PAM_LIST_EVENT", "PAM_RETRIEVE_EVENT");

    @Autowired
    private IndividualRepository individualRepository;

    @AfterEach
    protected void afterEach() {
        super.afterEach();
        individualRepository.deleteAll();
    }

    @Test
    void whenQueryFieldsAreValid_thenIndividualEventCreationMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_INDIVIDUAL_CREATE_EVENT);
        input.setCallback(CALLBACK_INDIVIDUAL_URL_FOR_CREATE);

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
        IndividualCreate create = IndividualCreateData.validBuilder().build();
        mvc.perform(
                post(TestDataUtil.POST_INDIVIDUAL_PATH)
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                        .content(TestDataUtil.prepareRequestBody(create)))
                .andDo(result -> {
                    Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                            Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).
                                    filteredOn(record -> record.key().contains(IndividualCreateEvent.class.getSimpleName()))
                                    .hasSize(1)
                    );

                    Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                        List<String> eventPublishingTestModelList = callQuery(CALLBACK_INDIVIDUAL_URL_FOR_CREATE, "POST");
                        assert !eventPublishingTestModelList.isEmpty();
                        Individual individual = objectMapper.readValue(result.getResponse().getContentAsString(), Individual.class);
                        for (String eventModel : eventPublishingTestModelList) {
                            final IndividualCreateEvent individualCreateEvent = objectMapper.readValue(eventModel, IndividualCreateEvent.class);
                            final Individual publishedIndividual = individualCreateEvent.getEvent().getIndividual();
                            assert publishedIndividual.getId().equalsIgnoreCase(individual.getId());
                            assert publishedIndividual.getFamilyName().equalsIgnoreCase(individual.getFamilyName());
                            assert publishedIndividual.getCountryOfBirth() == null;
                        }
                    });

                });
    }

    @Test
    void whenQueryFieldsAreValid_thenIndividualEventPatchMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_INDIVIDUAL_ATTRIBUTE_VALUE_CHANGE_EVENT);
        input.setCallback(CALLBACK_INDIVIDUAL_URL_FOR_PATCH);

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

        Individual individual = IndividualData.builder().build();
        individual = individualRepository.save(individual);
        IndividualUpdate update = IndividualUpdateData.builder().build();
        update.setFamilyName(individual.getFamilyName());

        mvc.perform(
                patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                        .header("If-Match", individual.getRevision())
                        .content(TestDataUtil.prepareRequestBody(update))).andExpect(
                matchAll(
                        status().is(HttpStatus.SC_OK),
                        jsonPath("$.id").isNotEmpty(),
                        jsonPath("$.href").isNotEmpty()
                )
        ).andDo(result -> {
            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                    Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).
                            filteredOn(record -> record.key().contains(IndividualAttributeValueChangeEvent.class.getSimpleName()))
                            .hasSize(1)
            );

            final Individual individualUpdated = objectMapper.readValue(result.getResponse().getContentAsString(), Individual.class);
            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                List<String> eventPublishingTestModelList = callQuery(CALLBACK_INDIVIDUAL_URL_FOR_PATCH, "POST");
                assert !eventPublishingTestModelList.isEmpty();
                for (String eventPublishingTestModel : eventPublishingTestModelList) {
                    final IndividualAttributeValueChangeEvent individualEvent = objectMapper.readValue(eventPublishingTestModel, IndividualAttributeValueChangeEvent.class);
                    final Individual publishedIndividual = individualEvent.getEvent().getIndividual();
                    assert publishedIndividual.getId().equalsIgnoreCase(individualUpdated.getId());
                    assert publishedIndividual.getFamilyName().equalsIgnoreCase(individualUpdated.getFamilyName());
                    assert publishedIndividual.getGivenName() == null;
                }
            });

        });
    }

    @Test
    void whenQueryFieldsAreValidAndFiltered_thenIndividualEventStatusChangeMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_INDIVIDUAL_STATE_CHANGE_EVENT);
        input.setCallback(CALLBACK_INDIVIDUAL_URL_FOR_CHANGE_STATUS);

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


        Individual individual = IndividualData.builder().build();
        individual = individualRepository.save(individual);
        IndividualUpdate update = IndividualUpdateData.builder().build();
        update.setStatus(individual.getStatus() + "test");
        mvc.perform(
                patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                        .header("If-Match", individual.getRevision())
                        .content(TestDataUtil.prepareRequestBody(update))).andExpect(
                matchAll(
                        status().is(HttpStatus.SC_OK),
                        jsonPath("$.id").isNotEmpty(),
                        jsonPath("$.href").isNotEmpty()
                )
        ).andDo(result -> {
            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                    Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(3))).
                            filteredOn(record -> record.key().contains(IndividualStateChangeEvent.class.getSimpleName()))
                            .hasSize(1)
            );

            final Individual individualUpdated = objectMapper.readValue(result.getResponse().getContentAsString(), Individual.class);
            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                List<String> eventPublishingTestModelList = callQuery(CALLBACK_INDIVIDUAL_URL_FOR_CHANGE_STATUS, "POST");
                assert !eventPublishingTestModelList.isEmpty();
                for (String eventPublishingTestModel : eventPublishingTestModelList) {
                    final IndividualStateChangeEvent individualEvent = objectMapper.readValue(eventPublishingTestModel, IndividualStateChangeEvent.class);
                    final Individual publishedIndividual = individualEvent.getEvent().getIndividual();
                    assert publishedIndividual.getId().equalsIgnoreCase(individualUpdated.getId());
                    assert publishedIndividual.getFamilyName().equalsIgnoreCase(individualUpdated.getFamilyName());
                    assert publishedIndividual.getCountryOfBirth() == null;
                }

            });

        });
    }


    @Test
    void whenQueryFieldsAreValidAndFiltered_thenIndividualDeleteEventMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_INDIVIDUAL_DELETE_EVENT);
        input.setCallback(CALLBACK_INDIVIDUAL_URL_FOR_DELETE);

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
        final Individual individual = IndividualData.builder().build();
        individualRepository.save(individual);
        mvc.perform(
                delete(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("If-Match", individual.getRevision())
        ).andExpect(
                matchAll(
                        status().is(HttpStatus.SC_NO_CONTENT)
                )
        ).andDo(result -> {
            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() ->
                    Assertions.assertThat(kafkaConsumer.poll(Duration.ofSeconds(100))).
                            filteredOn(record -> record.key().contains(IndividualDeleteEvent.class.getSimpleName()))
                            .hasSize(1)
            );

            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                List<String> eventPublishingTestModelList = callQuery(CALLBACK_INDIVIDUAL_URL_FOR_DELETE, "POST");
                assert !eventPublishingTestModelList.isEmpty();
                for (String eventPublishingTestModel : eventPublishingTestModelList) {
                    final IndividualDeleteEvent individualEvent = objectMapper.readValue(eventPublishingTestModel, IndividualDeleteEvent.class);
                    final Individual publishedIndividual = individualEvent.getEvent().getIndividual();
                    assert publishedIndividual.getId().equalsIgnoreCase(individual.getId());
                    assert publishedIndividual.getFamilyName().equalsIgnoreCase(individual.getFamilyName());
                    assert publishedIndividual.getGivenName() == null;

                }

            });
        });
    }

    @Test
    void givenValidQuery_whenEventFieldsAreExist_thenIndividualListEventMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_INDIVIDUAL_LIST_EVENT + EVENT_FIELDS);
        input.setCallback(CALLBACK_INDIVIDUAL_URL_FOR_LIST + "1");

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
        Individual individual1 = IndividualData.builder().id("1001")
                .href("/api/partyManagement/v4/individual/1001").build();
        individualRepository.save(individual1);
        Individual individual2 = IndividualData.builder().id("1002")
                .href("/api/partyManagement/v4/individual/1002").build();
        individualRepository.save(individual2);
        mvc.perform(
                        get(TestDataUtil.GET_INDIVIDUAL_PATH)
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
                                    filteredOn(record -> record.key().contains(IndividualListEvent.class.getSimpleName()))
                                    .hasSize(1)
                    );

                    Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                        List<String> eventPublishingTestModelList = callQuery(CALLBACK_INDIVIDUAL_URL_FOR_LIST + "1", "POST");
                        assert !eventPublishingTestModelList.isEmpty();
                        for (String eventModel : eventPublishingTestModelList) {
                            final IndividualListEvent individualListEvent = objectMapper.readValue(eventModel, IndividualListEvent.class);
                            assert individualListEvent != null;
                            ObjectMapper objMapper = Squiggly.init(objectMapper.copy(), OrbitantSquigglyFieldFilter.customizeFilter(FILTER_FIELDS, false));
                            assert SquigglyUtils.stringify(objMapper, Arrays.asList(individual1, individual2)).equals(objectMapper
                                    .writeValueAsString(individualListEvent.getEvent().getIndividual()));
                        }
                    });

                });
    }

    @Test
    void givenValidQuery_whenEventFieldsAreNotExist_thenIndividualListEventMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_INDIVIDUAL_LIST_EVENT);
        input.setCallback(CALLBACK_INDIVIDUAL_URL_FOR_LIST + "2");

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
        Individual individual1 = IndividualData.builder().id("1001")
                .href("/api/partyManagement/v4/individual/1001").build();
        individualRepository.save(individual1);
        Individual individual2 = IndividualData.builder().id("1002")
                .href("/api/partyManagement/v4/individual/1002").build();
        individualRepository.save(individual2);
        mvc.perform(
                        get(TestDataUtil.GET_INDIVIDUAL_PATH)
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
                                    filteredOn(record -> record.key().contains(IndividualListEvent.class.getSimpleName()))
                                    .hasSize(1)
                    );

                    Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                        List<String> eventPublishingTestModelList = callQuery(CALLBACK_INDIVIDUAL_URL_FOR_LIST + "2", "POST");
                        assert !eventPublishingTestModelList.isEmpty();
                        for (String eventModel : eventPublishingTestModelList) {
                            final IndividualListEvent individualListEvent = objectMapper.readValue(eventModel, IndividualListEvent.class);
                            assert individualListEvent != null;
                            assert objectMapper.writeValueAsString(Arrays.asList(individual1, individual2)).equals(objectMapper
                                    .writeValueAsString(individualListEvent.getEvent().getIndividual()));
                        }
                    });
                });
    }

    @Test
    void givenValidQuery_whenEventFieldsAreExist_thenIndividualRetrieveEventMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_INDIVIDUAL_RETRIEVE_EVENT + EVENT_FIELDS);
        input.setCallback(CALLBACK_INDIVIDUAL_URL_FOR_RETRIEVE + "1");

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
        Individual individual = IndividualData.builder().id("1001")
                .href("/api/partyManagement/v4/individual/1001").build();
        individualRepository.save(individual);
        mvc.perform(
                get(TestDataUtil.GET_INDIVIDUAL_PATH + "/" + individual.getId())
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
                            record -> record.key().contains(IndividualRetrieveEvent.class.getSimpleName())).hasSize(1));

            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                List<String> eventPublishingTestModelList = callQuery(CALLBACK_INDIVIDUAL_URL_FOR_RETRIEVE + "1", "POST");
                assert !eventPublishingTestModelList.isEmpty();
                for (String eventPublishingTestModel : eventPublishingTestModelList) {
                    final IndividualRetrieveEvent individualRetrieveEvent = objectMapper.readValue(eventPublishingTestModel, IndividualRetrieveEvent.class);
                    assert individualRetrieveEvent != null;
                    assert individualRetrieveEvent.getEvent().getIndividual() != null;
                    ObjectMapper mapper = Squiggly.init(objectMapper.copy(),
                            OrbitantSquigglyFieldFilter.customizeFilter(FILTER_FIELDS, false));
                    assert SquigglyUtils.stringify(mapper, individual).equals(objectMapper
                            .writeValueAsString(individualRetrieveEvent.getEvent().getIndividual()));
                }
            });
        });
    }

    @Test
    void givenValidQuery_whenEventFieldsAreNotExist_thenIndividualRetrieveEventMustReturnSuccess() throws Exception {
        EventSubscriptionInput input = new EventSubscriptionInput();
        input.setQuery(QUERY_INDIVIDUAL_RETRIEVE_EVENT);
        input.setCallback(CALLBACK_INDIVIDUAL_URL_FOR_RETRIEVE + "2");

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
        Individual individual = IndividualData.builder().id("1001")
                .href("/api/partyManagement/v4/individual/1001").build();
        individualRepository.save(individual);
        mvc.perform(
                get(TestDataUtil.GET_INDIVIDUAL_PATH + "/" + individual.getId())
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
                            record -> record.key().contains(IndividualRetrieveEvent.class.getSimpleName())).hasSize(1));

            Awaitility.waitAtMost(30, TimeUnit.SECONDS).untilAsserted(() -> {
                List<String> eventPublishingTestModelList = callQuery(CALLBACK_INDIVIDUAL_URL_FOR_RETRIEVE + "2", "POST");
                assert !eventPublishingTestModelList.isEmpty();
                for (String eventPublishingTestModel : eventPublishingTestModelList) {
                    final IndividualRetrieveEvent individualRetrieveEvent = objectMapper.readValue(eventPublishingTestModel, IndividualRetrieveEvent.class);
                    assert individualRetrieveEvent != null;
                    assert individualRetrieveEvent.getEvent().getIndividual() != null;
                    assert objectMapper.writeValueAsString(individual).equals(objectMapper
                            .writeValueAsString(individualRetrieveEvent.getEvent().getIndividual()));
                }
            });
        });
    }

}