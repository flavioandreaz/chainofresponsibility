package com.chainofresponsibility.service;

import com.chainofresponsibility.domain.StatusNumero;
import com.chainofresponsibility.rule.MaiorQueZeroRegra;
import com.chainofresponsibility.rule.NumeroParRegra;
import com.chainofresponsibility.rule.RegraNumero;

import java.util.Objects;

/**
 * Serviço responsável por montar e executar a cadeia de validação de números.
 */
public class ValidadorNumeroService {

    private final RegraNumero cadeia;

    public ValidadorNumeroService() {
        this(criarCadeiaPadrao());
    }

    public ValidadorNumeroService(RegraNumero cadeia) {
        this.cadeia = Objects.requireNonNull(cadeia, "A cadeia de regras nao pode ser nula");
    }

    public StatusNumero validar(int numero) {
        return cadeia.validar(numero);
    }

    private static RegraNumero criarCadeiaPadrao() {
        RegraNumero inicio = new MaiorQueZeroRegra();
        inicio.encadear(new NumeroParRegra());
        return inicio;
    }
}

