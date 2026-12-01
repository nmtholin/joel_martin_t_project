import enemy.*;
import player.Mage;
import player.PlayerClass;
import player.Warrior;

import java.util.Scanner;

public class Main {

    private static int level = 2;
    private static int enemiesKilled = 3;

    void main() {

        try (Scanner scanner = new Scanner(System.in)) {
            PlayerClass player = new Mage("mage");
            System.out.printf("Entering level %d%n", level);
            while (level < 4) {

                //PlayerClass player = createPlayer(scanner);

                Enemy enemy = EnemyGenerator.create(level, enemiesKilled);
                System.out.printf("You encounter %s%n", enemy.getName());

                player.godMode();
                enemiesKilled = encounter(player, scanner, enemy, enemiesKilled);

                if (enemiesKilled == 4) {
                    level++;
                    if (level != 4) {
                        System.out.printf("Entering level %d%n", level);
                    }
                    enemiesKilled = 0;
                } else if (enemiesKilled == -1) {
                    System.out.println("You died. Git gud");
                    break;
                } else if (enemiesKilled == -2) {
                    System.out.println("You gave up. Coward");
                    break;
                }

            }

            if (level == 4) {
                System.out.println("Congratulations! You win!");
            }

            System.out.printf("You killed %d normal enemies%n", player.getNormalKills());
            System.out.printf("You killed %d bosses%n", player.getBossKills());
        }

    }

    private static int encounter(PlayerClass player, Scanner scanner, Enemy enemy, int enemiesKilled) {

        while (true) {

            int action = chooseAction(player, scanner, enemy);

            if (action == 1) {
                return -2;
            }

            if (enemy.isAlive()) {
                Combat.enemyAttack(enemy, player);
            } else {
                enemiesKilled++;
                player.incrementKills(enemy);
                turnRecap(player, enemy);
                return enemiesKilled;
            }

            if (!player.isAlive()) {
                return -1;
            }

            turnRecap(player, enemy);
        }
    }

    private static int chooseAction(PlayerClass player, Scanner scanner, Enemy enemy) {

        while (true) {

            System.out.printf("1. %s%n", player.getOffensiveAbility().getName());
            System.out.printf("2. %s%n", player.getDefensiveAbility().getName());
            System.out.println("3. Give up");
            System.out.print("Choose action: ");

            switch (scanner.nextLine()) {
                case "1" -> {
                    Combat.playerAttack(enemy, player.getOffensiveAbility());
                    return 0;
                }
                case "2" -> {
                    player.getDefensiveAbility().cast();
                    return 0;
                }
                case "3" -> {
                    return 1;
                }
                default -> {
                    System.out.println("Invalid option");
                }
            }
        }
    }

    private static PlayerClass createPlayer(Scanner scanner) {
        String name;
        while (true) {
            System.out.print("Choose name: ");
            name = scanner.nextLine();
            if (name.isBlank()) {
                System.out.println("Name can not be blank");
            } else {
                break;
            }
        }

        while (true) {
            System.out.println("1. Warrior");
            System.out.println("2. Mage");
            System.out.print("Choose class: ");
            switch (scanner.nextLine()) {
                case "1" -> {
                    return new Warrior(name);
                }
                case "2" -> {
                    return new Mage(name);
                }
                default -> {
                    System.out.println("Invalid option");
                }
            }
        }
    }

    private static void turnRecap(PlayerClass player, Enemy enemy) {
        if (!enemy.isAlive()) {
            System.out.printf("%s has died%n", enemy.getName());
        } else {
            System.out.printf("%s has %d health left%n", enemy.getName(), enemy.getHp());
        }
        System.out.printf("%s has %d health left%n%n", player.getName(), player.getHealthPoints());
    }

    public static int getLevel() {
        return level;
    }

    public static int getEnemiesKilled() {
        return enemiesKilled;
    }
}
