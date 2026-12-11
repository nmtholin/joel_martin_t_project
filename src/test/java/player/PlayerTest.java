package player;

import enemy.Enemy;
import enemy.EnemyGenerator;
import org.junit.jupiter.api.Test;
import player.equipment.Armor;
import player.equipment.Weapon;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    private final Player player;
    private final Enemy normalEnemy;
    private final Enemy bossEnemy;

    private PlayerTest() {
        player = new Mage("Player for testing");
        normalEnemy = EnemyGenerator.create(1, 0);
        bossEnemy = EnemyGenerator.create(1, 3);
    }

    @Test
    void newPlayerTest() {
        Player newPlayer = new Mage("New");
        assertEquals("New", newPlayer.getName());
        assertEquals(100, newPlayer.getHealthPoints());
        assertEquals(100, newPlayer.getMaxHealthPoints());
        assertEquals(100, newPlayer.getResourcePoints());
        assertEquals(100, newPlayer.getMaxResourcePoints());
        assertEquals(0, newPlayer.getNormalKills());
        assertEquals(0, newPlayer.getBossKills());
        assertTrue(newPlayer.isAlive());
        assertEquals("Basic Wand", newPlayer.getWeapon().getName());
        assertEquals("Cloth Rags", newPlayer.getArmor().getName());
    }

    @Test
    void takeDamageTest() {
        int healthBefore = player.getHealthPoints();
        int damageAmount = 50;
        int expectedHealthAfter = healthBefore - damageAmount;
        player.takeDamage(damageAmount);
        assertEquals(expectedHealthAfter, player.getHealthPoints());
    }

    @Test
    void isAliveTest() {
        Player newPlayer = new Mage("New");
        assertTrue(newPlayer.isAlive());

        newPlayer.takeDamage(100);
        assertFalse(newPlayer.isAlive());
    }

    @Test
    void restoreHealthTest() {
        player.takeDamage(50);
        int healthBeforeRestore = player.getHealthPoints();
        int restoreAmount = 30;
        int expectedHealthAfter = Math.min(healthBeforeRestore + restoreAmount, player.getMaxHealthPoints());

        player.restoreHealth(restoreAmount);
        assertEquals(expectedHealthAfter, player.getHealthPoints());
    }

    @Test
    void restoreResourceTest() {
        player.decreaseResource(50);
        int resourceBeforeRestore = player.getResourcePoints();
        int restoreAmount = 30;
        int expectedResourceAfter = Math.min(resourceBeforeRestore + restoreAmount, player.getMaxResourcePoints());

        player.restoreResource(restoreAmount);
        assertEquals(expectedResourceAfter, player.getResourcePoints());
    }

    @Test
    void incrementKillsTest() {
        player.incrementKills(normalEnemy);
        assertEquals(1, player.getNormalKills());
        player.incrementKills(normalEnemy);
        assertEquals(2, player.getNormalKills());

        player.incrementKills(bossEnemy);
        assertEquals(1, player.getBossKills());
        player.incrementKills(bossEnemy);
        assertEquals(2, player.getBossKills());

        assertThrows(NullPointerException.class, () -> player.incrementKills(null));
    }

    @Test
    void setArmorTest() {
        Armor armor = new Armor(Armor.Rarity.LEGENDARY);
        player.setArmor(armor);
        assertEquals(Armor.Rarity.LEGENDARY, armor.getRarity());
        assertEquals("Archmage Robe", player.getArmor().getName());
        assertEquals(80, player.getArmor().getHealthIncrease());
        assertEquals(80, player.getArmor().getResourceIncrease());
    }

    @Test
    void setWeaponTest() {
        Weapon weapon = new Weapon(Weapon.Rarity.LEGENDARY);
        player.setWeapon(weapon);
        assertEquals(Weapon.Rarity.LEGENDARY, player.getWeapon().getRarity());
        assertEquals("Inferno Wand", player.getWeapon().getName());
        assertEquals(37, player.getWeapon().getMinDamage());
        assertEquals(42, player.getWeapon().getMaxDamage());
    }

}
