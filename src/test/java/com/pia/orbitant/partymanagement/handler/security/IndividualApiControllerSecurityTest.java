package com.pia.orbitant.partymanagement.handler.security;

import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.databuilder.entity.IndividualData;
import com.pia.orbitant.partymanagement.databuilder.request.IndividualCreateData;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.individual.Individual;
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
import java.util.Objects;


class IndividualApiControllerSecurityTest extends AbstractSecurityTest  {

    @Autowired
    private IndividualRepository individualRepository;

    @AfterEach
    void tearDown() {
        individualRepository.deleteAll();
    }

    @Test
    void postIndividual_withoutAccessToken_returnsUnauthorized() throws Exception {
        IndividualCreate individualCreate = IndividualCreateData.validBuilder().familyName("test").build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange =
                template.exchange(
                        TestDataUtil.INDIVIDUAL_API, HttpMethod.POST, new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exchange.getStatusCode());
    }


    @Test
    void postIndividual_unprivilegedUser_returnsForbidden() throws Exception {
        IndividualCreate individualCreate = IndividualCreateData.validBuilder().familyName("test").build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("username", unprivilegedUser);
        map.add("password", unprivilegedUserPassword);
        map.add("client_id", clientId);
        map.add("grant_type", "password");
        map.add("client_secret", clientSecret);

        ResponseEntity<Map> tokenResponse = template.exchange(
                authServerUrl, HttpMethod.POST, new HttpEntity<>(map, authHeaders), Map.class);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " +
                Objects.requireNonNull(tokenResponse.getBody()).get("access_token"));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange =
                template.exchange(
                        TestDataUtil.INDIVIDUAL_API, HttpMethod.POST, new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.FORBIDDEN, exchange.getStatusCode());
    }

    @Rollback
    @Test
    void postIndividual_withAuthorizedUser_returnsCreated() throws Exception {
        IndividualCreate individualCreate = IndividualCreateData.validBuilder().familyName("test").build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("username", authorizedUser);
        map.add("password", authorizedUserPassword);
        map.add("client_id", clientId);
        map.add("grant_type", "password");
        map.add("client_secret", clientSecret);

        ResponseEntity<Map> tokenResponse = template.exchange(
                authServerUrl, HttpMethod.POST, new HttpEntity<>(map, authHeaders), Map.class);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " +
                Objects.requireNonNull(tokenResponse.getBody()).get("access_token"));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange =
                template.exchange(
                        TestDataUtil.INDIVIDUAL_API, HttpMethod.POST, new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.CREATED, exchange.getStatusCode());
    }

    @Rollback
    @Test
    void retrieveIndividual_withAuthorizedUserAndTenancyDisabled_returnOK() {
        applicationProperties.setTenancyEnabled(false);
        Individual individual = IndividualData.builder().id("1").familyName("test").tenantId("33").build();
        individualRepository.save(individual);

        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("username", authorizedUser);
        map.add("password", authorizedUserPassword);
        map.add("client_id", clientId);
        map.add("grant_type", "password");
        map.add("client_secret", clientSecret);

        ResponseEntity<Map> tokenResponse = template.exchange(
                authServerUrl, HttpMethod.POST, new HttpEntity<>(map, authHeaders), Map.class);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " +
                Objects.requireNonNull(tokenResponse.getBody()).get("access_token"));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange =
                template.exchange(
                        TestDataUtil.INDIVIDUAL_API + "/" + individual.getId(), HttpMethod.GET, new HttpEntity<>(headers), String.class);

        Assertions.assertEquals(HttpStatus.OK, exchange.getStatusCode());
        applicationProperties.setTenancyEnabled(true);
    }

    @Rollback
    @Test
    void retrieveIndividual_withAuthorizedUserAndTenancyEnabledAndAdminTenantIdNull_returnOK() {
        Individual individual = IndividualData.builder().id("1").familyName("test").tenantId("33").build();
        individualRepository.save(individual);

        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("username", authorizedUser);
        map.add("password", authorizedUserPassword);
        map.add("client_id", clientId);
        map.add("grant_type", "password");
        map.add("client_secret", clientSecret);

        ResponseEntity<Map> tokenResponse = template.exchange(
                authServerUrl, HttpMethod.POST, new HttpEntity<>(map, authHeaders), Map.class);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " +
                Objects.requireNonNull(tokenResponse.getBody()).get("access_token"));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange =
                template.exchange(
                        TestDataUtil.INDIVIDUAL_API + "/" + individual.getId(), HttpMethod.GET, new HttpEntity<>(headers), String.class);

        Assertions.assertEquals(HttpStatus.OK, exchange.getStatusCode());
    }

    @Rollback
    @Test
    void retrieveIndividual_withAuthorizedUserAndTenancyEnabledAndAdminTenantNotEqualTokenTenantId_returnOK() {
        applicationProperties.setAdminTenantId("22");
        Individual individual = IndividualData.builder().id("1").familyName("test").tenantId("33").build();
        individualRepository.save(individual);

        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("username", authorizedUser);
        map.add("password", authorizedUserPassword);
        map.add("client_id", clientId);
        map.add("grant_type", "password");
        map.add("client_secret", clientSecret);

        ResponseEntity<Map> tokenResponse = template.exchange(
                authServerUrl, HttpMethod.POST, new HttpEntity<>(map, authHeaders), Map.class);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " +
                Objects.requireNonNull(tokenResponse.getBody()).get("access_token"));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange =
                template.exchange(
                        TestDataUtil.INDIVIDUAL_API + "/" + individual.getId(), HttpMethod.GET, new HttpEntity<>(headers), String.class);

        Assertions.assertEquals(HttpStatus.OK, exchange.getStatusCode());
        applicationProperties.setAdminTenantId(null);
    }

    @Rollback
    @Test
    void retrieveIndividual_withAuthorizedUserAndTenancyEnabledAndAdminTenantEqualTokenTenantId_returnOK() {
        applicationProperties.setAdminTenantId("33");
        Individual individual = IndividualData.builder().id("1").familyName("test").tenantId("33").build();
        individualRepository.save(individual);

        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("username", authorizedUser);
        map.add("password", authorizedUserPassword);
        map.add("client_id", clientId);
        map.add("grant_type", "password");
        map.add("client_secret", clientSecret);

        ResponseEntity<Map> tokenResponse = template.exchange(
                authServerUrl, HttpMethod.POST, new HttpEntity<>(map, authHeaders), Map.class);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " +
                Objects.requireNonNull(tokenResponse.getBody()).get("access_token"));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange =
                template.exchange(
                        TestDataUtil.INDIVIDUAL_API + "/" + individual.getId(), HttpMethod.GET, new HttpEntity<>(headers), String.class);

        Assertions.assertEquals(HttpStatus.OK, exchange.getStatusCode());
        applicationProperties.setAdminTenantId(null);
    }

    @Rollback
    @Test
    void retrieveIndividual_withAuthorizedUserAndTenancyEnabledAndDbAndAdminTenantNotEqualTokenTenantId_returnForbidden() {
        applicationProperties.setAdminTenantId("22");
        Individual individual = IndividualData.builder().id("1").familyName("test").tenantId("32").build();
        individualRepository.save(individual);

        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("username", authorizedUser);
        map.add("password", authorizedUserPassword);
        map.add("client_id", clientId);
        map.add("grant_type", "password");
        map.add("client_secret", clientSecret);

        ResponseEntity<Map> tokenResponse = template.exchange(
                authServerUrl, HttpMethod.POST, new HttpEntity<>(map, authHeaders), Map.class);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " +
                Objects.requireNonNull(tokenResponse.getBody()).get("access_token"));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange =
                template.exchange(
                        TestDataUtil.INDIVIDUAL_API + "/" + individual.getId(), HttpMethod.GET, new HttpEntity<>(headers), String.class);

        Assertions.assertEquals(HttpStatus.FORBIDDEN, exchange.getStatusCode());
        applicationProperties.setAdminTenantId(null);
    }

}
