package enemy;

/**
 * Represents a normal enemy.
 * Inherits common enemy attributes and behavior from Enemy.
 */
public class NormalEnemy extends Enemy {

    /**
     * Creates a normal enemy with the specified attributes
     *
     * @param name the name of the enemy
     * @param hp the initial health points
     * @param level the level of the enemy
     * @param minDamage the minimum attack damage
     * @param maxDamage the maximum attack damage
     */
    public NormalEnemy(String name, int hp, int level, int minDamage, int maxDamage) {
        super(name, hp, level, minDamage, maxDamage,     0.25);
    }
}
