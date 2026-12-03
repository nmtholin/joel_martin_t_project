package player;

import player.abilities.Ability;
import player.abilities.warrior.DefensiveStance;
import player.abilities.warrior.Slash;
import player.equipment.Weapon;
import player.equipment.warrior_armor.StarterWarriorArmor;
import player.equipment.warrior_weapons.StarterMelee;

public class Warrior extends PlayerClass {

    private final Slash slash;
    private final DefensiveStance defensiveStance;

    public Warrior(String name) {
        super(name, ClassType.WARRIOR);
        slash = new Slash(this);
        defensiveStance = new DefensiveStance(this);
        setWeapon(new StarterMelee());
        setArmor(new StarterWarriorArmor());
    }

    @Override
    public Ability getOffensiveAbility() {
        return slash;
    }

    public String getOffensiveIcon() {
        return "images/spells/slash_icon.jpeg";
    }

    @Override
    public String getOffensiveCastImage() {
        return "";
    }

    @Override
    public Ability getDefensiveAbility() {
        return defensiveStance;
    }

    public String getDefensiveIcon() {
        return "images/spells/defensive_stance_icon.jpeg";
    }

    @Override
    public String getImage() {
        return "images/player/warrior.png";
    }

}
