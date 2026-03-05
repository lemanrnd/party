package com.pia.orbitant.partymanagement.authentication.restfilter;

import com.pia.orbitant.partymanagement.authentication.AuthenticationTokenStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Locale;

@Component
public class AuthenticationTokenStoreFilter implements Filter {

    public static final String HEADER_NAME_AUTHORIZATION = "Authorization";
    private final AuthenticationTokenStore store;

    @Autowired
    public AuthenticationTokenStoreFilter(AuthenticationTokenStore store) {
        this.store = store;
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {
        try {
            String token = extractAuthToken((HttpServletRequest) servletRequest);
            if (token != null) {
                store.saveAuthToken(token);
            }

            if (filterChain != null) {
                filterChain.doFilter(servletRequest, servletResponse);
            }
        } finally {
            store.remove();
        }
    }

    private String extractAuthToken(HttpServletRequest servletRequest) {
        Enumeration<String> tokens = servletRequest.getHeaders(HEADER_NAME_AUTHORIZATION);
        return Collections.list(tokens).stream()
                .filter(x -> x.toLowerCase(Locale.ROOT).startsWith("bearer")).findFirst().orElse(null);
    }
}
