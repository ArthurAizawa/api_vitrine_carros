package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.CarroRequest;
import com.example.demo.dto.CarroResponse;
import com.example.demo.entity.CarroEntity;
import com.example.demo.exception.CarroNaoEncontrado;
import com.example.demo.repository.CarroRepository;

@Service
public class CarroService {

    private final CarroRepository repository;

    public CarroService(CarroRepository repository) {
        this.repository = repository;
    }

    public List<CarroResponse> listarCarro() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public CarroResponse buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    public CarroResponse cadastrarCarro(CarroRequest request) {
        CarroEntity carro = new CarroEntity();
        copiarDados(request, carro);
        return toResponse(repository.save(carro));
    }

    public CarroResponse atualizarCarro(Long id, CarroRequest request) {
        CarroEntity carro = buscarEntidade(id);
        copiarDados(request, carro);
        return toResponse(repository.save(carro));
    }

    public void excluirCarro(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private CarroEntity buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CarroNaoEncontrado(id));
    }

    private void copiarDados(CarroRequest request, CarroEntity carro) {
        carro.setNome(request.nome());
        carro.setMarca(request.marca());
        carro.setPreco(request.preco());
        carro.setAno(request.ano());
        carro.setImgUrl(request.imgUrl());
    }

    private CarroResponse toResponse(CarroEntity carro) {
        return new CarroResponse(
                carro.getId(),
                carro.getNome(),
                carro.getMarca(),
                carro.getPreco(),
                carro.getAno(),
                carro.getImgUrl());
    }
}