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
            System.out.println("Use sua habilidade especial no momento certo para virar a batalha!");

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
        System.out.println("         QUIZ BATTLE - Jogo de Perguntas e Batalha");
        System.out.println("=".repeat(60));
    }

    private static Hero selectCharacter() {
        System.out.println("\n--- Escolha seu Personagem ---");
        System.out.println("1. Guerreiro  (100 HP) | Habilidade: Escudo Mágico");
        System.out.println("   Bloqueia o próximo dano recebido (erro ou contra-ataque).");
        System.out.println("2. Mago       ( 80 HP) | Habilidade: Fúria Total");
        System.out.println("   Dobra o dano na próxima resposta correta.");
        System.out.println("3. Ladino     ( 90 HP) | Habilidade: Cura Divina");
        System.out.println("   Recupera 30 HP imediatamente.");
        System.out.println("4. Paladino   (120 HP) | Habilidade: Eliminar Alternativa");
        System.out.println("   Remove uma opção errada da próxima pergunta.");

        while (true) {
            try {
                System.out.print("\nDigite o número da sua escolha: ");
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1:
                        System.out.print("Nome do Guerreiro: ");
                        String n1 = scanner.nextLine();
                        return new Warrior(n1.isEmpty() ? "Guerreiro" : n1);
                    case 2:
                        System.out.print("Nome do Mago: ");
                        String n2 = scanner.nextLine();
                        return new Mage(n2.isEmpty() ? "Mago" : n2);
                    case 3:
                        System.out.print("Nome do Ladino: ");
                        String n3 = scanner.nextLine();
                        return new Rogue(n3.isEmpty() ? "Ladino" : n3);
                    case 4:
                        System.out.print("Nome do Paladino: ");
                        String n4 = scanner.nextLine();
                        return new Paladin(n4.isEmpty() ? "Paladino" : n4);
                    default:
                        System.out.println("Opção inválida. Escolha entre 1 e 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            }
        }
    }

    private static Hero selectEnemy() {
        java.util.Random rand = new java.util.Random();
        Hero[] enemies = {
            new Warrior("Orc Selvagem"),
            new Mage("Mago Sombrio"),
            new Rogue("Assassino das Sombras"),
            new Warrior("Troll das Montanhas"),
            new Mage("Bruxa da Floresta"),
            new Paladin("Cavaleiro Corrompido")
        };
        return enemies[rand.nextInt(enemies.length)];
    }
}
