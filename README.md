# Quiz Battle — Jogo de Perguntas e Batalha

## Descrição

Quiz Battle é um jogo educativo que combina perguntas de quiz com mecânicas de batalha RPG.
O jogador responde perguntas para causar dano no adversário, enquanto errar resulta em dano próprio.
A versão 2 expande o jogo com novos tipos de perguntas, habilidades especiais e dificuldade progressiva.

## Estrutura do Projeto

```
src/
├── Main.java
└── models/
    ├── Hero.java                      (classe abstrata)
    ├── Warrior.java                   (Escudo Mágico)
    ├── Mage.java                      (Fúria Total)
    ├── Rogue.java                     (Cura Divina)
    ├── Paladin.java                   (Eliminar Alternativa)  ← NOVO
    ├── Question.java                  (classe abstrata)
    ├── MultipleChoiceQuestion.java
    ├── TrueFalseQuestion.java
    ├── FillInBlankQuestion.java       ← NOVO (completar lacuna + HintProvider)
    ├── TimedMultipleChoiceQuestion.java ← NOVO (tempo limite + TimedQuestion)
    ├── QuestionBank.java              (atualizado — dificuldades 1, 2, 3)
    ├── Battle.java                    (atualizado — habilidades + dificuldade)
    ├── SpecialAbility.java            ← NOVA interface
    ├── TimedQuestion.java             ← NOVA interface
    ├── HintProvider.java              ← NOVA interface
    ├── RemoveWrongOptionAbility.java  ← NOVO
    ├── DoubleDamageAbility.java       ← NOVO
    ├── ShieldAbility.java             ← NOVO
    └── HealAbility.java               ← NOVO
```

## Como Compilar e Executar

```bash
cd src
javac models/*.java Main.java
java Main
```

Requer Java 11 ou superior.

## Novidades da Entrega 2

### Tipos de perguntas (4 tipos)
| Tipo | Classe | Interface |
|------|--------|-----------|
| Múltipla escolha | `MultipleChoiceQuestion` | — |
| Verdadeiro ou Falso | `TrueFalseQuestion` | — |
| Completar lacuna | `FillInBlankQuestion` | `HintProvider` |
| Múltipla escolha com tempo | `TimedMultipleChoiceQuestion` | `TimedQuestion` |

### Habilidades especiais (interface `SpecialAbility`)
| Personagem | Habilidade | Efeito |
|-----------|-----------|--------|
| Guerreiro | Escudo Mágico | Bloqueia o próximo dano (erro ou contra-ataque) |
| Mago | Fúria Total | Dobra dano na próxima resposta correta |
| Ladino | Cura Divina | Recupera 30 HP imediatamente |
| Paladino | Eliminar Alternativa | Remove uma opção errada da próxima pergunta |

### Sistema de dificuldade
| Rodadas | Nível | Dano (acerto) | Dano (erro) |
|---------|-------|---------------|-------------|
| 1–3 | Fácil | 20 | 10 |
| 4–6 | Médio | 30 | 15 |
| 7+ | Difícil | 45 | 20 |

### Regras do jogo
- Escolha seu personagem (Guerreiro, Mago, Ladino ou Paladino)
- Responda perguntas de 4 tipos diferentes
- Use sua habilidade especial uma vez por batalha (tecla H antes da rodada)
- Perguntas com tempo: responda dentro do limite ou perde o turno
- Perguntas de lacuna: peça uma dica digitando D
- O adversário contra-ataca 15 de dano todo turno
- Ganhe zerando o HP do adversário
