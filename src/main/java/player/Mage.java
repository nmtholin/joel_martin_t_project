package player;

import player.equipment.Armor;
import player.equipment.Weapon;

public class Mage extends Player {

    private final Fireball fireball;

    public Mage(String name) {
        super(name);
        fireball = new Fireball(this);
        setWeapon(new Weapon(Weapon.Rarity.COMMON));
        setArmor(new Armor(Armor.Rarity.COMMON));
    }

    public Mage(String name, boolean testing) {
        super(name);
        fireball = new Fireball(this);
        setWeapon(new Weapon(Weapon.Rarity.LEGENDARY));
        setArmor(new Armor(Armor.Rarity.LEGENDARY));
    }

    public Fireball getFireball() {
        return fireball;
    }

    @Override
    public String getOffensiveCastImage() {
        return "images/spells/fireball.png";
    }

    @Override
    public String getImage() {
        return "images/player/mage.png";
    }

}
