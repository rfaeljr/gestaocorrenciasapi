package com.sistema.ocorrencia.dto.response;

import com.sistema.ocorrencia.model.enums.Prioridade;
import com.sistema.ocorrencia.model.enums.StatusOcorrencia;

import java.time.LocalDateTime;
import java.util.List;

public record OcorrenciaResponse(
        Long id,
        String titulo,
        String descricao,
        String categoria,
        StatusOcorrencia status,
        Prioridade prioridade,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao,
        List<HistoricoStatusResponse> historicos
) {}
