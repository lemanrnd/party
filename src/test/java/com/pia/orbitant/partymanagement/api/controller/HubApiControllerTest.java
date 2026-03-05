package com.pia.orbitant.partymanagement.api.controller;

import com.pia.orbitant.common.postgresql.entity.EventSubscription;
import com.pia.orbitant.common.postgresql.repository.HubRepository;
import com.pia.orbitant.partymanagement.AbstractTestBase;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import static org.springframework.test.web.servlet.ResultMatcher.matchAll;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class HubApiControllerTest extends AbstractTestBase {

    @Autowired
    private HubRepository hubRepository;

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
        hubRepository.deleteAll();
    }

    @Test
    void givenValidRegisterPayload_whenPostListener_thenCreateListenerSuccessfully()
            throws Exception {
        //given
        String requestPayload = "{\n" +
                " \"callback\": \"http://localhost:3005/listen/create\",\n" +
                " \"query\": \"eventType=IndividualCreateEvent&fields=event.individual.givenName\"\n" + "}";
        // when
        mvc.perform(
                        post(TestDataUtil.POST_LISTENER_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestPayload))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                status().is2xxSuccessful(),
                                jsonPath("$.id").isNotEmpty(),
                                jsonPath("$.callback").isNotEmpty()
                        ));
    }

    @Test
    void givenInvalidRegisterPayloadWithoutAcceptHeader_whenPostListener_thenCreateListenerSuccessfully()
            throws Exception {
        //given
        String requestPayload = "{\n" +
                " \"callback\": \"http://localhost:3005/listen/create\",\n" +
                " \"query\": \"eventType=IndividualCreateEvent&fields=event.individual.givenName\"\n" + "}";
        // when
        mvc.perform(
                        post(TestDataUtil.POST_LISTENER_PATH)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(requestPayload))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_NOT_IMPLEMENTED),
                                status().is5xxServerError()
                        ));
    }

    @Test
    void givenValidUnregisterPayload_whenDeleteListener_thenDeleteListenerSuccessfully()
            throws Exception {
        //given
        EventSubscription eventSubscription = new EventSubscription();
        eventSubscription.setId("1001");
        eventSubscription.setCallback("testCallback");
        hubRepository.save(eventSubscription);

        // when
        mvc.perform(
                        delete(TestDataUtil.DELETE_LISTENER_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_NO_CONTENT),
                                status().is2xxSuccessful()
                        ));
    }

    @Test
    void givenValidUnregisterPayloadWithNonExistListener_whenDeleteListener_thenRejectDelete()
            throws Exception {
        //given

        // when
        mvc.perform(
                        delete(TestDataUtil.DELETE_LISTENER_PATH + "1001")
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_NOT_FOUND),
                                status().is4xxClientError()
                        ));
    }
}
