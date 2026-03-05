package com.pia.orbitant.partymanagement.handler.security;

import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.databuilder.request.IndividualCreateData;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.repository.IndividualRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.test.annotation.Rollback;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.Collections;
import java.util.Map;

class IndividualApiControllerTenancyTest extends AbstractTenancyTest {

    @Autowired
    public IndividualRepository individualRepository;

    @AfterEach
    void tearDown() {
        individualRepository.deleteAll();
    }

    @Test
    void whenUnauthorizedUserHasRequested_thenForbiddenMustReturn() throws Exception {
        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .familyName("familyname").givenName("givenname").build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange = template.exchange(TestDataUtil.INDIVIDUAL_API, HttpMethod.POST,
                new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exchange.getStatusCode());
    }

    @Test
    @Rollback
    void whenAuthorizedUserWithDifferentRealm_thenCreatedMustReturn() throws Exception {
        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .familyName("familyname").givenName("givenname").build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("username", testUsername);
        map.add("password", testSecret);
        map.add("client_id", testClientId);
        map.add("grant_type", "password");
        map.add("client_secret", testClientSecret);

        ResponseEntity<Map> tokenResponse = template.exchange(
                testTokenServer, HttpMethod.POST, new HttpEntity<>(map, authHeaders), Map.class);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " + tokenResponse.getBody().get("access_token"));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange = template.exchange(TestDataUtil.INDIVIDUAL_API, HttpMethod.POST,
                new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.CREATED, exchange.getStatusCode());
    }

    @Test
    void whenOrbitantUserHasRequested_thenCreatedMustReturn() throws Exception {
        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .familyName("familyname").givenName("givenname").build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("username", orbitantUsername);
        map.add("password", orbitantSecret);
        map.add("client_id", orbitantClientId);
        map.add("grant_type", "password");
        map.add("client_secret", orbitantClientSecret);

        ResponseEntity<Map> tokenResponse = template.exchange(
                orbitantTokenServer, HttpMethod.POST, new HttpEntity<>(map, authHeaders), Map.class);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " + tokenResponse.getBody().get("access_token"));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange = template.exchange(TestDataUtil.INDIVIDUAL_API, HttpMethod.POST,
                new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.CREATED, exchange.getStatusCode());
    }
}

