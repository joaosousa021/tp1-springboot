package com.tpinfnet.demo.service;

import com.tpinfnet.demo.domain.Aventureiro;
import com.tpinfnet.demo.domain.Classe;
import com.tpinfnet.demo.domain.Companheiro;
import com.tpinfnet.demo.dto.AventureiroRequest;
import com.tpinfnet.demo.dto.CompanheiroRequest;
import com.tpinfnet.demo.exception.RecursoNaoEncontradoException;
import com.tpinfnet.demo.repository.GuildaDatabase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class AventureiroService {

    private final GuildaDatabase database;


    public Aventureiro registrar(AventureiroRequest request) {
        Aventureiro novo = new Aventureiro(null, request.getNome(), request.getClasse(), request.getNivel());
        return database.salvar(novo);
    }

    public PageResult<Aventureiro> listar(Classe classe, Boolean ativo, Integer nivelMinimo, int page, int size) {
        Stream<Aventureiro> stream = database.buscarTodos();

        if (classe != null) stream = stream.filter(a -> a.getClasse() == classe);
        if (ativo != null) stream = stream.filter(a -> a.getAtivo().equals(ativo));
        if (nivelMinimo != null) stream = stream.filter(a -> a.getNivel() >= nivelMinimo);

        List<Aventureiro> filtrados = stream.toList();

        int totalElements = filtrados.size();
        int totalPages = (int) Math.ceil((double) totalElements / size);
        int skip = page * size;

        List<Aventureiro> paginados = filtrados.stream()
                .skip(skip)
                .limit(size)
                .toList();

        return new PageResult<>(paginados, totalElements, page, size, totalPages);
    }

    public Aventureiro buscarPorId(Long id) {
        return database.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aventureiro não encontrado com ID: " + id));
    }

    public Aventureiro atualizar(Long id, AventureiroRequest request) {
        Aventureiro aventureiro = buscarPorId(id);
        aventureiro.atualizarDados(request.getNome(), request.getClasse(), request.getNivel());
        return aventureiro;
    }

    public void encerrarVinculo(Long id) {
        buscarPorId(id).inativar();
    }

    public void recrutarNovamente(Long id) {
        buscarPorId(id).recrutar();
    }

    public void definirCompanheiro(Long id, CompanheiroRequest request) {
        Aventureiro aventureiro = buscarPorId(id);
        Companheiro companheiro = new Companheiro(request.getNome(), request.getEspecie(), request.getLealdade());
        aventureiro.vincularCompanheiro(companheiro);
    }

    public void removerCompanheiro(Long id) {
        buscarPorId(id).removerCompanheiro();
    }

    public record PageResult<T>(List<T> content, int totalElements, int page, int size, int totalPages) {}
}