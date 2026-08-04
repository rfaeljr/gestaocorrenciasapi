package com.sistema.ocorrencia.dto.request;

import com.sistema.ocorrencia.model.enums.Prioridade;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record OcorrenciaCreateRequest(
        @NotBlank @Size(max = 100) String titulo,
        @NotBlank String descricao,
        @NotBlank @Size(max = 50) String categoria,
        @NotNull Prioridade prioridade
) {}
