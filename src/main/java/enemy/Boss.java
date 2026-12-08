package enemy;

/**
 * Represents a boss enemy with additional attack damage
 */
public class Boss extends Enemy{
    private final int specialAttack;

    /**
     * Creates a boss with the specified attributes.
     *
     * @param name the name of the boss
     * @param hp the health points of the boss
     * @param level the level of the boss
     * @param minDamage the minimum attack damage
     * @param maxDamage the maximum attack damage
     * @param specialAttack the additional damage per attack
     */
    public Boss(String name, int hp, int level, int minDamage, int maxDamage, int specialAttack) {
        super(name, hp, level, minDamage, maxDamage, 1);
        this.specialAttack = specialAttack;
    }

    /**
     * Calculates the boss's attack damage, including
     * additional special attack damage.
     * @return the total attack damage
     */
    @Override
    public int enemyAttack() {
        return super.enemyAttack() + specialAttack;
    }

    /**
     * Returns the boss's additional attack damage.
     * @return the special attack damage
     */
    public int getSpecialAttack() {
        return specialAttack;
    }
}
