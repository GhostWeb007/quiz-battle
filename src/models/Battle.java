package models;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Battle {
    private static final int[] CORRECT_DAMAGE = {0, 20, 30, 45};
    private static final int[] WRONG_DAMAGE   = {0, 10, 15, 20};
    private static final int ENEMY_DAMAGE = 15;

    private Hero player;
    private Hero enemy;
    private QuestionBank questionBank;
    private int roundNumber;
    private int playerScore;
    private Scanner scanner;


    private boolean eliminateOptionPending = false;
    private DoubleDamageAbility doubleDamageRef = null;
    private ShieldAbility shieldRef = null;

    public Battle(Hero player, Hero enemy, Scanner sharedScanner) {
        this.player = player;
        this.enemy = enemy;
        this.questionBank = new QuestionBank();
        this.roundNumber = 0;
        this.playerScore = 0;
        this.scanner = sharedScanner;


        SpecialAbility ability = player.getSpecialAbility();
        if (ability instanceof DoubleDamageAbility) doubleDamageRef = (DoubleDamageAbility) ability;
        if (ability instanceof ShieldAbility)       shieldRef = (ShieldAbility) ability;
    }


    private int getCurrentDifficulty() {
        if (roundNumber <= 3) return 1;
        if (roundNumber <= 6) return 2;
        return 3;
    }

    private String difficultyLabel(int d) {
        switch (d) {
            case 1: return "FÁCIL";
            case 2: return "MÉDIO";
            case 3: return "DIFÍCIL";
            default: return "?";
        }
    }

    private void displayStatus() {
        int diff = getCurrentDifficulty();
        System.out.println("\n" + "=".repeat(55));
        System.out.printf("  RODADA %d  |  Dificuldade: %s  |  Acertos: %d%n",
                roundNumber, difficultyLabel(diff), playerScore);
        System.out.println("=".repeat(55));
        System.out.println(player.getHpDisplay());
        System.out.println(enemy.getHpDisplay());
        System.out.println("-".repeat(55));
        System.out.printf("  Dano por acerto: %d  |  Dano por erro: %d%n",
                CORRECT_DAMAGE[diff], WRONG_DAMAGE[diff]);
    }


    private void offerSpecialAbility() {
        SpecialAbility ability = player.getSpecialAbility();
        if (!ability.isAvailable()) return;

        System.out.println("\n--- Habilidade Especial Disponível ---");
        System.out.printf("  [H] %s — %s%n", ability.getName(), ability.getDescription());
        System.out.print("Usar habilidade antes desta rodada? (H = sim, ENTER = não): ");
        String input = scanner.nextLine().trim().toUpperCase();

        if (input.equals("H")) {
            String result = ability.activate(player, enemy, this);
            System.out.println("\n>>> " + result);


            if (ability instanceof RemoveWrongOptionAbility) {
                eliminateOptionPending = true;
            }
        }
    }


    private String getPlayerAnswer(Question question) {
        System.out.println("\nPergunta [" + question.getCategory() + "]: " + question.getText());
        System.out.println("-".repeat(40));

        if (question instanceof TimedMultipleChoiceQuestion) {
            return handleTimedMultipleChoice((TimedMultipleChoiceQuestion) question);
        } else if (question instanceof MultipleChoiceQuestion) {
            return handleMultipleChoice((MultipleChoiceQuestion) question);
        } else if (question instanceof TrueFalseQuestion) {
            return handleTrueFalse((TrueFalseQuestion) question);
        } else if (question instanceof FillInBlankQuestion) {
            return handleFillInBlank((FillInBlankQuestion) question);
        }
        System.out.print("Sua resposta: ");
        return scanner.nextLine().trim();
    }

    private List<String> applyEliminateOption(List<String> options, String correct) {
        if (!eliminateOptionPending) return options;
        eliminateOptionPending = false;

        List<String> mutable = new ArrayList<>(options);
        for (int i = 0; i < mutable.size(); i++) {
            if (!mutable.get(i).equalsIgnoreCase(correct)) {
                System.out.println("[Eliminar Alternativa] Opção removida: " + mutable.get(i));
                mutable.remove(i);
                break;
            }
        }
        return mutable;
    }

    private String handleMultipleChoice(MultipleChoiceQuestion question) {
        List<String> options = applyEliminateOption(question.getOptions(), question.getCorrectAnswer());
        printNumberedOptions(options);
        return pickFromOptions(options);
    }

    private String handleTimedMultipleChoice(TimedMultipleChoiceQuestion question) {
        List<String> options = applyEliminateOption(question.getOptions(), question.getCorrectAnswer());
        System.out.printf("Você tem %d segundo(s) para responder!%n", question.getTimeLimit());
        printNumberedOptions(options);

        long start = System.currentTimeMillis();
        String chosen = pickFromOptions(options);
        long elapsed = System.currentTimeMillis() - start;

        if (!question.answeredInTime(elapsed)) {
            System.out.println("[TEMPO ESGOTADO!] Você demorou " + (elapsed / 1000) + "s. Resposta anulada!");
            return "__TIMEOUT__";
        }
        System.out.printf("[Respondido em %.1fs]%n", elapsed / 1000.0);
        return chosen;
    }

    private String handleTrueFalse(TrueFalseQuestion question) {
        System.out.println("  1. Verdadeiro");
        System.out.println("  2. Falso");
        while (true) {
            try {
                System.out.print("\nDigite 1 (Verdadeiro) ou 2 (Falso): ");
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice == 1) return "Verdadeiro";
                if (choice == 2) return "Falso";
                System.out.println("Opção inválida.");
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private String handleFillInBlank(FillInBlankQuestion question) {
        System.out.println("  (Digite a palavra ou frase que completa a lacuna)");
        System.out.print("  Deseja uma dica? (D = sim, ENTER = não): ");
        String opt = scanner.nextLine().trim().toUpperCase();
        if (opt.equals("D")) {
            System.out.println("  Dica: " + question.getHint());
        }
        System.out.print("Sua resposta: ");
        return scanner.nextLine().trim();
    }

    private void printNumberedOptions(List<String> options) {
        for (int i = 0; i < options.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + options.get(i));
        }
    }

    private String pickFromOptions(List<String> options) {
        while (true) {
            try {
                System.out.print("\nDigite o número da sua resposta: ");
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 1 && choice <= options.size()) return options.get(choice - 1);
                System.out.println("Opção inválida.");
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            }
        }
    }


    private void processAnswer(String playerAnswer, Question question) {
        int diff = getCurrentDifficulty();

        if (playerAnswer.equals("__TIMEOUT__")) {
            applyWrongAnswerDamage(diff);
            return;
        }

        if (question.isCorrect(playerAnswer)) {
            int baseDamage = CORRECT_DAMAGE[diff];

            if (doubleDamageRef != null && doubleDamageRef.isActive()) {
                baseDamage *= 2;
                doubleDamageRef.consume();
                System.out.println("[Fúria Total ativada!] Dano dobrado!");
            }

            int dano = player.calcularDano(baseDamage);
            enemy.takeDamage(dano);
            playerScore++;

            if (dano > CORRECT_DAMAGE[diff] * (doubleDamageRef != null ? 1 : 1)) {
                System.out.printf("%n[GOLPE CRÍTICO!] Você causou %d de dano em %s!%n", dano, enemy.getName());
            } else {
                System.out.printf("%n[CORRETO!] Você causou %d de dano em %s!%n", dano, enemy.getName());
            }
        } else {
            System.out.printf("%n[ERRADO!] A resposta correta era: %s%n", question.getCorrectAnswer());
            applyWrongAnswerDamage(diff);
        }
    }

    private void applyWrongAnswerDamage(int diff) {
        int damage = WRONG_DAMAGE[diff];

        if (shieldRef != null && shieldRef.isActive()) {
            shieldRef.consume();
            System.out.printf("[Escudo Mágico] Bloqueou %d de dano!%n", damage);
        } else {
            player.takeDamage(damage);
            System.out.printf("Você recebeu %d de dano por errar!%n", damage);
        }
    }

    public boolean isGameOver() {
        return !player.isAlive() || !enemy.isAlive();
    }

    public Hero getWinner() {
        if (!player.isAlive()) return enemy;
        if (!enemy.isAlive()) return player;
        return null;
    }

    public boolean playRound() {
        roundNumber++;
        displayStatus();
        offerSpecialAbility();

        int diff = getCurrentDifficulty();
        Question question = questionBank.getQuestionByDifficulty(diff);
        String playerAnswer = getPlayerAnswer(question);
        processAnswer(playerAnswer, question);

        if (!isGameOver()) {

            if (shieldRef != null && shieldRef.isActive()) {
                shieldRef.consume();
                System.out.printf("%nO adversário ataca! [Escudo Mágico] bloqueou %d de dano!%n", ENEMY_DAMAGE);
            } else {
                player.takeDamage(ENEMY_DAMAGE);
                System.out.printf("%nO adversário contra-ataca! Você recebeu %d de dano.%n", ENEMY_DAMAGE);
            }
        }

        return !isGameOver();
    }

    public void start() {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("              INÍCIO DA BATALHA");
        System.out.println("=".repeat(55));
        System.out.printf("%n%s (Jogador) vs %s (Adversário)%n", player.getName(), enemy.getName());
        System.out.printf("%nSua habilidade especial: [%s] — %s%n",
                player.getSpecialAbilityName(), player.getSpecialAbilityDescription());
        System.out.println("\nSistema de dificuldade progressiva:");
        System.out.println("  Rodadas 1-3:  Fácil  (dano acerto: 20 / erro: 10)");
        System.out.println("  Rodadas 4-6:  Médio  (dano acerto: 30 / erro: 15)");
        System.out.println("  Rodadas 7+:   Difícil (dano acerto: 45 / erro: 20)");
        System.out.println("\nTipos de pergunta: múltipla escolha, V/F, completar lacuna, com tempo.");
        System.out.println("-".repeat(55));
        System.out.println("\n--- Pressione ENTER para começar ---");
        try { scanner.nextLine(); } catch (Exception ignored) {}

        while (!isGameOver()) {
            if (!playRound()) break;
        }

        endGame();
    }

    public void endGame() {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("              FIM DA BATALHA");
        System.out.println("=".repeat(55));

        Hero winner = getWinner();
        if (winner == player) {
            System.out.printf("%n[VITÓRIA!] %s venceu a batalha!%n", player.getName());
        } else if (winner == enemy) {
            System.out.printf("%n[DERROTA!] %s venceu a batalha!%n", enemy.getName());
        } else {
            System.out.println("\nEmpate!");
        }

        System.out.println("\n--- Estatísticas ---");
        System.out.println("Rodadas jogadas: " + roundNumber);
        System.out.println("Respostas corretas: " + playerScore);
        System.out.println("Dificuldade máxima atingida: " + difficultyLabel(getCurrentDifficulty()));
        System.out.println("HP Final - " + player.getHpDisplay());
        System.out.println("HP Final - " + enemy.getHpDisplay());
    }
}
