package player.equipment;

public class Armor {


    public enum ArmorType {
        PLATE_HEALTH, CLOTH_HEALTH, PLATE_RESOURCE, CLOTH_RESOURCE, PLATE_LEGENDARY, CLOTH_LEGENDARY
    }

    public enum Rarity {
        COMMON, UNCOMMON, RARE, EPIC, LEGENDARY
    }

    private final String name;
    private int healthIncrease;
    private int resourceIncrease;
    private final ArmorType armorType;
//    private final int level;
    private final Rarity rarity;

    public Armor(String name, ArmorType armorType, Rarity rarity) {
        this.name = name;
        this.rarity = rarity;
        this.armorType = armorType;
        switch (rarity) {
            case COMMON -> {
                healthIncrease = 0;
                resourceIncrease = 0;
            }
            case UNCOMMON -> {
                switch (armorType) {
                    case CLOTH_HEALTH -> {
                        healthIncrease = 20;
                        resourceIncrease = 0;
                    }
                    case CLOTH_RESOURCE -> {
                        healthIncrease = 0;
                        resourceIncrease = 20;
                    }
                    case PLATE_HEALTH -> {
                        healthIncrease = 30;
                        resourceIncrease = 0;
                    }
                    case PLATE_RESOURCE -> {
                        healthIncrease = 10;
                        resourceIncrease = 10;
                    }
                }
            }
            case RARE -> {
                switch (armorType) {
                    case CLOTH_HEALTH -> {
                        healthIncrease = 35;
                        resourceIncrease = 0;
                    }
                    case CLOTH_RESOURCE -> {
                        healthIncrease = 0;
                        resourceIncrease = 35;
                    }
                    case PLATE_HEALTH -> {
                        healthIncrease = 50;
                        resourceIncrease = 0;
                    }
                    case PLATE_RESOURCE -> {
                        healthIncrease = 20;
                        resourceIncrease = 20;
                    }
                }
            }
            case EPIC -> {
                switch (armorType) {
                    case CLOTH_HEALTH -> {
                        healthIncrease = 50;
                        resourceIncrease = 0;
                    }
                    case CLOTH_RESOURCE -> {
                        healthIncrease = 0;
                        resourceIncrease = 50;
                    }
                    case PLATE_HEALTH -> {
                        healthIncrease = 80;
                        resourceIncrease = 0;
                    }
                    case PLATE_RESOURCE -> {
                        healthIncrease = 35;
                        resourceIncrease = 30;
                    }
                }
            }
            case LEGENDARY -> {
                switch (armorType) {
                    case CLOTH_LEGENDARY -> {
                        healthIncrease = 80;
                        resourceIncrease = 80;
                    }
                    case PLATE_LEGENDARY -> {
                        healthIncrease = 120;
                        resourceIncrease = 45;
                    }
                }
            }
        }
    }

    public int getHealthIncrease() {
        return healthIncrease;
    }

    public int getResourceIncrease() {
        return resourceIncrease;
    }

    public ArmorType getArmorType() {
        return armorType;
    }

//    public int getLevel() {
//        return level;
//    }

    public String getName() {
        return name;
    }

    public Rarity getRarity() {
        return rarity;
    }
}
