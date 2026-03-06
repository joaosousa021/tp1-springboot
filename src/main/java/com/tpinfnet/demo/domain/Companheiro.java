package com.tpinfnet.demo.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Companheiro {
    private String nome;
    private Especie especie;
    private Integer lealdade;
}