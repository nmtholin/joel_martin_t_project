package player.equipment;
import java.util.random.RandomGenerator;

public class ItemGenerator {


    public static Weapon createWeapon(int level) {
        Weapon.Rarity rarity;
        int random = RandomGenerator.getDefault().nextInt(0, 20);
        if (random == 20) {
            rarity = Weapon.Rarity.LEGENDARY;
        } else {
            switch (level) {
                case 1 -> {
                    rarity = Weapon.Rarity.UNCOMMON;
                }
                case 2 -> {
                    rarity = Weapon.Rarity.RARE;
                }
                default -> {
                    rarity = Weapon.Rarity.LEGENDARY;
                }
            }
        }
        return new Weapon(rarity);
    }

    public static Armor createArmor(int level) {

        int random = RandomGenerator.getDefault().nextInt(0, 20);

        Armor.ArmorType type;
        Armor.Rarity rarity;

        if (random < 10) {
            type = Armor.ArmorType.HEALTH;
        } else if (random < 20) {
            type = Armor.ArmorType.RESOURCE;
        } else {
            type = Armor.ArmorType.LEGENDARY;
        }

        switch (level) {
            case 1 -> {
                rarity = Armor.Rarity.UNCOMMON;
            }
            case 2 -> {
                rarity = Armor.Rarity.RARE;
            }
            default -> {
                rarity = Armor.Rarity.LEGENDARY;
            }
        }
        return new Armor(type, rarity);
    }

}
