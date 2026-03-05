package com.pia.orbitant.partymanagement.config;

import com.pia.orbitant.common.core.util.TokenFieldExtractor;
import org.keycloak.KeycloakSecurityContext;
import org.keycloak.representations.AccessToken;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;

@Component
public class KeycloakTokenFieldExtractor implements TokenFieldExtractor {

    @Override
    public String extract(HttpServletRequest request, String fieldName) {
        KeycloakSecurityContext securityContext = ((KeycloakSecurityContext) request
                .getAttribute(KeycloakSecurityContext.class.getName()));
        if (securityContext != null) {
            AccessToken accessToken = securityContext.getToken();
            if (accessToken.getOtherClaims().get(fieldName) instanceof String) {
                return (String) accessToken.getOtherClaims().get(fieldName);
            }
        }
        return null;
    }
}

