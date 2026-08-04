package com.sistema.ocorrencia.service;

import com.sistema.ocorrencia.dto.request.OcorrenciaCreateRequest;
import com.sistema.ocorrencia.dto.request.OcorrenciaStatusUpdateRequest;
import com.sistema.ocorrencia.dto.response.OcorrenciaResponse;
import com.sistema.ocorrencia.exception.BusinessException;
import com.sistema.ocorrencia.exception.ResourceNotFoundException;
import com.sistema.ocorrencia.mapper.OcorrenciaMapper;
import com.sistema.ocorrencia.model.entity.Ocorrencia;
import com.sistema.ocorrencia.model.enums.Prioridade;
import com.sistema.ocorrencia.model.enums.StatusOcorrencia;
import com.sistema.ocorrencia.repository.OcorrenciaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OcorrenciaServiceTest {

    @Mock
    private OcorrenciaRepository ocorrenciaRepository;

    @Mock
    private OcorrenciaMapper ocorrenciaMapper;

    @InjectMocks
    private OcorrenciaService ocorrenciaService;

    @Test
    @DisplayName("Deve criar ocorrencia com sucesso")
    void deveCriarOcorrenciaComSucesso() {
        OcorrenciaCreateRequest request = new OcorrenciaCreateRequest(
                "Falha Servidor", "Indisponivel", "Infra", Prioridade.ALTA
        );

        Ocorrencia entityMapped = Ocorrencia.builder().titulo(request.titulo()).historicos(new ArrayList<>()).build();
        Ocorrencia entitySaved = Ocorrencia.builder().id(1L).titulo(request.titulo()).status(StatusOcorrencia.ABERTA).historicos(new ArrayList<>()).build();
        OcorrenciaResponse response = new OcorrenciaResponse(1L, "Falha Servidor", "Indisponivel", "Infra", StatusOcorrencia.ABERTA, Prioridade.ALTA, LocalDateTime.now(), null, new ArrayList<>());

        when(ocorrenciaMapper.toEntity(request)).thenReturn(entityMapped);
        when(ocorrenciaRepository.save(any(Ocorrencia.class))).thenReturn(entitySaved);
        when(ocorrenciaMapper.toResponse(entitySaved)).thenReturn(response);

        OcorrenciaResponse actual = ocorrenciaService.criar(request);

        assertThat(actual).isNotNull();
        assertThat(actual.id()).isEqualTo(1L);
        verify(ocorrenciaRepository).save(any(Ocorrencia.class));
    }

    @Test
    @DisplayName("Deve lancar excecao ao tentar transicao invalida")
    void deveLancarExcecaoParaTransicaoInvalida() {
        Long id = 1L;
        OcorrenciaStatusUpdateRequest request = new OcorrenciaStatusUpdateRequest(StatusOcorrencia.CONCLUIDA, "Obs");
        Ocorrencia ocorrencia = Ocorrencia.builder().id(id).status(StatusOcorrencia.ABERTA).historicos(new ArrayList<>()).build();

        when(ocorrenciaRepository.findById(id)).thenReturn(Optional.of(ocorrencia));

        assertThatThrownBy(() -> ocorrenciaService.atualizarStatus(id, request))
                .isInstanceOf(BusinessException.class);
    }
}
