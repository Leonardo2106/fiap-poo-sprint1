# EcoTrack - Monitoramento de Vegetação em Rodovias

## Sobre o Projeto

O **EcoTrack** é um protótipo em console desenvolvido em Java para simular o monitoramento do crescimento da vegetação em trechos de rodovias.

O objetivo do sistema é apoiar a priorização da roçada em rodovias, permitindo registrar trechos, acompanhar o nível de vegetação e identificar automaticamente quais locais estão em estado crítico para manutenção.

Este projeto faz parte da **Sprint 1 - O Domínio Base**, cujo foco é modelar os principais elementos do problema: o trecho da rodovia e a necessidade de manutenção.

---

## Objetivo da Sprint

Construir um protótipo simples em terminal capaz de:

- Instanciar diferentes trechos de rodovia;
- Registrar níveis simulados de crescimento da vegetação;
- Identificar trechos críticos;
- Demonstrar conceitos de Programação Orientada a Objetos;
- Aplicar encapsulamento para proteger os dados do sistema.

---

## Tecnologias Utilizadas

- Java
- Programação Orientada a Objetos
- Execução via Console/Terminal

---

## Estrutura do Projeto

```text
src/
└── br/
    └── com/
        └── ecotrack/
            ├── main/
            │   └── SistemaPrincipal.java
            └── model/
                └── TrechoRodovia.java
```

---

## Classe `TrechoRodovia`

A classe `TrechoRodovia` representa um trecho específico de uma rodovia monitorado pelo sistema.

Ela possui informações como:

- Nome da rodovia;
- Quilômetro inicial;
- Quilômetro final;
- Nível atual da vegetação em centímetros.

### Atributos

```java
private String nomeRodovia;
private double quilometroInicial;
private double quilometroFinal;
private double nivelVegetacao;
```

Os atributos foram definidos como `private` para garantir o encapsulamento, impedindo que outras partes do sistema alterem diretamente os dados internos da classe.

---

## Construtor

```java
public TrechoRodovia(String nomeRodovia, double quilometroInicial, double quilometroFinal, double nivelVegetacao)
```

O construtor é responsável por criar um novo trecho de rodovia com os dados iniciais necessários.

Exemplo:

```java
TrechoRodovia trecho1 = new TrechoRodovia("BR-101", 10, 15, 12);
```

Esse objeto representa um trecho da rodovia **BR-101**, do quilômetro **10 ao 15**, com vegetação inicial de **12 cm**.

---

## Métodos Principais

### `registrarCrescimento(double taxa)`

Registra o crescimento da vegetação no trecho.

```java
trecho1.registrarCrescimento(5);
```

Se o trecho possuía 12 cm de vegetação, após registrar um crescimento de 5 cm, ele passa a ter 17 cm.

O método também impede valores negativos, evitando inconsistências no sistema.

---

### `estaCritico()`

Verifica se o nível da vegetação atingiu um estado crítico.

```java
public boolean estaCritico() {
    return nivelVegetacao >= 30;
}
```

Neste protótipo, foi considerado que um trecho está crítico quando a vegetação atinge **30 cm ou mais**.

---

### `exibirResumo()`

Retorna um resumo textual do trecho da rodovia.

```java
public String exibirResumo() {
    return "Rodovia: " + nomeRodovia +
            " | KM " + quilometroInicial + " ao " + quilometroFinal +
            " | Vegetação: " + nivelVegetacao + " cm";
}
```

Exemplo de saída:

```text
Rodovia: BR-101 | KM 10.0 ao 15.0 | Vegetação: 17.0 cm
```

---

## Classe `SistemaPrincipal`

A classe `SistemaPrincipal` contém o método `main`, responsável por executar o protótipo no console.

Ela instancia os trechos de rodovia, registra crescimento da vegetação, exibe os dados e executa testes simples de segurança.

Exemplo:

```java
TrechoRodovia trecho1 = new TrechoRodovia("BR-101", 10, 15, 12);
TrechoRodovia trecho2 = new TrechoRodovia("SP-215", 20, 25, 28);

trecho1.registrarCrescimento(5);
trecho2.registrarCrescimento(4);
```

---

## Testes Simples de Segurança

Foram adicionados testes simples diretamente no `main`, sem criação de métodos extras, utilizando `try/catch`.

Esses testes verificam se o sistema bloqueia dados inválidos, como:

- Nome de rodovia vazio;
- Quilômetro inicial negativo;
- Quilômetro final menor que o inicial;
- Nível de vegetação negativo;
- Taxa de crescimento negativa.

Exemplo:

```java
try {
    TrechoRodovia trechoInvalido = new TrechoRodovia("BR-999", 10, 15, -5);
    System.out.println("[FALHA] O sistema aceitou vegetação negativa.");
} catch (IllegalArgumentException erro) {
    System.out.println("[OK] Vegetação negativa bloqueada: " + erro.getMessage());
}
```

Saída esperada:

```text
[OK] Vegetação negativa bloqueada: O nível da vegetação não pode ser negativo.
```

Esses testes ajudam a provar que o código possui validações básicas e protege o domínio contra dados incorretos.

---

## Conceitos de Programação Orientada a Objetos Aplicados

### Classe e Objeto

A classe `TrechoRodovia` é um modelo que define quais informações e comportamentos um trecho de rodovia deve possuir.

Já um objeto é uma instância concreta dessa classe.

Exemplo:

```java
TrechoRodovia trecho1 = new TrechoRodovia("BR-101", 10, 15, 12);
```

Nesse caso, `TrechoRodovia` é a classe, enquanto `trecho1` é um objeto específico criado a partir dela.

---

## Pergunta de Reflexão 1

### Por que `TrechoRodovia` é uma classe e `"BR-116 KM 10 ao 15"` é um objeto?

`TrechoRodovia` é uma classe porque representa um modelo geral de um trecho de rodovia. Ela define quais atributos e comportamentos qualquer trecho deve ter, como nome da rodovia, quilômetro inicial, quilômetro final e nível da vegetação.

Já `"BR-116 KM 10 ao 15"` é um objeto porque representa um caso específico e real desse modelo. Ele possui valores definidos e concretos, como uma rodovia específica, um intervalo de quilômetros e um nível de vegetação.

Em outras palavras, a classe é o molde, e o objeto é algo criado a partir desse molde.

---

## Métodos e Comportamentos

Na Programação Orientada a Objetos, os métodos representam ações que um objeto pode executar.

No projeto, o método `registrarCrescimento` permite que o próprio objeto altere seu estado interno, aumentando o nível da vegetação.

Exemplo:

```java
trecho1.registrarCrescimento(5);
```

Esse comando faz com que o próprio trecho atualize seu nível de vegetação.

---

## Pergunta de Reflexão 2

### Como um método difere de uma função solta em programação estruturada?

Um método pertence a uma classe ou objeto e normalmente trabalha com os dados internos desse objeto. No caso do projeto, `registrarCrescimento` pertence à classe `TrechoRodovia` e altera diretamente o nível de vegetação daquele trecho específico.

Já uma função solta, comum na programação estruturada, não pertence a um objeto. Ela recebe dados, processa e retorna um resultado, mas não está necessariamente ligada a uma entidade do domínio.

A principal diferença é que, na Programação Orientada a Objetos, o comportamento fica junto dos dados que ele modifica, deixando o código mais organizado e próximo do mundo real.

---

## Encapsulamento

O encapsulamento foi aplicado para proteger os dados internos da classe `TrechoRodovia`.

O atributo `nivelVegetacao`, por exemplo, foi definido como `private`, impedindo alterações diretas como:

```java
trecho1.nivelVegetacao = -500;
```

Esse tipo de alteração poderia quebrar completamente a lógica do sistema, pois uma vegetação negativa não existe no mundo real.

---

## Pergunta de Reflexão 3

### Se o `nivelVegetacao` fosse público, que tipo de "quebra" no sistema de previsão da Motiva um programador descuidado poderia causar?

Se o atributo `nivelVegetacao` fosse público, qualquer parte do sistema poderia alterar diretamente seu valor, inclusive para números inválidos, como valores negativos ou exageradamente altos.

Por exemplo:

```java
trecho1.nivelVegetacao = -10;
```

Isso causaria uma inconsistência no sistema, pois não existe vegetação com altura negativa.

Em um sistema real de previsão da Motiva, esse erro poderia gerar:

- Relatórios incorretos;
- Priorização errada dos trechos;
- Falha na identificação de áreas críticas;
- Desperdício de recursos operacionais;
- Decisões erradas sobre envio de equipes de manutenção.

Por isso, o encapsulamento é importante para proteger as regras do domínio e garantir que os dados permaneçam válidos.

---

## Exemplo de Execução

Entrada simulada no código:

```java
TrechoRodovia trecho1 = new TrechoRodovia("BR-101", 10, 15, 12);
TrechoRodovia trecho2 = new TrechoRodovia("SP-215", 20, 25, 28);

trecho1.registrarCrescimento(5);
trecho2.registrarCrescimento(4);
```

Saída esperada:

```text
Rodovia: BR-101 | KM 10.0 ao 15.0 | Vegetação: 17.0 cm
Rodovia: SP-215 | KM 20.0 ao 25.0 | Vegetação: 32.0 cm
O trecho da SP-215 está crítico e precisa de manutenção.

=== TESTES DE SEGURANÇA ===
[OK] Nome vazio bloqueado: O nome da rodovia não pode ser vazio.
[OK] Quilômetro inicial negativo bloqueado: O quilômetro inicial não pode ser negativo.
[OK] Quilômetro final inválido bloqueado: O quilômetro final deve ser maior que o quilômetro inicial.
[OK] Vegetação negativa bloqueada: O nível da vegetação não pode ser negativo.
[OK] Crescimento negativo bloqueado: A taxa de crescimento não pode ser negativa.
```

---

## Clean Code Aplicado

Durante o desenvolvimento, foram aplicadas algumas boas práticas de Clean Code:

- Uso de nomes claros e descritivos;
- Classe com substantivo: `TrechoRodovia`;
- Métodos com verbos de ação: `registrarCrescimento`, `exibirResumo`;
- Atributos privados para proteger o estado interno;
- Validações centralizadas dentro da classe;
- Evitar abreviações confusas;
- Separação entre classe de modelo e classe principal.

---

## Possíveis Melhorias Futuras

Nas próximas sprints, o sistema pode evoluir com:

- Criação da classe `EquipeManutencao`;
- Associação de uma equipe a um trecho crítico;
- Cadastro de múltiplos trechos;
- Priorização automática dos trechos mais críticos;
- Simulação de dados meteorológicos;
- Interface gráfica ou API;
- Persistência em banco de dados;
- Testes unitários com JUnit.

---

## Conclusão

O protótipo desenvolvido demonstra os primeiros conceitos de Programação Orientada a Objetos aplicados a um problema real de manutenção rodoviária.

A classe `TrechoRodovia` representa o domínio base do sistema, permitindo registrar crescimento da vegetação, validar dados e identificar trechos críticos. Além disso, o uso de encapsulamento garante maior segurança e confiabilidade para o sistema.

Esse projeto serve como base para uma solução maior de monitoramento e priorização de roçada em rodovias, contribuindo para uma manutenção mais eficiente, automatizada e inteligente.
