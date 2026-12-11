import enemy.Enemy;

/**
 * Contains methods for player attack and enemy attack.
 */
public record Combat() {

    public static int playerAttack(Enemy target) {
        return Main.getPlayer().getFireball().cast(target);
    }

    public static int enemyAttack(Enemy enemy) {
        int damage = enemy.enemyAttack();
        Main.getPlayer().takeDamage(damage);
        return damage;
    }

}
