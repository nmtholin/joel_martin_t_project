package player.equipment;

/**
 * Armor for the player. Can have different rarities that increase the players stats (health points, resource points) by different amounts.
 */
public class Armor {

    public enum Rarity {
        COMMON, UNCOMMON, RARE, LEGENDARY
    }

    private final String name;
    private final int healthIncrease;
    private final int resourceIncrease;
    private final Rarity rarity;

    public Armor(Rarity rarity) {
        this.rarity = rarity;
        switch (rarity) {
            case COMMON -> {
                name = "Cloth Rags";
                healthIncrease = 0;
                resourceIncrease = 0;
            }
            case UNCOMMON -> {
                name = "Robe";
                healthIncrease = 30;
                resourceIncrease = 0;
            }
            case RARE -> {
                name = "Mage Armor";
                healthIncrease = 50;
                resourceIncrease = 0;
            }
            case LEGENDARY -> {
                name = "Archmage Robe";
                healthIncrease = 80;
                resourceIncrease = 80;
            }
            default -> {
                name = "Impossible Armor";
                healthIncrease = 1000;
                resourceIncrease = 1000;
            }
        }
    }

    public int getHealthIncrease() {
        return healthIncrease;
    }

    public int getResourceIncrease() {
        return resourceIncrease;
    }

    public String getName() {
        return name;
    }

    public Rarity getRarity() {
        return rarity;
    }
}
