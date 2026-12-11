package player;

import enemy.Enemy;

import java.util.random.RandomGenerator;

/**
 * Damaging spell for the {@link Mage}.
 */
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

    /**
     * Casts a fireball on an enemy by calling the enemy's {@code takeDamage} method with a semi-randomly generated damage as argument.
     *
     * @param target The enemy that the fireball will be cast on.
     * @return The fireball's inflicted damage
     */
    public int cast(Enemy target) {
        if (target == null) {
            throw new NullPointerException();
        }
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
