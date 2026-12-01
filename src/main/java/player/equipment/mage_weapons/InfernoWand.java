package player.equipment.mage_weapons;

import player.equipment.Weapon;

public class InfernoWand extends Weapon {
    public InfernoWand(int minDamage, int maxDamage, int level, WeaponType weaponType,
                       int resourceIncrease, String name) {
        super(34, 35, 3, WeaponType.CASTER, 0, "Inferno Wand");
    }
}
