package player.equipment;
import java.util.random.RandomGenerator;

/**
 * Generates equipment for the player. Weapons or armor.
 */
public class ItemGenerator {

    /**
     * Creates a weapon with a rarity decided by the game level. Small chance of a legendary rarity regardless of game level.
     *
     * @param level Current game level. Used to decide the rarity of the created weapon.
     * @return The created weapon
     */
    public static Weapon createWeapon(int level) {

        Weapon.Rarity rarity;

        int random = RandomGenerator.getDefault().nextInt(0, 21);

        if (random >= 18) {
            rarity = Weapon.Rarity.LEGENDARY;
        } else {
            switch (level) {
                case 1 -> {
                    rarity = Weapon.Rarity.UNCOMMON;
                }
                case 2 -> {
                    rarity = Weapon.Rarity.RARE;
                }
                default -> {
                    rarity = Weapon.Rarity.LEGENDARY;
                }
            }
        }

        return new Weapon(rarity);
    }

    /**
     * Creates armor with a rarity decided by the game level. Small chance of a legendary rarity regardless of game level.
     *
     * @param level Current game level. Used to decide the rarity of the created armor.
     * @return The created armor.
     */
    public static Armor createArmor(int level) {

        int random = RandomGenerator.getDefault().nextInt(0, 21);

        Armor.Rarity rarity;

        switch (level) {
            case 1 -> {
                rarity = Armor.Rarity.UNCOMMON;
            }
            case 2 -> {
                rarity = Armor.Rarity.RARE;
            }
            default -> {
                rarity = Armor.Rarity.LEGENDARY;
            }
        }

        if (random >= 18) {
            rarity = Armor.Rarity.LEGENDARY;
        }

        return new Armor(rarity);
    }

}
