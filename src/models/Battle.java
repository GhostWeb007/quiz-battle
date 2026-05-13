package models;

import java.util.List;
import java.util.Scanner;

public class Battle {
    private static final int CORRECT_DAMAGE = 20;
    private static final int WRONG_DAMAGE = 10;
    private static final int ENEMY_DAMAGE = 15;

    private Hero player;
    private Hero enemy;
    private QuestionBank questionBank;
    private int roundNumber;
    private int playerScore;
    private Scanner scanner;

    public Battle(Hero player, Hero enemy, Scanner sharedScanner) {
        this.player = player;
        this.enemy = enemy;
        this.questionBank = new QuestionBank();
        this.roundNumber = 0;
        this.playerScore = 0;
        this.scanner = sharedScanner;
    }

    public boolean isGameOver() {
        return !player.isAlive() || !enemy.isAlive();
    }

    public Hero getWinner() {
        if (!player.isAlive()) {
            return enemy;
        } else if (!enemy.isAlive()) {
            return player;
        }
        return null;
    }

    private void displayStatus() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(String.format(" %c RODADA %d %c ", '═', roundNumber, '═').replace(' ', '='));
        System.out.println("=".repeat(50));
        System.out.println(player.getHpDisplay());
        System.out.println(enemy.getHpDisplay());
        System.out.println("-".repeat(50));
    }

    private String getPlayerAnswer(Question question) {
        System.out.println("\nPergunta: " + question.getText());
        System.out.println("-".repeat(30));

        if (question instanceof MultipleChoiceQuestion) {
            List<String> options = question.getOptions();
            for (int i = 0; i < options.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + options.get(i));
            }
            while (true) {
                try {
                    System.out.print("\nDigite o número da sua resposta: ");
                    String input = scanner.nextLine().trim();
                    int choice = Integer.parseInt(input);
                    if (choice >= 1 && choice <= options.size()) {
                        return options.get(choice - 1);
                    }
                    System.out.println("Opção inválida. Tente novamente.");
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, digite um número válido.");
                }
            }
        } else {
            List<String> options = question.getOptions();
            System.out.println("  1. " + options.get(0));
            System.out.println("  2. " + options.get(1));
            while (true) {
                try {
                    System.out.print("\nDigite 1 para Verdadeiro ou 2 para Falso: ");
                    String input = scanner.nextLine().trim();
                    int choice = Integer.parseInt(input);
                    if (choice == 1 || choice == 2) {
                        return options.get(choice - 1);
                    }
                    System.out.println("Opção inválida. Tente novamente.");
                } catch (NumberFormatException e) {
                    System.out.println("Por favor, digite um número válido.");
                }
            }
        }
    }

    private void processAnswer(String playerAnswer, Question question) {
        if (question.isCorrect(playerAnswer)) {
            int dano = player.calcularDano(CORRECT_DAMAGE);
            enemy.takeDamage(dano);
            playerScore++;
            if (dano > CORRECT_DAMAGE) {
                System.out.printf("\n[GOLPE CRITICO!] Você causou %d de dano no adversário!%n", dano);
            } else {
                System.out.printf("\n[CORRETO!] Você causou %d de dano no adversário!%n", dano);
            }
        } else {
            player.takeDamage(WRONG_DAMAGE);
            System.out.printf("\n[ERRADO!] A resposta correta era: %s%n", question.getCorrectAnswer());
            System.out.printf("Você recebeu %d de dano por errar!%n", WRONG_DAMAGE);
        }
    }

    public boolean playRound() {
        roundNumber++;
        displayStatus();

        Question question = questionBank.getRandomQuestion();
        String playerAnswer = getPlayerAnswer(question);
        processAnswer(playerAnswer, question);

        if (!isGameOver()) {
            player.takeDamage(ENEMY_DAMAGE);
            System.out.printf("%nO adversário contra-ataca! Você recebeu %d de dano.%n", ENEMY_DAMAGE);
        }

        return !isGameOver();
    }

    public void start() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(" INICIO DA BATALHA ".replace(' ', '═'));
        System.out.println("=".repeat(50));
        System.out.printf("%n%s (Jogador) vs %s (Adversário)%n", player.getName(), enemy.getName());
        System.out.printf("%nSeu golpe: %s - %s%n", player.getSpecialAbilityName(), player.getSpecialAbilityDescription());
        System.out.printf("Golpe do inimigo: %s - %s%n", enemy.getSpecialAbilityName(), enemy.getSpecialAbilityDescription());
        System.out.println("\nRegras:");
        System.out.printf("  - Resposta correta: Cause %d de dano ao adversário%n", CORRECT_DAMAGE);
        System.out.printf("  - Resposta errada: Receba %d de dano%n", WRONG_DAMAGE);
        System.out.printf("  - O adversário ataca a cada rodada: Cause %d de dano%n", ENEMY_DAMAGE);
        System.out.println("-".repeat(50));
        System.out.println("\n--- Pressione ENTER para continuar ---");
        try {
            scanner.nextLine();
        } catch (Exception e) {
        }

        while (!isGameOver()) {
            if (!playRound()) {
                break;
            }
        }

        endGame();
    }

    public void endGame() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(" FIM DA BATALHA ".replace(' ', '='));
        System.out.println("=".repeat(50));

        Hero winner = getWinner();
        if (winner == player) {
            System.out.printf("%n[VITORIA!] %s venceu a batalha!%n", player.getName());
        } else if (winner == enemy) {
            System.out.printf("%n[DERROTA!] %s venceu a batalha!%n", enemy.getName());
        } else {
            System.out.println("\nEmpate!");
        }

        System.out.println("\n--- Estatísticas ---");
        System.out.println("Rodadas jogadas: " + roundNumber);
        System.out.println("Respostas corretas: " + playerScore);
        System.out.println("HP Final - " + player.getHpDisplay());
        System.out.println("HP Final - " + enemy.getHpDisplay());
    }
}