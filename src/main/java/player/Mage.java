package player;

import player.abilities.Ability;
import player.abilities.mage.Fireball;
import player.abilities.mage.FrostArmor;
import player.equipment.Weapon;
import player.equipment.mage_armor.StarterMageArmor;
import player.equipment.mage_weapons.OakStaff;
import player.equipment.mage_weapons.StarterCaster;

public class Mage extends PlayerClass {

    private final Fireball fireball;
    private final FrostArmor frostArmor;

    public Mage(String name) {
        super(name, ClassType.MAGE);
        fireball = new Fireball(this);
        frostArmor = new FrostArmor(this);
        setWeapon(new StarterCaster());
        setArmor(new StarterMageArmor());
    }

    @Override
    public Ability getOffensiveAbility() {
        return fireball;
    }

    @Override
    public String getOffensiveIcon() {
        return "images/spells/fireball_iconjpeg";
    }

    @Override
    public String getOffensiveCastImage() {
        return "images/spells/fireball.png";
    }

    @Override
    public Ability getDefensiveAbility() {
        return frostArmor;
    }

    @Override
    public String getDefensiveIcon() {
        return "images/spells/frost_armor_icon.jpeg";
    }

    @Override
    public String getImage() {
        return "images/player/mage.png";
    }

}
