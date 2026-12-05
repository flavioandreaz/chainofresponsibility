package com.chainofresponsibility.rule;

import com.chainofresponsibility.domain.StatusNumero;

/**
 * Regra que valida se o número é par.
 */
public class NumeroParRegra extends RegraNumero {

    @Override
    protected StatusNumero aplicar(int numero) {
        return numero % 2 != 0 ? StatusNumero.NAO_PAR : StatusNumero.VALIDO;
    }
}

