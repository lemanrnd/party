package com.pia.orbitant.partymanagement.handler.security;

import com.pia.orbitant.partymanagement.api.request.OrganizationCreate;
import com.pia.orbitant.partymanagement.databuilder.entity.OrganizationData;
import com.pia.orbitant.partymanagement.databuilder.request.OrganizationCreateData;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.organization.Organization;
import com.pia.orbitant.partymanagement.repository.OrganizationRepository;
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

class OrganizationApiControllerSecurityTest extends AbstractSecurityTest {

    @Autowired
    private OrganizationRepository organizationRepository;

    @AfterEach
    void tearDown() {
        organizationRepository.deleteAll();
    }

    @Test
    void postOrganization_withoutAccessToken_returnsUnauthorized() throws Exception {
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder().name("test").build();
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.add("Content-Type", "application/json");

        ResponseEntity<String> exchange =
                template.exchange(
                        TestDataUtil.ORGANIZATION_API, HttpMethod.POST, new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.UNAUTHORIZED, exchange.getStatusCode());
    }


    @Test
    void postOrganization_unprivilegedUser_returnsForbidden() throws Exception {
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder().name("test").build();
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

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
                        TestDataUtil.ORGANIZATION_API, HttpMethod.POST, new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.FORBIDDEN, exchange.getStatusCode());
    }

    @Rollback
    @Test
    void postOrganization_withAuthorizedUser_returnsCreated() throws Exception {
        OrganizationCreate organizationCreate = OrganizationCreateData.validBuilder().name("test").build();
        String requestBody = TestDataUtil.prepareRequestBody(organizationCreate);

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
                        TestDataUtil.ORGANIZATION_API, HttpMethod.POST, new HttpEntity<>(requestBody, headers), String.class);

        Assertions.assertEquals(HttpStatus.CREATED, exchange.getStatusCode());
    }

    @Rollback
    @Test
    void retrieveIOrganization_withAuthorizedUserAndTenancyDisabled_returnOK() {
        applicationProperties.setTenancyEnabled(false);
        Organization organization = OrganizationData.builder().id("1").name("test").tenantId("33").build();
        organizationRepository.save(organization);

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
                        TestDataUtil.ORGANIZATION_API + "/" + organization.getId(), HttpMethod.GET, new HttpEntity<>(headers), String.class);

        Assertions.assertEquals(HttpStatus.OK, exchange.getStatusCode());
        applicationProperties.setTenancyEnabled(true);
    }

    @Rollback
    @Test
    void retrieveOrganization_withAuthorizedUserAndTenancyEnabledAndAdminTenantIdNull_returnOK() {
        Organization organization = OrganizationData.builder().id("1").name("test").tenantId("33").build();
        organizationRepository.save(organization);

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
                        TestDataUtil.ORGANIZATION_API + "/" + organization.getId(), HttpMethod.GET, new HttpEntity<>(headers), String.class);

        Assertions.assertEquals(HttpStatus.OK, exchange.getStatusCode());
    }

    @Rollback
    @Test
    void retrieveOrganization_withAuthorizedUserAndTenancyEnabledAndAdminTenantNotEqualTokenTenantId_returnOK() {
        applicationProperties.setAdminTenantId("22");
        Organization organization = OrganizationData.builder().id("1").name("test").tenantId("33").build();
        organizationRepository.save(organization);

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
                        TestDataUtil.ORGANIZATION_API + "/" + organization.getId(), HttpMethod.GET, new HttpEntity<>(headers), String.class);

        Assertions.assertEquals(HttpStatus.OK, exchange.getStatusCode());
        applicationProperties.setAdminTenantId(null);
    }

    @Rollback
    @Test
    void retrieveOrganization_withAuthorizedUserAndTenancyEnabledAndAdminTenantEqualTokenTenantId_returnOK() {
        applicationProperties.setAdminTenantId("33");
        Organization organization = OrganizationData.builder().id("1").name("test").tenantId("33").build();
        organizationRepository.save(organization);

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
                        TestDataUtil.ORGANIZATION_API + "/" + organization.getId(), HttpMethod.GET, new HttpEntity<>(headers), String.class);

        Assertions.assertEquals(HttpStatus.OK, exchange.getStatusCode());
        applicationProperties.setAdminTenantId(null);
    }

    @Rollback
    @Test
    void retrieveOrganization_withAuthorizedUserAndTenancyEnabledAndDbAndAdminTenantNotEqualTokenTenantId_returnForbidden() {
        applicationProperties.setAdminTenantId("22");
        Organization organization = OrganizationData.builder().id("1").name("test").tenantId("32").build();
        organizationRepository.save(organization);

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
                        TestDataUtil.ORGANIZATION_API + "/" + organization.getId(), HttpMethod.GET, new HttpEntity<>(headers), String.class);

        Assertions.assertEquals(HttpStatus.FORBIDDEN, exchange.getStatusCode());
        applicationProperties.setAdminTenantId(null);
    }

}
