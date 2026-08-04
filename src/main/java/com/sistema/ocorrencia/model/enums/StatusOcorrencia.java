package com.sistema.ocorrencia.model.enums;

public enum StatusOcorrencia {
    ABERTA,
    EM_ANDAMENTO,
    CONCLUIDA,
    CANCELADA;

    public boolean podeTransicionarPara(StatusOcorrencia novoStatus) {
        return switch (this) {
            case ABERTA -> novoStatus == EM_ANDAMENTO || novoStatus == CANCELADA;
            case EM_ANDAMENTO -> novoStatus == CONCLUIDA || novoStatus == CANCELADA;
            case CONCLUIDA, CANCELADA -> false;
        };
    }
}
