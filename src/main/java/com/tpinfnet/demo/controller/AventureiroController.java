package com.tpinfnet.demo.controller;

import com.tpinfnet.demo.domain.Aventureiro;
import com.tpinfnet.demo.domain.Classe;
import com.tpinfnet.demo.dto.AventureiroDetalheResponse;
import com.tpinfnet.demo.dto.AventureiroRequest;
import com.tpinfnet.demo.dto.AventureiroResumoResponse;
import com.tpinfnet.demo.dto.CompanheiroRequest;
import com.tpinfnet.demo.service.AventureiroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/aventureiros")
@RequiredArgsConstructor
public class AventureiroController {

    private final AventureiroService service;

    @PostMapping
    public ResponseEntity<Void> registrar(@RequestBody @Valid AventureiroRequest request) {
        Aventureiro criado = service.registrar(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(criado.getId())
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @GetMapping
    public ResponseEntity<List<AventureiroResumoResponse>> listar(
            @RequestParam(required = false) Classe classe,
            @RequestParam(required = false) Boolean ativo,
            @RequestParam(required = false) Integer nivelMinimo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (page < 0) page = 0;
        if (size < 1 || size > 50) size = 10;

        var result = service.listar(classe, ativo, nivelMinimo, page, size);

        List<AventureiroResumoResponse> responseList = result.content().stream()
                .map(AventureiroResumoResponse::from)
                .toList();

        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Total-Count", String.valueOf(result.totalElements()));
        headers.add("X-Page", String.valueOf(result.page()));
        headers.add("X-Size", String.valueOf(result.size()));
        headers.add("X-Total-Pages", String.valueOf(result.totalPages()));

        return ResponseEntity.ok().headers(headers).body(responseList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AventureiroDetalheResponse> consultarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(AventureiroDetalheResponse.from(service.buscarPorId(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AventureiroDetalheResponse> atualizar(@PathVariable Long id, @RequestBody @Valid AventureiroRequest request) {
        return ResponseEntity.ok(AventureiroDetalheResponse.from(service.atualizar(id, request)));
    }

    @PatchMapping("/{id}/expulsar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void encerrarVinculo(@PathVariable Long id) {
        service.encerrarVinculo(id);
    }

    @PatchMapping("/{id}/recrutar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void recrutarNovamente(@PathVariable Long id) {
        service.recrutarNovamente(id);
    }

    @PutMapping("/{id}/companheiro")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void definirCompanheiro(@PathVariable Long id, @RequestBody @Valid CompanheiroRequest request) {
        service.definirCompanheiro(id, request);
    }

    @DeleteMapping("/{id}/companheiro")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerCompanheiro(@PathVariable Long id) {
        service.removerCompanheiro(id);
    }
}