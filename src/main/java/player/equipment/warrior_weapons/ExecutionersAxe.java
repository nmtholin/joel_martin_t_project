package player.equipment.warrior_weapons;

import player.equipment.Weapon;

public class ExecutionersAxe extends Weapon {
    public ExecutionersAxe(int minDamage, int maxDamage, int level, WeaponType weaponType,
                           int resourceIncrease, String name) {
        super(17, 18, 2, WeaponType.MELEE, 0, "Executioner's Axe");
    }
}
