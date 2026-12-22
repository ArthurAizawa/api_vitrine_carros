package com.example.demo.security;

import java.util.List;

import org.springframework.security.oauth2.jwt.Jwt;


public record UsuarioLogado(Long id, boolean admin) {
    public static UsuarioLogado de(Jwt jwt){
        List <String> roles = jwt.getClaimAsStringList("roles");
        return new UsuarioLogado(Long.valueOf(jwt.getSubject()), roles!= null && roles.contains("ADMIN"));
    }
}
