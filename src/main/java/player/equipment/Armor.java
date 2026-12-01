package player.equipment;

public class Armor {


    public enum ArmorType {
        PLATE, CLOTH
    }

    private final String name;
    private int healthIncrease = 0;
    private final ArmorType armorType;
    private final int level;

    public Armor(String name, int healthIncrease, ArmorType armorType, int level) {
        this.healthIncrease = healthIncrease;
        this.armorType = armorType;
        this.level = level;
        this.name = name;
    }

//    public Armor(ArmorType type, int level) {
//        armorType = type;
//        this.level = level;
//        if (type ==  ArmorType.CLOTH) {
//            healthIncrease = 10 * level;
//        } else if (type == ArmorType.PLATE) {
//            healthIncrease = 20 * level;
//        }
//
//    }

    public int getHealthIncrease() {
        return healthIncrease;
    }

    public ArmorType getArmorType() {
        return armorType;
    }

    public int getLevel() {
        return level;
    }

    public String getName() {
        return name;
    }
}
