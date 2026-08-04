package com.sistema.ocorrencia.mapper;

import com.sistema.ocorrencia.dto.request.OcorrenciaCreateRequest;
import com.sistema.ocorrencia.dto.response.HistoricoStatusResponse;
import com.sistema.ocorrencia.dto.response.OcorrenciaResponse;
import com.sistema.ocorrencia.model.entity.HistoricoStatus;
import com.sistema.ocorrencia.model.entity.Ocorrencia;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OcorrenciaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "ABERTA")
    @Mapping(target = "dataCriacao", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    @Mapping(target = "historicos", ignore = true)
    Ocorrencia toEntity(OcorrenciaCreateRequest request);

    OcorrenciaResponse toResponse(Ocorrencia entity);

    HistoricoStatusResponse toHistoricoResponse(HistoricoStatus entity);
}
