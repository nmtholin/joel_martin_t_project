import enemy.Enemy;
import player.PlayerClass;
import player.abilities.Ability;

public record Combat() {

    public static int playerAttack(Enemy target, Ability ability) {
        return ability.cast(target);
    }

    public static int enemyAttack(Enemy enemy, PlayerClass player) {
        int damage = enemy.enemyAttack();
        System.out.printf("%s attacks %s for %d damage%n", enemy.getName(), player.getName(), damage);
        player.takeDamage(damage);
        return damage;
    }

}
