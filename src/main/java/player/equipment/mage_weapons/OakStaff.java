package player.equipment.mage_weapons;

import player.equipment.Weapon;

public class OakStaff extends Weapon {
    public OakStaff(int minDamage, int maxDamage, int level, WeaponType weaponType,
                    int resourceIncrease, String name) {
        super(17, 18, 1, WeaponType.CASTER, 0, "Oak Staff");
    }
}
