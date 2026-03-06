package com.tpinfnet.demo.dto;

import com.tpinfnet.demo.domain.Aventureiro;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AventureiroDetalheResponse {
    private Long id;
    private String nome;
    private String classe;
    private Integer nivel;
    private Boolean ativo;
    private CompanheiroResponse companheiro;

    public static AventureiroDetalheResponse from(Aventureiro a) {
        CompanheiroResponse comp = a.getCompanheiro() != null
                ? new CompanheiroResponse(a.getCompanheiro().getNome(), a.getCompanheiro().getEspecie().name(), a.getCompanheiro().getLealdade())
                : null;

        return new AventureiroDetalheResponse(
                a.getId(), a.getNome(), a.getClasse().name(), a.getNivel(), a.getAtivo(), comp
        );
    }
}