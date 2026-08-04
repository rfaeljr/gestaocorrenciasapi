package com.sistema.ocorrencia.service;

import com.sistema.ocorrencia.dto.request.OcorrenciaCreateRequest;
import com.sistema.ocorrencia.dto.request.OcorrenciaStatusUpdateRequest;
import com.sistema.ocorrencia.dto.response.OcorrenciaResponse;
import com.sistema.ocorrencia.exception.BusinessException;
import com.sistema.ocorrencia.exception.ResourceNotFoundException;
import com.sistema.ocorrencia.mapper.OcorrenciaMapper;
import com.sistema.ocorrencia.model.entity.Ocorrencia;
import com.sistema.ocorrencia.model.enums.StatusOcorrencia;
import com.sistema.ocorrencia.repository.OcorrenciaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OcorrenciaService {

    private final OcorrenciaRepository ocorrenciaRepository;
    private final OcorrenciaMapper ocorrenciaMapper;

    @Transactional
    public OcorrenciaResponse criar(OcorrenciaCreateRequest request) {
        Ocorrencia ocorrencia = ocorrenciaMapper.toEntity(request);
        ocorrencia.adicionarHistorico(null, StatusOcorrencia.ABERTA, "Abertura inicial da ocorrencia");
        
        Ocorrencia salva = ocorrenciaRepository.save(ocorrencia);
        return ocorrenciaMapper.toResponse(salva);
    }

    @Transactional(readOnly = true)
    public Page<OcorrenciaResponse> listarTodos(StatusOcorrencia status, Pageable pageable) {
        Page<Ocorrencia> page = (status != null) 
                ? ocorrenciaRepository.findByStatus(status, pageable)
                : ocorrenciaRepository.findAll(pageable);
        return page.map(ocorrenciaMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public OcorrenciaResponse buscarPorId(Long id) {
        Ocorrencia ocorrencia = buscarEntityPorId(id);
        return ocorrenciaMapper.toResponse(ocorrencia);
    }

    @Transactional
    public OcorrenciaResponse atualizarStatus(Long id, OcorrenciaStatusUpdateRequest request) {
        Ocorrencia ocorrencia = buscarEntityPorId(id);
        StatusOcorrencia statusAtual = ocorrencia.getStatus();
        StatusOcorrencia novoStatus = request.novoStatus();

        if (!statusAtual.podeTransicionarPara(novoStatus)) {
            throw new BusinessException(
                String.format("Transicao invalida de status: de %s para %s", statusAtual, novoStatus)
            );
        }

        ocorrencia.setStatus(novoStatus);
        ocorrencia.adicionarHistorico(statusAtual, novoStatus, request.observacao());

        Ocorrencia atualizada = ocorrenciaRepository.save(ocorrencia);
        return ocorrenciaMapper.toResponse(atualizada);
    }

    private Ocorrencia buscarEntityPorId(Long id) {
        return ocorrenciaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ocorrencia nao encontrada com o ID: " + id));
    }
}
