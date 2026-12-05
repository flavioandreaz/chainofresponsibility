package com.chainofresponsibility.rule;

import com.chainofresponsibility.domain.StatusNumero;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MaiorQueZeroRegraTest {

    private final MaiorQueZeroRegra regra = new MaiorQueZeroRegra();

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 10, Integer.MAX_VALUE})
    void deveRetornarValidoParaNumerosMaioresQueZero(int numero) {
        assertEquals(StatusNumero.VALIDO, regra.validar(numero));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -2, Integer.MIN_VALUE})
    void deveRetornarNaoMaiorQueZeroParaZeroOuNegativos(int numero) {
        assertEquals(StatusNumero.NAO_MAIOR_QUE_ZERO, regra.validar(numero));
    }

    @Test
    void deveLancarExcecaoAoEncadearRegraNula() {
        assertThrows(NullPointerException.class, () -> regra.encadear(null));
    }
}

