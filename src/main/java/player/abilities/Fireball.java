package player.abilities;

import enemy.Enemy;
import player.Mage;
import java.util.random.RandomGenerator;

public class Fireball {

    private final int minDamage;
    private final int maxDamage;
    private final Mage player;
    private final int resourceCost;

    public Fireball(Mage player) {
        this.player = player;
        minDamage = 5;
        maxDamage = 10;
        resourceCost = 5;
    }

    public int cast(Enemy target) {
        int min = minDamage + player.getWeapon().getMinDamage();
        int max = maxDamage + player.getWeapon().getMaxDamage();
        player.decreaseResource(resourceCost);
        int damage = RandomGenerator.getDefault().nextInt(min, max + 1);
        target.takeDamage(damage);
        return damage;
    }

    public String getName() {
        return "Fireball";
    }
}
