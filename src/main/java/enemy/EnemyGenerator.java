package enemy;

/**
 * Creates normal enemies and bosses with attributes
 * based on the current level and number of defeated enemies.
 */
public class EnemyGenerator {

    /**
     * Creates an enemy based on the current level and
     * the number of defeated enemies.
     * A boss is created after three enemies have been defeated.
     *
     * @param level the current level (1-3)
     * @param killed the number of defeated enemies (0-3)
     * @return the created enemy or null if the parameters are invalid
     */
    public static Enemy create(int level, int killed) {
        switch (killed) {
            case 0, 1, 2 -> {
                switch (level) {
                    case 1 -> {
                        return createImp();
                    }
                    case 2 -> {
                        return createSkeletonWarrior();
                    }
                    case 3 -> {
                        return createMinotaur();
                    }
                }
            }
            case 3 -> {
                switch (level) {
                    case 1 -> {
                        return createImpBoss();
                    }
                    case 2 -> {
                        return createSkeletonBoss();
                    }
                    case 3 -> {
                        return createMinotaurBoss();
                    }
                }
            }
        }
        return null;
    }

    /**
     * Creates an Imp
     * @return Imp enemy with predefined values
     */
    public static NormalEnemy createImp() {
        return new NormalEnemy("Imp", 25, 1, 5, 10);
    }

    /**
     * Creates a Skeleton Warrior
     * @return Skeleton warrior with predefined values
     */
    public static NormalEnemy createSkeletonWarrior() {
        return new NormalEnemy("Skeleton Warrior", 50, 2, 10, 15);
    }

    /**
     * Creates a Minotaur
     * @return Minotaur with predefined values
     */
    public static NormalEnemy createMinotaur() {
        return new NormalEnemy("Minotaur", 80, 3, 20, 25);
    }

    /**
     * Creates an Imp boss
     * @return Imp boss with predfined values and random generated name
     */
    public static Boss createImpBoss() {
        return new Boss
                (BossNameGenerator.generate(), 75, 1, 10, 20, 5);
    }

    /**
     * Creates a Skeleton Boss
     * @return Skeleton boss with predefined values and random generated name
     */
    public static Boss createSkeletonBoss() {
        return new Boss
                (BossNameGenerator.generate(), 100, 2, 15, 24, 6);
    }

    /**
     * Creates Minotaur Boss
     * @return Mintaur boss with predefined values and random generated name
     */
    public static Boss createMinotaurBoss() {
        return new Boss
                (BossNameGenerator.generate(), 125, 3, 20, 28, 7);
    }

}
