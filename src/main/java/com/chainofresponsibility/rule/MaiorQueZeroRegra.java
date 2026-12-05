package com.chainofresponsibility.rule;

import com.chainofresponsibility.domain.StatusNumero;

/**
 * Regra que valida se o número é estritamente maior que zero.
 */
public class MaiorQueZeroRegra extends RegraNumero {

    @Override
    protected StatusNumero aplicar(int numero) {
        return numero <= 0 ? StatusNumero.NAO_MAIOR_QUE_ZERO : StatusNumero.VALIDO;
    }
}

