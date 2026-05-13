# Quiz Battle - Jogo de Perguntas e Batalha

## Descrição

Quiz Battle é um jogo educativo que combina perguntas de quiz com mecânicas de batalha RPG. O jogador deve responder perguntas corretamente para causar dano no adversário, enquantoERRAR resulta em dano ao próprio personagem.

## Estrutura do Projeto

```
/home/wedson/programming/Teste/
├── src/
│   ├── Main.java
│   └── models/
│       ├── Hero.java (classe abstrata)
│       ├── Warrior.java
│       ├── Mage.java
│       ├── Rogue.java
│       ├── Question.java (classe abstrata)
│       ├── MultipleChoiceQuestion.java
│       ├── TrueFalseQuestion.java
│       ├── QuestionBank.java
│       └── Battle.java
├── README.md
└── DIAGRAMA.md
```

## Como Compilar e Executar

### Compilação

```bash
cd src
javac models/*.java Main.java
```

### Execução

```bash
java Main
```

## Regras do Jogo

1. **Escolha seu personagem**: Guerreiro (100 HP), Mago (80 HP) ou Ladino (90 HP)
2. **Responder perguntas**:
   - Resposta correta: Cause 20 de dano ao adversário
   - Resposta errada: Receba 10 de dano
3. **Contra-ataque**: O adversário causa 15 de dano a cada rodada
4. **Vitória**: O jogo termina quando um personagem perde toda a vida

## Personagens

| Personagem | HP | Habilidade Especial |
|-----------|-----|---------------------|
| Guerreiro | 100 | Golpe Poderoso (25 dano extra em críticos) |
| Mago | 80 | Bola de Fogo (30 dano extra em críticos) |
| Ladino | 90 | Golpe nas Costas (20 dano extra com chance de crítico duplo) |

## Tipos de Perguntas

- **Múltipla Escolha**: 4 alternativas
- **Verdadeiro ou Falso**: 2 alternativas

## Critérios de Aceite

- [x] Perguntas são exibidas corretamente
- [x] Respostas são avaliadas corretamente
- [x] Sistema de batalha funciona (HP, rodadas)
- [x] Jogo termina quando um personagem perde toda a vida