package com.example.demo.controller;


import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserResponse;
import com.example.demo.security.UsuarioLogado;
import com.example.demo.service.AuthService;


@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final AuthService authService;

    public UsuarioController(AuthService authService){
        this.authService = authService;
    }

    @GetMapping("/me")
    public UserResponse me(@AuthenticationPrincipal Jwt jwt){
        return authService.perfil(UsuarioLogado.de(jwt).id());
    }
}
