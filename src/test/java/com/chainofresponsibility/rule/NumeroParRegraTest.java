package com.chainofresponsibility.rule;

import com.chainofresponsibility.domain.StatusNumero;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumeroParRegraTest {

    private final NumeroParRegra regra = new NumeroParRegra();

    @ParameterizedTest
    @ValueSource(ints = {-4, -2, 0, 2, 4, 10})
    void deveRetornarValidoParaNumerosPares(int numero) {
        assertEquals(StatusNumero.VALIDO, regra.validar(numero));
    }

    @ParameterizedTest
    @ValueSource(ints = {-3, -1, 1, 3, 9})
    void deveRetornarNaoParParaNumerosImpares(int numero) {
        assertEquals(StatusNumero.NAO_PAR, regra.validar(numero));
    }
}

