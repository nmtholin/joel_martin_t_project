package player.equipment;

public class Weapon {

    public enum Rarity {
        COMMON, UNCOMMON, RARE, LEGENDARY
    }

    private int minDamage;
    private int maxDamage;
    private String name;
    private Rarity rarity;


//    public Weapon(int minDamage, int maxDamage, String name, Rarity rarity) {
//        this.minDamage = minDamage;
//        this.maxDamage = maxDamage;
//        this.name = name;
//        this.rarity = rarity;
//    }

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
                maxDamage = 18;
            }
            case RARE -> {
                name = "Siren Wand";
                minDamage = 24;
                maxDamage = 25;
            }
            case LEGENDARY -> {
                name = "Inferno Wand";
                minDamage = 34;
                maxDamage = 35;
            }
            default -> {
                name = "Undefined";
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
