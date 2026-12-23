package com.example.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CarroResponse;
import com.example.demo.dto.UserResponse;
import com.example.demo.security.UsuarioLogado;
import com.example.demo.service.AuthService;
import com.example.demo.service.CarroService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final AuthService authService;
    private final CarroService service;

    public UsuarioController(AuthService authService, CarroService service) {
        this.authService = authService;
        this.service = service;
    }

    @GetMapping("/me")
    public UserResponse me(@AuthenticationPrincipal Jwt jwt) {
        return authService.perfil(UsuarioLogado.de(jwt).id());
    }

    @GetMapping("/me/carros")
    public Page<CarroResponse> meusCarros(@AuthenticationPrincipal Jwt jwt,
            @PageableDefault(size = 12, sort = "criadoEm", direction = Sort.Direction.DESC) org.springframework.data.domain.Pageable pageable) {
        return service.listarDoUsuario(UsuarioLogado.de(jwt).id(), pageable);
        
    }
}
