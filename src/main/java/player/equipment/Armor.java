package player.equipment;

public class Armor {


    public enum ArmorType {
        HEALTH, RESOURCE, LEGENDARY
    }

    public enum Rarity {
        COMMON, UNCOMMON, RARE, LEGENDARY
    }

    private String name;
    private int healthIncrease;
    private int resourceIncrease;
    private final Rarity rarity;

    public Armor(ArmorType armorType, Rarity rarity) {
        this.rarity = rarity;
        switch (rarity) {
            case COMMON -> {
                name = "Cloth Rags";
                healthIncrease = 0;
                resourceIncrease = 0;
            }
            case UNCOMMON -> {
                name = "Robe";
                switch (armorType) {
                    case HEALTH -> {
                        healthIncrease = 20;
                        resourceIncrease = 0;
                    }
                    case RESOURCE -> {
                        healthIncrease = 0;
                        resourceIncrease = 20;
                    }
                }
            }
            case RARE -> {
                name = "Mage Armor";
                switch (armorType) {
                    case HEALTH -> {
                        healthIncrease = 35;
                        resourceIncrease = 0;
                    }
                    case RESOURCE -> {
                        healthIncrease = 0;
                        resourceIncrease = 35;
                    }
                }
            }
            case LEGENDARY -> {
                name = "Archmage Robe";
                healthIncrease = 80;
                resourceIncrease = 80;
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
