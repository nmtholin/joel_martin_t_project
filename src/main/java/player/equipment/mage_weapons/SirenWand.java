package player.equipment.mage_weapons;

import player.equipment.Weapon;

public class SirenWand extends Weapon {
    public SirenWand(int minDamage, int maxDamage, int level, WeaponType weaponType,
                     int resourceIncrease, String name) {
        super(24, 25, 2, WeaponType.CASTER, 0, "Siren Wand");
    }
}
