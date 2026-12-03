package player;

import player.abilities.Fireball;
import player.equipment.Armor;
import player.equipment.Weapon;

public class Mage extends PlayerClass {

    private final Fireball fireball;

    public Mage(String name) {
        super(name);
        fireball = new Fireball(this);
        setWeapon(new Weapon(Weapon.Rarity.COMMON));
        setArmor(new Armor(Armor.ArmorType.HEALTH, Armor.Rarity.COMMON));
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
