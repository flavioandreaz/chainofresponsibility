package com.chainofresponsibility.domain;

/**
 * Representa o resultado da validação de um número na cadeia de regras.
 */
public enum StatusNumero {

    VALIDO("Numero valido: maior que zero e par"),
    NAO_MAIOR_QUE_ZERO("Deve ser maior que zero"),
    NAO_PAR("Deve ser par");

    private final String mensagem;

    StatusNumero(String mensagem) {
        this.mensagem = mensagem;
    }

    public String mensagem() {
        return mensagem;
    }

    public boolean isValido() {
        return this == VALIDO;
    }
}

