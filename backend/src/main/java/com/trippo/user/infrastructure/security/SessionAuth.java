package com.trippo.user.infrastructure.security;

import com.trippo.user.domain.model.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SessionAuth {

    private final SecurityContextRepository contextRepository;

    public SessionAuth(SecurityContextRepository contextRepository) {
        this.contextRepository = contextRepository;
    }

    public SessionUser login(User user, HttpServletRequest request, HttpServletResponse response) {
        if (request.getSession(false) != null) {
            request.changeSessionId();
        }

        SessionUser main = new SessionUser(user.id(), user.name(), user.email());
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(UsernamePasswordAuthenticationToken.authenticated(
                main, null, List.of(new SimpleGrantedAuthority("ROLE_USER"))
        ));
        SecurityContextHolder.setContext(context);
        contextRepository.saveContext(context, request, response);

        return main;
    }
}
