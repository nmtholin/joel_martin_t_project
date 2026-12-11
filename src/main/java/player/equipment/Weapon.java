package player.equipment;

/**
 * Weapon for the player. Can have different rarities that increase the weapons damage by different amounts.
 */
public class Weapon {

    public enum Rarity {
        COMMON, UNCOMMON, RARE, LEGENDARY
    }

    private final int minDamage;
    private final int maxDamage;
    private final String name;
    private final Rarity rarity;

    public Weapon(Rarity rarity) {
        this.rarity = rarity;
        switch (rarity) {
            case COMMON -> {
                name = "Basic Wand";
                minDamage = 9;
                maxDamage = 9;
            }
            case UNCOMMON -> {
                name = "Oak Staff";
                minDamage = 17;
                maxDamage = 22;
            }
            case RARE -> {
                name = "Siren Wand";
                minDamage = 27;
                maxDamage = 32;
            }
            case LEGENDARY -> {
                name = "Inferno Wand";
                minDamage = 37;
                maxDamage = 42;
            }
            default -> {
                name = "Game Breaker";
                minDamage = 1000;
                maxDamage = 2000;
            }
        }
    }

    public int getMinDamage() {
        return minDamage;
    }

    public int getMaxDamage() {
        return maxDamage;
    }

    public String getName() { return name; }

    public Rarity getRarity() {
        return rarity;
    }
}
