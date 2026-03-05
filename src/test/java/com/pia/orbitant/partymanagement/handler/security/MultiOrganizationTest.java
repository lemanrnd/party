package com.pia.orbitant.partymanagement.handler.security;

import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.databuilder.request.IndividualCreateData;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.repository.IndividualRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.Collections;
import java.util.Map;


@ActiveProfiles("multiorganization")
class MultiOrganizationTest extends AbstractTenancyTest{

    @Autowired
    public IndividualRepository individualRepository;

    @AfterEach
    void tearDown() {
        individualRepository.deleteAll();
    }

    @Autowired
    protected TestRestTemplate template;

    @Value("${junit.multi-organization.test-realm.token-server-url}")
    private String testTokenServer;

    @Value("${junit.multi-organization.test-realm.authorized-user}")
    private String testUsername;

    @Value("${junit.multi-organization.test-realm.authorized-user-password}")
    private String testSecret;

    @Value("${junit.multi-organization.test-realm.resource}")
    private String testClientId;

    @Value("${junit.multi-organization.test-realm.client-secret}")
    private String testClientSecret;

    @Test
    @Rollback
    void whenUnauthorizedUser_thenUnauthorizedMustReturn() throws Exception{
        IndividualCreate individualCreate = IndividualCreateData.validBuilder()
                .familyName("familyname").givenName("givenname").build();
        String requestBody = TestDataUtil.prepareRequestBody(individualCreate);

        HttpHeaders authHeaders = new HttpHeaders();
        authHeaders.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
        map.add("username", testUsername);
        map.add("password", "123456");
        map.add("client_id", testClientId);
        map.add("grant_type", "password");
        map.add("client_secret", testClientSecret);

        ResponseEntity<Map> tokenResponse = template.exchange(
                testTokenServer, HttpMethod.POST, new HttpEntity<>(map, authHeaders), Map.class);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add(HttpHeaders.AUTHORIZATION, "Bearer " + tokenResponse.getBody().get("access_token"));
        headers.add("Content-Type", "application/json");
        headers.add("organizationId", "VDAS");

        ResponseEntity<String> exchange = template.exchange(TestDataUtil.INDIVIDUAL_API, HttpMethod.POST,
                new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exchange.getStatusCode());
    }

    @Test
    @Rollback
    void whenAuthorizedUserWithWrongOrganizationHeader_thenUnauthorizedMustReturn() throws Exception{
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
        headers.add("organizationId", "VYAS123");

        ResponseEntity<String> exchange = template.exchange(TestDataUtil.INDIVIDUAL_API, HttpMethod.POST,
                new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exchange.getStatusCode());
    }

    @Test
    @Rollback
    void whenAuthorizedUserWithoutOrganizationHeader_thenUnauthorizedMustReturn() throws Exception{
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

        Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exchange.getStatusCode());
    }

    @Test
    @Rollback
    void whenAuthorizedUserWithUnauthorizedOrganization_thenUnauthorizedMustReturn() throws Exception {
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
        headers.add("organizationId", "VYAS");

        ResponseEntity<String> exchange = template.exchange(TestDataUtil.INDIVIDUAL_API, HttpMethod.POST,
                new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exchange.getStatusCode());
    }

    @Test
    @Rollback
    void whenAuthorizedUserWithAuthorizedOrganization_thenCreatedMustReturn() throws Exception {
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
        headers.add("organizationId", "VDAS");

        ResponseEntity<String> exchange = template.exchange(TestDataUtil.INDIVIDUAL_API, HttpMethod.POST,
                new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.CREATED, exchange.getStatusCode());
    }
}
