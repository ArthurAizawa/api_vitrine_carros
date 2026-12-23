package com.example.demo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.CarroRequest;
import com.example.demo.dto.CarroResponse;
import com.example.demo.dto.UsuarioResumo;
import com.example.demo.entity.CarroEntity;
import com.example.demo.entity.UserEntity;
import com.example.demo.exception.ApiException;
import com.example.demo.exception.CarroNaoEncontrado;
import com.example.demo.repository.CarroRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.UsuarioLogado;

@Service
public class CarroService {

    private final CarroRepository repository;
    private final UserRepository userRepository;

    public CarroService(CarroRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public Page<CarroResponse> listarCarro(Pageable pageable) {
        return repository.findAll(pageable).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<CarroResponse> listarDoUsuario(Long usuarioId, Pageable pageable) {
        return repository.findByAnuncianteId(usuarioId, pageable).map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public CarroResponse buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    @Transactional
    public CarroResponse cadastrarCarro(CarroRequest request, UsuarioLogado logado) {
        UserEntity anunciante = userRepository.findById(logado.id())
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Usuário não encontrado"));

        CarroEntity carro = new CarroEntity();
        copiarDados(request, carro);
        carro.setAnunciante(anunciante);
        return toResponse(repository.save(carro));
    }

    @Transactional
    public CarroResponse atualizarCarro(Long id, CarroRequest request, UsuarioLogado logado) {
        CarroEntity carro = buscarEntidade(id);
        verificarPermissao(carro, logado);
        copiarDados(request, carro);
        return toResponse(repository.save(carro));
    }

    @Transactional
    public void excluirCarro(Long id, UsuarioLogado logado) {
        CarroEntity carro = buscarEntidade(id);
        verificarPermissao(carro, logado);
        repository.delete(carro);
    }

    private CarroEntity buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CarroNaoEncontrado(id));
    }

    private void verificarPermissao(CarroEntity carro, UsuarioLogado logado) {
        boolean dono = carro.getAnunciante().getId() == logado.id();
        if (!dono && !logado.admin()) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Você só pode alterar os seus próprios anúncios");
        }
    }

    private void copiarDados(CarroRequest request, CarroEntity carro) {
        carro.setNome(request.nome());
        carro.setMarca(request.marca());
        carro.setPreco(request.preco());
        carro.setAno(request.ano());
        carro.setImgUrl(request.imgUrl());
    }

    private CarroResponse toResponse(CarroEntity carro) {
        UserEntity dono = carro.getAnunciante();
        return new CarroResponse(
                carro.getId(),
                carro.getNome(),
                carro.getMarca(),
                carro.getPreco(),
                carro.getAno(),
                carro.getImgUrl(),
                new UsuarioResumo(dono.getId(), dono.getNome()),
                carro.getCriadoEm());
    }
}