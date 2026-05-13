# Diagrama de Classes e Justificativas de Design

## Diagrama de Classes

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                                MAIN                                         │
│  - main()                                                                   │
│  - selectCharacter(): Hero                                                  │
│  - selectEnemy(): Hero                                                      │
└─────────────────────────────────┬───────────────────────────────────────────┘
                                  │
                                  ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                              BATTLE                                         │
│  - player: Hero                                                             │
│  - enemy: Hero                                                              │
│  - questionBank: QuestionBank                                               │
│  - roundNumber: int                                                         │
│  - playerScore: int                                                         │
│  - start()                                                                  │
│  - playRound(): boolean                                                     │
│  - isGameOver(): boolean                                                    │
│  - getWinner(): Hero                                                        │
└─────────────────────────────────┬───────────────────────────────────────────┘
                                  │
                    ┌─────────────┴─────────────┐
                    │                           │
                    ▼                           ▼
┌───────────────────────────────┐   ┌───────────────────────────────────────┐
│            HERO               │   │           QUESTIONBANK                 │
│  (abstract)                  │   │  - questions: List<Question>           │
│  - name: String              │   │  - getRandomQuestion(): Question       │
│  - maxHp: int                │   │  - getQuestionByDifficulty(): Question │
│  - currentHp: int            │   └───────────────────────────────────────┘
│  + isAlive(): boolean        │
│  + takeDamage(int)           │               ▲
│  + heal(int)                 │               │
│  + getHpDisplay(): String    │   ┌───────────┴───────────┐
│  # getSpecialAbilityName()   │   │                       │
│  # getSpecialAbilityDesc()   │   ▼                       ▼
└───────────┬─────────────────┘   ┌─────────────────┐   ┌─────────────────┐
            │                      │ MULTIPLECHOICE  │   │   TRUEFALSE     │
    ┌───────┴───────┐              │     QUESTION    │   │    QUESTION     │
    │               │              │ - options       │   │ - statement     │
    ▼               ▼              │ - correctOption │   │ - isTrue        │
┌─────────┐ ┌─────────┐            └─────────────────┘   └─────────────────┘
│ WARRIOR │ │  MAGE   │                     │                       │
├─────────┤ ├─────────┤                     └───────────┬───────────────┘
│ - base  │ │ - base  │                                 │
│ damage=15│ │ damage=20│                                 ▼
└─────────┘ └─────────┘                      ┌─────────────────┐
        │                                   │    QUESTION     │
        ▼                                   │   (abstract)    │
┌─────────┐                                 │ - text          │
│  ROGUE  │                                 │ - difficulty    │
├─────────┤                                 │ - category      │
│ - base  │                                 │ + isCorrect()   │
│ damage=18│                                 │ + getOptions()  │
└─────────┘                                 │ + getCorrect()  │
                                             └─────────────────┘
```

## Justificativas de Design

### 1. Herança vs Composição

**Decisão**: Utilizamos herança para `Hero` e suas subclasses (Warrior, Mage, Rogue), e composição para `Battle` que contém `Hero` e `QuestionBank`.

**Justificativa**:
- A herança é apropriada porque os personagens compartilham comportamento comum (HP, nome, habilidades) mas diferem em implementation (valores de HP, habilidades especiais).
- A composição é mais adequada para `Battle` porque a classe de batalha não precisa herdar de `Hero` ou `Question`, mas sim utilizar esses objetos para implementar a lógica do jogo.

### 2. Classe Abstrata vs Interface

**Decisão**: Utilizamos classes abstratas (`Hero` e `Question`) ao invés de interfaces.

**Justificativa**:
- `Hero` implementa comportamentos concretos como `takeDamage()`, `heal()`, `isAlive()` que são compartilhados por todas as subclasses.
- `Question` também possui implementação comum (`getText()`, `getDifficulty()`, `getCategory()`).
- Classes abstratas permitem um código mais limpo evitando duplicação.

### 3. Acoplamento e Coesão

**Decisão**: `Battle` gerencia o fluxo do jogo enquanto `QuestionBank` é responsável apenas pelo gerenciamento de perguntas.

**Justificativa**:
- Alta coesão: Cada classe tem responsabilidade única (`Hero` = personagem, `Question` = pergunta, `Battle` = lógica de combate).
- Baixo acoplamento: `Battle` depende de `Hero` e `Question` através de abstrações, permitindo mudança de implementação sem impactar outras classes.

### 4. Padrão de Projeto Utilizado

**Strategy Pattern** implícito: As subclasses de `Question` (MultipleChoiceQuestion, TrueFalseQuestion) implementam a mesma interface com algoritmos diferentes para verificar respostas.

### 5. Extensibilidade

O design permite facilmente:
- Adicionar novos tipos de perguntas (basta estender `Question`)
- Adicionar novos personagens (basta estender `Hero`)
- Modificar regras de batalha sem alterar personagens ou perguntas