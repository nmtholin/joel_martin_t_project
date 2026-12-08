package enemy;

import java.util.random.RandomGenerator;

/**
 * Represents an enemy with health, level, attack damage
 * and a loot drop rate.
 * Serves as a base class for different enemy types.
 */
public class Enemy {
    private final String name;
    private int hp;
    private final int maxHp;
    private final int level;
    private final int minDamage;
    private final int maxDamage;
    private final double dropRate;
    private static final RandomGenerator randomDamage =
    RandomGenerator.getDefault();

    /**
     * Creates an enemy with the specified attributes.
     * The maximum health is set to the initial health.
     *
     * @param name the name of the enemy
     * @param hp health points
     * @param level the level of the enemy
     * @param minDamage the minimum attack damage
     * @param maxDamage the maximum attack damage
     * @param dropRate the chance of dropping loot
     */
    public Enemy(String name, int hp, int level, int minDamage, int maxDamage, double dropRate) {
        this.name = name;
        this.hp = hp;
        maxHp = hp;
        this.level = level;
        this.maxDamage = maxDamage;
        this.minDamage = minDamage;
        this.dropRate = dropRate;
    }

    public int enemyAttack() {
        return randomDamage.nextInt(minDamage, maxDamage + 1);
    }

    public void takeDamage(int damage) {
        hp = Math.max(0,hp - damage);
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getLevel() {
        return level;
    }

    public int getMinDamage() {
        return minDamage;
    }

    public int getMaxDamage() {
        return maxDamage;
    }

    public double getDropRate(double v) {
        return dropRate;
    }

    @Override
    public String toString() {
        return "Enemy: " + name +
                "\nLevel: " + level +
                "\nHP: " + hp +
                "\nDamage: " + minDamage + "-" + maxDamage;
    }
}
