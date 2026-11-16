package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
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
    public List<CarroResponse> listar() {
        return service.listarCarro();
    }

    @GetMapping("/{id}")
    public CarroResponse buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarroResponse cadastrarCarro(@Valid  @RequestBody CarroRequest request) {
        return service.cadastrarCarro(request);
    }

    @PutMapping("/{id}")
    public CarroResponse atualizarCarro(@Valid @PathVariable Long id, @RequestBody CarroRequest request) {
        return service.atualizarCarro(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarCarro(@PathVariable Long id) {
        service.excluirCarro(id);
    }
}