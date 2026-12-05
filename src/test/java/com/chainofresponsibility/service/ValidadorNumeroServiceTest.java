package com.chainofresponsibility.service;

import com.chainofresponsibility.domain.StatusNumero;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidadorNumeroServiceTest {

    private final ValidadorNumeroService service = new ValidadorNumeroService();

    @ParameterizedTest
    @CsvSource({
        "4, VALIDO",
        "10, VALIDO",
        "-2, NAO_MAIOR_QUE_ZERO",
        "0, NAO_MAIOR_QUE_ZERO",
        "-3, NAO_MAIOR_QUE_ZERO",
        "3, NAO_PAR",
        "1, NAO_PAR"
    })
    void deveValidarCadeiaCompleta(int numero, StatusNumero esperado) {
        StatusNumero resultado = service.validar(numero);
        assertEquals(esperado, resultado);
    }

    @Test
    void statusValidoDeveRetornarTrueEmIsValido() {
        assertTrue(StatusNumero.VALIDO.isValido());
        assertFalse(StatusNumero.NAO_MAIOR_QUE_ZERO.isValido());
        assertFalse(StatusNumero.NAO_PAR.isValido());
    }

    @Test
    void deveLancarExcecaoQuandoCadeiaForNula() {
        assertThrows(NullPointerException.class, () -> new ValidadorNumeroService(null));
    }
}

