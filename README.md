# Exercícios de fundamentos em Java

Quatro programas de terminal para praticar tipos, condicionais, laços, entrada de dados e formatação. Não são partes de uma aplicação única e não dependem de Spring, banco ou API.

| Programa | O que pratica |
| --- | --- |
| [Main](src/Main.java) | Dados de um filme, médias, conversão de tipos, incremento e conversão de Celsius para Fahrenheit. |
| [Condicional](src/Condicional.java) | Classificação pelo ano e decisão de acesso conforme inclusão e tipo de plano. |
| [Banco](src/Banco.java) | Consulta de saldo, recebimento e transferência em um menu de conta fictícia, sem persistência. |
| [Leitura](src/Leitura.java) | Entrada com `Scanner`, notas até `-1` e uma segunda leitura de avaliações; a média atual reaproveita o acumulador das duas leituras. |

## Como executar

Com JDK 17 ou superior, use a classe principal desejada no IntelliJ ou compile:

```bash
javac -d out src/*.java
java -cp out Main
```

Substitua `Main` por `Banco`, `Condicional` ou `Leitura` para abrir outro exercício. Use somente dados fictícios. As regras e a validação de entradas são demonstrativas.
