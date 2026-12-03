package player.equipment;

public class Weapon {

    public enum WeaponType {
        MELEE, CASTER
    }

    public enum Rarity {
        COMMON, UNCOMMON, RARE, EPIC, LEGENDARY
    }

    private final int minDamage;
    private final int maxDamage;
    private final int level;
    private final WeaponType weaponType;
    private final int resourceIncrease;
    private final String name;
    private final Rarity rarity;


    public Weapon(int minDamage, int maxDamage, int level, WeaponType weaponType, int resourceIncrease, String name, Rarity rarity) {
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
        this.level = level;
        this.weaponType = weaponType;
        this.resourceIncrease = resourceIncrease;
        this.name = name;
        this.rarity = rarity;
    }

    public WeaponType getWeaponType() {
        return weaponType;
    }

    public int getLevel() {
        return level;
    }

    public int getMinDamage() {
        return minDamage;
    }

    public int getMaxDamage() {
        return maxDamage;
    }

    public int getResourceIncrease() {
        return resourceIncrease;
    }

    public String getName() { return name; }

    public Rarity getRarity() {
        return rarity;
    }
}
