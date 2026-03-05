package com.pia.orbitant.partymanagement.api.event;

import com.pia.orbitant.partymanagement.authentication.AuthenticationTokenStore;
import com.pia.orbitant.partymanagement.authentication.restfilter.AuthenticationTokenStoreFilter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Vector;

import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class AuthenticationTokenStoreFilterTest {

    private AuthenticationTokenStoreFilter authenticationTokenStoreFilter;

    private AuthenticationTokenStore authenticationTokenStore;

    @BeforeEach
    void beforeEach() {
        authenticationTokenStore = new AuthenticationTokenStore();
        authenticationTokenStoreFilter =
                new AuthenticationTokenStoreFilter(authenticationTokenStore);
    }

    @Test
    void whenValidServletRequestWithAuthToken_thenGetAuthToken() throws ServletException, IOException {
        HttpServletRequest httpServletRequest = mock(HttpServletRequest.class);
        Vector<String> tokens = new Vector<>();
        tokens.add("bearer xxx");
        Mockito.when(httpServletRequest.getHeaders("Authorization"))
                .thenReturn(tokens.elements());
        HttpServletResponse httpServletResponse = mock(HttpServletResponse.class);
        FilterChain filterChain = mock(FilterChain.class);
        authenticationTokenStoreFilter.doFilter(httpServletRequest, httpServletResponse, filterChain);

        /*Assertions.assertEquals("bearer xxx",
                authenticationTokenStore.getAuthToken());*/

        //Because of the "finally block" in AuthenticationTokenStoreFilter doFilter() method
        Assertions.assertNull(authenticationTokenStore.getAuthToken());
    }

    @Test
    void whenValidServletRequestWithInvalidAuthToken_thenGetAuthToken() throws ServletException, IOException {
        HttpServletRequest httpServletRequest = mock(HttpServletRequest.class);
        Vector<String> tokens = new Vector<>();
        tokens.add("xxx");
        Mockito.when(httpServletRequest.getHeaders("Authorization"))
                .thenReturn(tokens.elements());
        HttpServletResponse httpServletResponse = mock(HttpServletResponse.class);
        FilterChain filterChain = mock(FilterChain.class);
        authenticationTokenStoreFilter.doFilter(httpServletRequest, httpServletResponse, filterChain);
        Assertions.assertNull(authenticationTokenStore.getAuthToken());
    }

    @Test
    void whenValidServletRequestWithNullFilterChain_thenGetAuthToken() throws ServletException, IOException {
        HttpServletRequest httpServletRequest = mock(HttpServletRequest.class);
        Vector<String> tokens = new Vector<>();
        tokens.add("bearer xxx");
        Mockito.when(httpServletRequest.getHeaders("Authorization"))
                .thenReturn(tokens.elements());
        HttpServletResponse httpServletResponse = mock(HttpServletResponse.class);
        authenticationTokenStoreFilter.doFilter(httpServletRequest, httpServletResponse, null);
        Assertions.assertNull(authenticationTokenStore.getAuthToken());
    }
}
