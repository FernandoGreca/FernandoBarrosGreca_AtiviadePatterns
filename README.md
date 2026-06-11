# Atividade de Design Patterns

Este repositório foi desenvolvido como parte de uma atividade da faculdade, com o objetivo de demonstrar a implementação prática de três padrões de projeto utilizando Java.

A proposta é apresentar exemplos simples e objetivos que ajudem a entender como cada Design Pattern pode ser aplicado para resolver problemas comuns de desenvolvimento de software.

## Patterns implementados

### Builder

Local: `builder/`

Demonstra a construção de objetos complexos passo a passo. O exemplo monta diferentes tipos de computadores personalizados usando a classe `ComputadorBuilder`.

Arquivos principais:

* `Computador.java`
* `ComputadorBuilder.java`
* `Main.java`

### Composite

Local: `composite/`

Demonstra a representação de estruturas hierárquicas em formato de árvore. O exemplo simula um sistema de arquivos com pastas e arquivos, permitindo calcular tamanhos e exibir a estrutura completa de forma uniforme.

Arquivos principais:

* `FileSystemComponent.java`
* `File.java`
* `Directory.java`
* `SizeFormatter.java`
* `Main.java`

### Strategy

Local: `strategy/`

Demonstra a troca de algoritmos em tempo de execução. O exemplo aplica diferentes estratégias de desconto em um carrinho de compras.

Arquivos principais:

* `DiscountStrategy.java`
* `NoDiscount.java`
* `PercentageDiscount.java`
* `FixedDiscount.java`
* `Cart.java`
* `Main.java`

## Estrutura do projeto

```text
.
├── builder/
│   ├── builder.md
│   ├── Computador.java
│   ├── ComputadorBuilder.java
│   └── Main.java
├── composite/
│   ├── composite.md
│   ├── Directory.java
│   ├── File.java
│   ├── FileSystemComponent.java
│   ├── SizeFormatter.java
│   └── Main.java
└── strategy/
    ├── strategy.md
    ├── Cart.java
    ├── DiscountStrategy.java
    ├── FixedDiscount.java
    ├── NoDiscount.java
    ├── PercentageDiscount.java
    └── Main.java
```

## Como executar

Entre na pasta do pattern desejado, compile os arquivos Java e execute a classe `Main`.

Exemplo com o Builder:

```bash
cd builder
javac *.java
java Main
```

Exemplo com o Composite:

```bash
cd composite
javac *.java
java Main
```

Exemplo com o Strategy:

```bash
cd strategy
javac *.java
java Main
```

## Objetivo acadêmico

Este repositório tem finalidade educacional e foi criado para registrar o desenvolvimento da atividade, demonstrando o entendimento e a aplicação dos padrões Builder, Composite e Strategy em cenários práticos.
