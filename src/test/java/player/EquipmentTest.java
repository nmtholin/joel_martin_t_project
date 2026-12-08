package player;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import player.equipment.Armor;
import player.equipment.Weapon;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EquipmentTest {

    @ParameterizedTest
    @CsvSource({
            "COMMON, Cloth Rags, 0, 0",
            "UNCOMMON, Robe, 30, 0",
            "RARE, Mage Armor, 50, 0",
            "LEGENDARY, Archmage Robe, 80, 80"})
    void newArmorTest(String rarity, String name, int healthIncrease, int resourceIncrease) {
        Armor armor = new Armor(Armor.Rarity.valueOf(rarity));
        assertEquals(rarity, armor.getRarity().name());
        assertEquals(name, armor.getName());
        assertEquals(healthIncrease, armor.getHealthIncrease());
        assertEquals(resourceIncrease, armor.getResourceIncrease());
    }

    @ParameterizedTest
    @CsvSource({
            "COMMON, Basic Wand, 9, 9",
            "UNCOMMON, Oak Staff, 17, 22",
            "RARE, Siren Wand, 27, 32",
            "LEGENDARY, Inferno Wand, 37, 42"})
    void newWeaponTest(String rarity, String name, int minDamage, int maxDamage) {
        Weapon weapon = new Weapon(Weapon.Rarity.valueOf(rarity));
        assertEquals(rarity, weapon.getRarity().name());
        assertEquals(name, weapon.getName());
        assertEquals(minDamage, weapon.getMinDamage());
        assertEquals(maxDamage, weapon.getMaxDamage());
    }



}
