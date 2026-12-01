package player.equipment.warrior_weapons;

import player.equipment.Weapon;

public class Zweihander extends Weapon {
    public Zweihander(int minDamage, int maxDamage, int level, WeaponType weaponType,
                      int resourceIncrease, String name) {
        super(24, 25, 3, WeaponType.MELEE, 0, "Zweihander");
    }
}
