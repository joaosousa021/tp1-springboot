package com.tpinfnet.demo.dto;

import com.tpinfnet.demo.domain.Classe;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AventureiroRequest {

    @NotBlank(message = "nome é obrigatório e não pode ser vazio")
    private String nome;

    @NotNull(message = "classe é obrigatória")
    private Classe classe;

    @NotNull(message = "nível é obrigatório")
    @Min(value = 1, message = "nível deve ser maior ou igual a 1")
    private Integer nivel;
}