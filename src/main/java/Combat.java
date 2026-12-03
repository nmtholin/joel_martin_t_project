import enemy.Enemy;

public record Combat() {

    public static int playerAttack(Enemy target) {
        return App.getPlayer().getFireball().cast(target);
    }

    public static int enemyAttack(Enemy enemy) {
        int damage = enemy.enemyAttack();
        App.getPlayer().takeDamage(damage);
        return damage;
    }

}
