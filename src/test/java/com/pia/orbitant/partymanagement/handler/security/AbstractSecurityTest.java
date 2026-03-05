package com.pia.orbitant.partymanagement.handler.security;

import com.pia.orbitant.common.core.config.ApplicationProperties;
import com.pia.orbitant.partymanagement.AbstractTestBase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.web.client.TestRestTemplate;

public abstract class AbstractSecurityTest extends AbstractTestBase {

    @Value("${junit.token-server-url}")
    public String authServerUrl;
    @Value("${junit.unprivileged-user}")
    public String unprivilegedUser;
    @Value("${junit.unprivileged-user-password}")
    public String unprivilegedUserPassword;
    @Value("${junit.authorized-user}")
    public String authorizedUser;
    @Value("${junit.authorized-user-password}")
    public String authorizedUserPassword;
    @Value("${keycloak.resource}")
    public String clientId;
    @Value("${keycloak.credentials.secret}")
    public String clientSecret;
    @Autowired
    protected TestRestTemplate template;
    @Autowired
    ApplicationProperties applicationProperties;

}
