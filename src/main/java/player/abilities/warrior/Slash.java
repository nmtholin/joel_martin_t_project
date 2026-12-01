package player.abilities.warrior;

import enemy.Enemy;
import player.abilities.Ability;
import player.Warrior;

import java.util.random.RandomGenerator;

public class Slash extends Ability {

    private final int minDamage;
    private final int maxDamage;
    private final Warrior player;

    public Slash(Warrior player) {
        super("Slash", AbilityType.OFFENSIVE, 20);
        this.player = player;
        minDamage = 5;
        maxDamage = 10;
    }

    public int cast(Enemy target) {
        int min = minDamage + player.getWeapon().getMinDamage();
        int max = maxDamage + player.getWeapon().getMaxDamage();
        int damage = RandomGenerator.getDefault().nextInt(min, max + 1);
        target.takeDamage(damage);
        return damage;
    }

    public int getMaxDamage() {
        return maxDamage + player.getWeapon().getMaxDamage();
    }

    public int getMinDamage() {
        return minDamage + player.getWeapon().getMinDamage();
    }

}
