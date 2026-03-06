package com.tpinfnet.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CompanheiroResponse {
    private String nome;
    private String especie;
    private Integer lealdade;
}