package com.sistema.ocorrencia.repository;

import com.sistema.ocorrencia.model.entity.Ocorrencia;
import com.sistema.ocorrencia.model.enums.StatusOcorrencia;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Long> {
    Page<Ocorrencia> findByStatus(StatusOcorrencia status, Pageable pageable);
}
