package com.sistema.ocorrencia.dto.request;

import com.sistema.ocorrencia.model.enums.StatusOcorrencia;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record OcorrenciaStatusUpdateRequest(
        @NotNull StatusOcorrencia novoStatus,
        @Size(max = 255) String observacao
) {}
