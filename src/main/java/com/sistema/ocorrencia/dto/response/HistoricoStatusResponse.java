package com.sistema.ocorrencia.dto.response;

import com.sistema.ocorrencia.model.enums.StatusOcorrencia;

import java.time.LocalDateTime;

public record HistoricoStatusResponse(
        Long id,
        StatusOcorrencia statusAnterior,
        StatusOcorrencia statusNovo,
        String observacao,
        LocalDateTime dataMudanca
) {}
