package com.tpinfnet.demo.dto;

import com.tpinfnet.demo.domain.Aventureiro;
import com.tpinfnet.demo.domain.Classe;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AventureiroResumoResponse {
    private Long id;
    private String nome;
    private Classe classe;
    private Integer nivel;
    private Boolean ativo;

    public static AventureiroResumoResponse from(Aventureiro a) {
        return new AventureiroResumoResponse(a.getId(), a.getNome(), a.getClasse(), a.getNivel(), a.getAtivo());
    }
}