package com.pia.orbitant.partymanagement.authentication;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class AuthenticationTokenStore {

    private final ThreadLocal<String> authToken = new ThreadLocal<>();

    public void saveAuthToken(String token) {
        authToken.set(token);
    }

    public String getAuthToken() {
        return authToken.get();
    }

    public void remove() {
        authToken.remove();
    }
}
