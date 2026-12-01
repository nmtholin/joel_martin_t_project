package player.equipment.warrior_weapons;

import player.equipment.Weapon;

public class Broadsword extends Weapon {
    public Broadsword(int minDamage, int maxDamage, int level, WeaponType weaponType,
                      int resourceIncrease, String name) {
        super(9, 10, 1, WeaponType.MELEE, 0, "Broadsword");
    }
}
