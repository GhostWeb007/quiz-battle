import models.*;

public class Main {
    private static java.util.Scanner scanner = new java.util.Scanner(System.in);

    public static void main(String[] args) {
        boolean playAgain;
        do {
            printHeader();
            System.out.println("\nBem-vindo ao Quiz Battle!");
            System.out.println("Responda perguntas corretamente para atacar o adversário.");
            System.out.println("Errar as perguntas resulta em dano ao seu personagem.");

            Hero player = selectCharacter();
            Hero enemy = selectEnemy();

            System.out.printf("%n%s vs %s%n", player.getName(), enemy.getName());

            Battle battle = new Battle(player, enemy, scanner);
            battle.start();

            playAgain = askPlayAgain();
        } while (playAgain);

        System.out.println("\nObrigado por jogar Quiz Battle!");
    }

    private static boolean askPlayAgain() {
        System.out.print("\nDeseja jogar novamente? (S/N): ");
        String input = scanner.nextLine().trim().toUpperCase();
        return input.equals("S") || input.equals("SIM");
    }

    private static void printHeader() {
        System.out.println("=".repeat(60));
        System.out.println("      QUIZ BATTLE - Jogo de Perguntas");
        System.out.println("=".repeat(60));
    }

    private static Hero selectCharacter() {
        System.out.println("\n--- Escolha seu Personagem ---");
        System.out.println("1. Guerreiro (100 HP) - Ataque moderado, vida alta");
        System.out.println("   Golpe: Golpe Poderoso - Causa dano ao adversário ao acertar perguntas (crítico: 2x)");
        System.out.println("2. Mago (80 HP) - Alto dano, vida baixa");
        System.out.println("   Golpe: Bola de Fogo - Causa dano ao adversário ao acertar perguntas (crítico: 2x)");
        System.out.println("3. Ladino (90 HP) - Equilibrado");
        System.out.println("   Golpe: Golpe nas Costas - Causa dano ao adversário ao acertar perguntas (crítico: 2x)");

        while (true) {
            try {
                System.out.print("\nDigite o número da sua escolha: ");
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);

                if (choice == 1) {
                    System.out.print("Digite o nome do seu Guerreiro: ");
                    String name = scanner.nextLine();
                    return new Warrior(name.isEmpty() ? "Guerreiro" : name);
                } else if (choice == 2) {
                    System.out.print("Digite o nome do seu Mago: ");
                    String name = scanner.nextLine();
                    return new Mage(name.isEmpty() ? "Mago" : name);
                } else if (choice == 3) {
                    System.out.print("Digite o nome do seu Ladino: ");
                    String name = scanner.nextLine();
                    return new Rogue(name.isEmpty() ? "Ladino" : name);
                } else {
                    System.out.println("Opção inválida. Escolha 1, 2 ou 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            }
        }
    }

    private static Hero selectEnemy() {
        java.util.Random rand = new java.util.Random();
        Hero[] enemies = {
            new Warrior("Orcs Selvagens"),
            new Mage("Mago Sombrio"),
            new Rogue("Assassino das Sombras"),
            new Warrior("Troll das Montanhas"),
            new Mage("Bruxa da Floresta")
        };
        return enemies[rand.nextInt(enemies.length)];
    }
}