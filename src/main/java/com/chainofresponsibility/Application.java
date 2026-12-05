package com.chainofresponsibility;

import com.chainofresponsibility.domain.StatusNumero;
import com.chainofresponsibility.service.ValidadorNumeroService;

/**
 * Ponto de entrada da aplicação demonstrando a validação de números
 * utilizando o padrão Chain of Responsibility.
 */
public class Application {

    public static void main(String[] args) {
        ValidadorNumeroService validador = new ValidadorNumeroService();

        int[] casos = {4, -2, 3, 0, 10};
        for (int numero : casos) {
            StatusNumero status = validador.validar(numero);
            System.out.println(numero + " -> " + status + ": " + status.mensagem());
        }
    }
}

