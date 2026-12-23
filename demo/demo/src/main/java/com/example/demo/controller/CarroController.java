package com.example.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CarroRequest;
import com.example.demo.dto.CarroResponse;
import com.example.demo.security.UsuarioLogado;
import com.example.demo.service.CarroService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/carros")
public class CarroController {

    private final CarroService service;

    public CarroController(CarroService service) {
        this.service = service;
    }

    @GetMapping
    public Page<CarroResponse> listar(
            @PageableDefault(size = 12, sort = "criadoEm", direction = Sort.Direction.DESC) Pageable pageable) {
        return service.listarCarro(pageable);
    }

    @GetMapping("/{id}")
    public CarroResponse buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarroResponse cadastrarCarro(@Valid @RequestBody CarroRequest request,
            @AuthenticationPrincipal Jwt jwt) {
        return service.cadastrarCarro(request, UsuarioLogado.de(jwt));
    }

    @PutMapping("/{id}")
    public CarroResponse atualizarCarro(@PathVariable Long id, @Valid @RequestBody CarroRequest request,
            @AuthenticationPrincipal Jwt jwt) {
        return service.atualizarCarro(id, request, UsuarioLogado.de(jwt));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarCarro(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        service.excluirCarro(id, UsuarioLogado.de(jwt));
    }
}