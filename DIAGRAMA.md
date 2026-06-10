# Diagrama de Classes — Quiz Battle

## Visão Geral

```
              ┌─────────────────────────────────┐
              │          <<interface>>           │
              │         SpecialAbility           │
              │─────────────────────────────────│
              │ + getName(): String              │
              │ + getDescription(): String       │
              │ + activate(Hero, Hero, Battle)   │
              │ + isAvailable(): boolean         │
              └───────────────┬─────────────────┘
            ┌─────────────────┼──────────────────────┐
            ▼                 ▼                       ▼                    ▼
  ┌──────────────┐  ┌──────────────────┐  ┌────────────────┐  ┌────────────────────────┐
  │ ShieldAbility│  │DoubleDamageAbility│  │  HealAbility   │  │RemoveWrongOptionAbility│
  └──────────────┘  └──────────────────┘  └────────────────┘  └────────────────────────┘
        ▲                   ▲                     ▲                      ▲
        │                   │                     │                      │
  ┌─────┴──────┐    ┌───────┴──────┐    ┌─────────┴─────┐     ┌─────────┴──────┐
  │  Warrior   │    │    Mage      │    │    Rogue       │     │    Paladin     │
  │ (100 HP)   │    │  (80 HP)     │    │  (90 HP)       │     │  (120 HP)      │
  └────────────┘    └──────────────┘    └───────────────┘     └────────────────┘
        │                   │                     │                      │
        └───────────────────┴─────────────────────┴──────────────────────┘
                                        ▲
                               ┌────────┴────────┐
                               │   Hero (abstract)│
                               │─────────────────│
                               │ - name           │
                               │ - currentHp      │
                               │ - maxHp          │
                               │─────────────────│
                               │ + takeDamage()   │
                               │ + heal()         │
                               │ + calcularDano() │
                               │ + getSpecialAbility(): SpecialAbility │
                               └─────────────────┘


              ┌─────────────────────────────────┐
              │        <<interface>>             │
              │          TimedQuestion           │
              │─────────────────────────────────│
              │ + getTimeLimit(): int            │
              │ + answeredInTime(long): boolean  │
              └───────────────┬─────────────────┘
                              │ implements
              ┌───────────────▼──────────────────────┐
              │      TimedMultipleChoiceQuestion      │
              └──────────────────────────────────────┘

              ┌─────────────────────────────────┐
              │        <<interface>>             │
              │          HintProvider            │
              │─────────────────────────────────│
              │ + getHint(): String              │
              └───────────────┬─────────────────┘
                              │ implements
              ┌───────────────▼──────────────────┐
              │        FillInBlankQuestion        │
              └───────────────────────────────────┘

              ┌──────────────────────────────────────────┐
              │           Question (abstract)            │
              │──────────────────────────────────────────│
              │ # text, difficulty, category             │
              │──────────────────────────────────────────│
              │ + isCorrect(String): boolean             │
              │ + getOptions(): List<String>             │
              │ + getCorrectAnswer(): String             │
              └──────┬───────────────────────────────────┘
                     │
       ┌─────────────┼───────────────────────────┐
       ▼             ▼                           ▼                       ▼
MultipleChoice  TrueFalse               FillInBlank             TimedMultipleChoice
Question        Question                Question                Question
                                        + HintProvider          + TimedQuestion
```

## Justificativas de Design (Entrega 2)

### 1. Interface `SpecialAbility`
Introduzida para separar o comportamento de habilidade especial da hierarquia de `Hero`.
Cada habilidade (`ShieldAbility`, `DoubleDamageAbility`, `HealAbility`, `RemoveWrongOptionAbility`)
é uma classe independente que implementa a interface, permitindo que `Battle` ative qualquer
habilidade polimorficamente via `SpecialAbility.activate()` — sem saber o tipo concreto.
`Hero` passa a ter `getSpecialAbility(): SpecialAbility` como método abstrato, fazendo com que
cada subclasse injete sua habilidade específica.

### 2. Interfaces `TimedQuestion` e `HintProvider`
Representam capacidades opcionais que certas perguntas possuem. `Battle` verifica com `instanceof`
se a pergunta do turno implementa essas interfaces e, em caso positivo, ativa o comportamento
correspondente (cronômetro ou oferta de dica). Isso evita adicionar esses métodos na classe base
`Question`, mantendo a coesão.

### 3. Polimorfismo em `Battle.getPlayerAnswer()`
O método recebe `Question` (tipo base) e usa `instanceof` apenas para selecionar a forma de
apresentação adequada ao tipo (múltipla escolha, V/F, lacuna, temporizada). O resultado da
resposta e a correção são tratados uniformemente via `question.isCorrect(answer)`, respeitando o
contrato da classe abstrata.

### 4. Sistema de dificuldade progressiva
A dificuldade é calculada em `getCurrentDifficulty()` com base no número da rodada, sem precisar
de estado externo. Os arrays `CORRECT_DAMAGE[]` e `WRONG_DAMAGE[]` indexados pela dificuldade
evitam cadeias de `if/else`, tornando o código extensível.

### 5. Paladino como 4º personagem
Criado para justificar a existência de `RemoveWrongOptionAbility`, que somente faz sentido em
perguntas de múltipla escolha — o Paladino é tematicamente um "sábio" que elimina alternativas,
tornando o design coerente.
