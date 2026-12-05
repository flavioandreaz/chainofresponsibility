package com.chainofresponsibility.rule;

import com.chainofresponsibility.domain.StatusNumero;

import java.util.Objects;

/**
 * Handler base do padrão Chain of Responsibility para validação de números.
 * Cada regra executa sua verificação e, caso válida, delega para a próxima regra da cadeia.
 */
public abstract class RegraNumero {

    private RegraNumero proxima;

    /**
     * Encadeia a próxima regra a ser executada caso esta seja satisfeita.
     *
     * @param proxima próxima regra na cadeia
     * @return a própria regra encadeada, permitindo encadeamento fluente
     */
    public RegraNumero encadear(RegraNumero proxima) {
        this.proxima = Objects.requireNonNull(proxima, "A proxima regra nao pode ser nula");
        return proxima;
    }

    /**
     * Executa a validação nesta regra e propaga para a próxima se o número for válido.
     *
     * @param numero valor a ser validado
     * @return {@link StatusNumero#VALIDO} se todas as regras passarem, ou o primeiro erro encontrado
     */
    public StatusNumero validar(int numero) {
        StatusNumero status = aplicar(numero);
        if (!status.isValido()) {
            return status;
        }
        return proxima != null ? proxima.validar(numero) : StatusNumero.VALIDO;
    }

    /**
     * Aplica a regra de negócio específica de cada implementação.
     *
     * @param numero valor a ser avaliado
     * @return resultado da avaliação desta regra
     */
    protected abstract StatusNumero aplicar(int numero);
}

