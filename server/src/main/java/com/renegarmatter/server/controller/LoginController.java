package com.renegarmatter.server.controller;

import com.renegarmatter.server.dto.RegisterRequest;
import com.renegarmatter.server.dto.RegisterResponse;
import com.renegarmatter.server.dto.UserDto;
import com.renegarmatter.server.model.Role;
import com.renegarmatter.server.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.EnumSet;
import java.util.Set;

@RestController
@RequiredArgsConstructor
public class LoginController {

    private final UserService userService;

    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContextRepository;



    @PostMapping("/login")
    public ResponseEntity<Void> login(@RequestBody LoginRequest loginRequest,
                                      HttpServletRequest request,
                                      HttpServletResponse response) {

        Authentication authenticationRequest =
                UsernamePasswordAuthenticationToken.unauthenticated(
                        loginRequest.username,
                        loginRequest.password
                );

        Authentication authenticationResponse =
                this.authenticationManager.authenticate(authenticationRequest);

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authenticationResponse);
        SecurityContextHolder.setContext(context);

        securityContextRepository.saveContext(context, request, response);

        return ResponseEntity.ok().build();
    }

    public record LoginRequest(String username, String password){};

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest registerRequest,
                                                     HttpServletRequest request,
                                                     HttpServletResponse response) {
        String username = registerRequest.username();
        String password = registerRequest.password();

        if (password == null || !password.matches("\\d{4}"))
            throw new IllegalArgumentException("A senha deve ter exatamente 4 dígitos numéricos");

        if (username == null || !username.matches("\\p{L}+"))
            throw new IllegalArgumentException("O nome de usuário deve conter apenas letras");

        if(userService.userExists(username))
            throw new IllegalArgumentException("Esse nome de usuário já está cadastrado");

        Set<Role> roles = userService.adminExists() ?
                EnumSet.allOf(Role.class) : EnumSet.of(Role.CASHIER);
        UserDto saved = userService.create(username, roles, password);

        return ResponseEntity.ok(new RegisterResponse(saved.getUserCode()));
    }

}
