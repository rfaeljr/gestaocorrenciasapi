package com.sistema.ocorrencia.model.entity;

import com.sistema.ocorrencia.model.enums.Prioridade;
import com.sistema.ocorrencia.model.enums.StatusOcorrencia;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_ocorrencia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ocorrencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @Column(length = 50)
    private String categoria;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusOcorrencia status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Prioridade prioridade;

    @CreationTimestamp
    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @UpdateTimestamp
    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;

    @Builder.Default
    @OneToMany(mappedBy = "ocorrencia", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HistoricoStatus> historicos = new ArrayList<>();

    public void adicionarHistorico(StatusOcorrencia deStatus, StatusOcorrencia paraStatus, String observacao) {
        HistoricoStatus historico = HistoricoStatus.builder()
                .ocorrencia(this)
                .statusAnterior(deStatus)
                .statusNovo(paraStatus)
                .observacao(observacao)
                .dataMudanca(LocalDateTime.now())
                .build();
        this.historicos.add(historico);
    }
}
