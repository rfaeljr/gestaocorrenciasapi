package com.sistema.ocorrencia.controller;

import com.sistema.ocorrencia.dto.request.OcorrenciaCreateRequest;
import com.sistema.ocorrencia.dto.request.OcorrenciaStatusUpdateRequest;
import com.sistema.ocorrencia.dto.response.OcorrenciaResponse;
import com.sistema.ocorrencia.model.enums.StatusOcorrencia;
import com.sistema.ocorrencia.service.OcorrenciaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ocorrencias")
@RequiredArgsConstructor
public class OcorrenciaController {

    private final OcorrenciaService ocorrenciaService;

    @PostMapping
    public ResponseEntity<OcorrenciaResponse> criar(@RequestBody @Valid OcorrenciaCreateRequest request) {
        OcorrenciaResponse response = ocorrenciaService.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<Page<OcorrenciaResponse>> listarTodos(
            @RequestParam(required = false) StatusOcorrencia status,
            @PageableDefault(size = 20, sort = "dataCriacao") Pageable pageable) {
        return ResponseEntity.ok(ocorrenciaService.listarTodos(status, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OcorrenciaResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ocorrenciaService.buscarPorId(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<OcorrenciaResponse> atualizarStatus(
            @PathVariable Long id,
            @RequestBody @Valid OcorrenciaStatusUpdateRequest request) {
        return ResponseEntity.ok(ocorrenciaService.atualizarStatus(id, request));
    }
}
