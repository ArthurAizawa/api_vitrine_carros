package com.example.demo.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginRecord;
import com.example.demo.dto.RegistroRequest;
import com.example.demo.dto.TokenResponse;
import com.example.demo.dto.UserResponse;
import com.example.demo.entity.UserEntity;
import com.example.demo.exception.ApiException;
import com.example.demo.repository.UserRepository;

@Service
public class AuthService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(UserRepository repository, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    public UserResponse registrar(RegistroRequest request) {
        String email = request.email().trim().toLowerCase();

        if (repository.existsByEmail(email)) {
            throw new ApiException(HttpStatus.CONFLICT, "Este email já está cadastrado");
        }

        UserEntity usuario = new UserEntity();
        usuario.setNome(request.nome().trim());
        usuario.setEmail(email);
        usuario.setSenhaHash(passwordEncoder.encode(request.senha()));

        return toResponse(repository.save(usuario));
    }

    public TokenResponse login(LoginRecord request){
        UserEntity usuario = repository.findByEmail(request.email().toLowerCase())
                .filter(u -> passwordEncoder.matches((request.senha()), u.getSenhaHash()))
                .orElseThrow(()-> new ApiException(HttpStatus.UNAUTHORIZED, "Email ou senha inválidos"));

        return tokenService.gerar(usuario);
    }

    public UserResponse perfil(Long id){
        return repository.findById(id)
            .map(this::toResponse)
            .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Usuario não encontrado"));
    }

    //converte UserEntity em DTO para nao expor a senha hash
    private UserResponse toResponse(UserEntity u) {
        return new UserResponse(u.getId(), u.getNome(), u.getEmail(), u.getRole());
    }
}
