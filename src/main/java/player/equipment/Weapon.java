package player.equipment;

import player.Warrior;
import player.equipment.mage_weapons.OakStaff;

public class Weapon {
    public enum WeaponType {
        MELEE, CASTER
    }
    private final int minDamage;
    private final int maxDamage;
    private final int level;
    private final WeaponType weaponType;
    private final int resourceIncrease;
    private final String name;

//    public Weapon(WeaponType type, int level) {
//        weaponType = type;
//        this.level = level;
//        resourceIncrease = 5 * level;
//        minDamage = 5 * level;
//        maxDamage = minDamage * 2;
//    }

    public Weapon(int minDamage, int maxDamage, int level, WeaponType weaponType, int resourceIncrease, String name) {
        this.minDamage = minDamage;
        this.maxDamage = maxDamage;
        this.level = level;
        this.weaponType = weaponType;
        this.resourceIncrease = resourceIncrease;
        this.name = name;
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
}
