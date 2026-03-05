package com.pia.orbitant.partymanagement.data;

public class EventContextWrapper<U> {
    private final String authToken;
    private final U payload;

    // We need this constructor for JSON deserialization
    public EventContextWrapper() {
        authToken = null;
        payload = null;
    }

    public EventContextWrapper(String authToken, U payload) {
        this.authToken = authToken;
        this.payload = payload;
    }

    public U getPayload() {
        return payload;
    }

    public String getAuthToken() {
        return authToken;
    }
}
