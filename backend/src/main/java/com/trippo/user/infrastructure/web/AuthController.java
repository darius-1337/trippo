package com.trippo.user.infrastructure.web;

import com.trippo.user.application.AuthUserService;
import com.trippo.user.application.RegisterUserService;
import com.trippo.user.domain.model.User;
import com.trippo.user.infrastructure.security.SessionAuth;
import com.trippo.user.infrastructure.security.SessionUser;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final RegisterUserService registerUserService;
    private final AuthUserService authUserService;
    private final SessionAuth sessionAuth;

    public AuthController(RegisterUserService registerUserService, AuthUserService authUserService, SessionAuth sessionAuth) {
        this.registerUserService = registerUserService;
        this.authUserService = authUserService;
        this.sessionAuth = sessionAuth;
    }

    @GetMapping("/csrf")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void csrf(CsrfToken token) {
        token.getToken();
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public SessionUser register(@Valid @RequestBody RegisterRequest body,
                                HttpServletRequest request, HttpServletResponse response) {
        User user = registerUserService.register(body.name(), body.email(), body.password());

        return sessionAuth.login(user, request, response);
    }

    @PostMapping("/login")
    public SessionUser login(@Valid @RequestBody LoginRequest body,
                             HttpServletRequest request, HttpServletResponse response) {
        User user = authUserService.authenticate(body.email(), body.password());

        return sessionAuth.login(user, request, response);
    }

    @GetMapping("/me")
    public SessionUser me(@AuthenticationPrincipal SessionUser user) {

        return user;
    }

}
