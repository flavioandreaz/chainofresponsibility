# Chain of Responsibility — Validador de Números

Exemplo didático e estruturado do padrão de projeto **Chain of Responsibility** em Java, aplicado à validação encadeada de números inteiros.

## Estrutura do Projeto

```text
src
├── main/java/com/chainofresponsibility
│   ├── Application.java                  # Ponto de entrada da aplicação
│   ├── domain
│   │   └── StatusNumero.java             # Enum com os possíveis resultados da validação
│   ├── rule
│   │   ├── RegraNumero.java              # Handler abstrato da cadeia (encadeamento e short-circuit)
│   │   ├── MaiorQueZeroRegra.java        # Valida se o número é maior que zero
│   │   └── NumeroParRegra.java           # Valida se o número é par
│   └── service
│       └── ValidadorNumeroService.java   # Monta e executa a cadeia de regras
└── test/java/com/chainofresponsibility
    ├── rule
    │   ├── MaiorQueZeroRegraTest.java
    │   └── NumeroParRegraTest.java
    └── service
        └── ValidadorNumeroServiceTest.java
```

## Como Funciona

Cada regra estende `RegraNumero` e implementa apenas a sua verificação em `aplicar(int)`.
Ao chamar `validar(int)`:

1. A regra atual executa `aplicar(numero)`.
2. Se o retorno não for `StatusNumero.VALIDO`, a cadeia é interrompida imediatamente (*short-circuit*) retornando o erro.
3. Caso seja válido, a validação é delegada para a próxima regra encadeada até o fim da cadeia.

## Como Executar

Pré-requisitos: **Java 21+** e **Maven 3.8+**.

```bash
# Executar os testes unitários
mvn test

# Executar a aplicação
mvn compile exec:java
```

### Saída Esperada

```text
4 -> VALIDO: Numero valido: maior que zero e par
-2 -> NAO_MAIOR_QUE_ZERO: Deve ser maior que zero
3 -> NAO_PAR: Deve ser par
0 -> NAO_MAIOR_QUE_ZERO: Deve ser maior que zero
10 -> VALIDO: Numero valido: maior que zero e par
```
