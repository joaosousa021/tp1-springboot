package com.tpinfnet.demo.repository;

import com.tpinfnet.demo.domain.Aventureiro;
import com.tpinfnet.demo.domain.Classe;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.IntStream;
import java.util.stream.Stream;

@Repository
public class GuildaDatabase {
    private final List<Aventureiro> aventureiros = new ArrayList<>();
    private final AtomicLong geradorId = new AtomicLong(1);

    public GuildaDatabase() {
        inicializarBaseDeDados();
    }

    public Aventureiro salvar(Aventureiro aventureiro) {
        Aventureiro novo = new Aventureiro(geradorId.getAndIncrement(), aventureiro.getNome(), aventureiro.getClasse(), aventureiro.getNivel());
        aventureiros.add(novo);
        return novo;
    }

    public Optional<Aventureiro> buscarPorId(Long id) {
        return aventureiros.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    public Stream<Aventureiro> buscarTodos() {
        return aventureiros.stream();
    }

    private void inicializarBaseDeDados() {
        Classe[] classes = Classe.values();
        IntStream.rangeClosed(1, 100).forEach(i -> {
            Classe classeAleatoria = classes[i % classes.length];
            aventureiros.add(new Aventureiro(geradorId.getAndIncrement(), "Aventureiro " + i, classeAleatoria, (i % 20) + 1));
        });
    }
}