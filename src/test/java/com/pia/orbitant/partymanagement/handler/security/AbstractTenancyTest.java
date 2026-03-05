package com.pia.orbitant.partymanagement.handler.security;

import com.pia.orbitant.partymanagement.AbstractTestBase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles("keycloak")
public abstract class AbstractTenancyTest extends AbstractTestBase {

    @Value("${junit.test-realm.token-server-url}")
    protected String testTokenServer;
    @Value("${junit.test-realm.authorized-user}")
    protected String testUsername;
    @Value("${junit.test-realm.authorized-user-password}")
    protected String testSecret;
    @Value("${junit.test-realm.resource}")
    protected String testClientId;
    @Value("${junit.test-realm.client-secret}")
    protected String testClientSecret;
    @Value("${junit.orbitant.token-server-url}")
    protected String orbitantTokenServer;
    @Value("${junit.orbitant.authorized-user}")
    protected String orbitantUsername;
    @Value("${junit.orbitant.authorized-user-password}")
    protected String orbitantSecret;
    @Value("${junit.orbitant.resource}")
    protected String orbitantClientId;
    @Value("${junit.orbitant.client-secret}")
    protected String orbitantClientSecret;

    @Autowired
    protected TestRestTemplate template;

}
