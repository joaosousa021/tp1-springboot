package com.tpinfnet.demo.domain;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Aventureiro {
    private Long id;
    private String nome;
    private Classe classe;
    private Integer nivel;
    private Boolean ativo;
    private Companheiro companheiro;

    public Aventureiro(Long id, String nome, Classe classe, Integer nivel) {
        this.id = id;
        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
        this.ativo = true;
    }

    public void atualizarDados(String nome, Classe classe, Integer nivel) {
        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
    }

    public void inativar() {
        this.ativo = false;
    }

    public void recrutar() {
        this.ativo = true;
    }

    public void vincularCompanheiro(Companheiro companheiro) {
        this.companheiro = companheiro;
    }

    public void removerCompanheiro() {
        this.companheiro = null;
    }
}