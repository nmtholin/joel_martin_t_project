package player;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import player.consumables.HealthPotion;
import player.consumables.ResourcePotion;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConsumableTest {

    private final Player player;
    private final HealthPotion lesserHealthPotion;
    private final HealthPotion standardHealthPotion;
    private final HealthPotion greaterHealthPotion;
    private final HealthPotion majorHealthPotion;
    private final ResourcePotion lesserResourcePotion;
    private final ResourcePotion standardResourcePotion;
    private final ResourcePotion greaterResourcePotion;
    private final ResourcePotion majorResourcePotion;

    private ConsumableTest() {
        player = new Mage("Player for testing");
        lesserHealthPotion = new HealthPotion(HealthPotion.HealthPotionType.LESSER, player);
        standardHealthPotion = new HealthPotion(HealthPotion.HealthPotionType.STANDARD, player);
        greaterHealthPotion = new HealthPotion(HealthPotion.HealthPotionType.GREATER, player);
        majorHealthPotion = new HealthPotion(HealthPotion.HealthPotionType.MAJOR, player);
        lesserResourcePotion = new ResourcePotion(ResourcePotion.ResourcePotionType.LESSER, player);
        standardResourcePotion = new ResourcePotion(ResourcePotion.ResourcePotionType.STANDARD, player);
        greaterResourcePotion = new ResourcePotion(ResourcePotion.ResourcePotionType.GREATER, player);
        majorResourcePotion = new ResourcePotion(ResourcePotion.ResourcePotionType.MAJOR, player);
    }

    @ParameterizedTest
    @CsvSource({
            "LESSER, Lesser Health Potion, 30",
            "STANDARD, Standard Health Potion, 40",
            "GREATER, Greater Health Potion, 50",
            "MAJOR, Major Health Potion, 60"
    })
    void newHealthPotionTest(String type, String name, int restoreAmount) {

        // Two versions can be created. One for showing in UI when it can be chosen, before being tied to player,
        // and one when the player chooses it, and it gets tied to the player.

        HealthPotion healthPotion = new HealthPotion(HealthPotion.HealthPotionType.valueOf(type));
        assertEquals(name, healthPotion.getName());
        assertEquals(restoreAmount, healthPotion.getRestoreAmount());

        HealthPotion healthPotionForPlayer = new HealthPotion(HealthPotion.HealthPotionType.valueOf(type), player);
        assertEquals(name, healthPotionForPlayer.getName());
        assertEquals(restoreAmount, healthPotionForPlayer.getRestoreAmount());
    }

    @Test
    void addHealthPotionToInventoryTest() {
        player.addHealthPotion(lesserHealthPotion);
        player.addHealthPotion(standardHealthPotion);
        player.addHealthPotion(greaterHealthPotion);
        player.addHealthPotion(majorHealthPotion);
        assertEquals(4, player.getHealthPotions().size());
    }

    @ParameterizedTest
    @CsvSource({
            "LESSER, Lesser Resource Potion, 30",
            "STANDARD, Standard Resource Potion, 40",
            "GREATER, Greater Resource Potion, 50",
            "MAJOR, Major Resource Potion, 60"
    })
    void newResourcePotionTest(String type, String name, int restoreAmount) {

        // Two versions can be created. One for showing in UI when it can be chosen, before being tied to player,
        // and one when the player chooses it, and it gets tied to the player.

        ResourcePotion resourcePotion = new ResourcePotion(ResourcePotion.ResourcePotionType.valueOf(type));
        assertEquals(name, resourcePotion.getName());
        assertEquals(restoreAmount, resourcePotion.getRestoreAmount());

        ResourcePotion resourcePotionForPlayer = new ResourcePotion(ResourcePotion.ResourcePotionType.valueOf(type), player);
        assertEquals(name, resourcePotionForPlayer.getName());
        assertEquals(restoreAmount, resourcePotionForPlayer.getRestoreAmount());
    }

    @Test
    void addResourcePotionToInventoryTest() {
        player.addResourcePotion(lesserResourcePotion);
        player.addResourcePotion(standardResourcePotion);
        player.addResourcePotion(greaterResourcePotion);
        player.addResourcePotion(majorResourcePotion);
        assertEquals(4, player.getResourcePotions().size());
    }

    // todo test getRestoreAmount?

    @ParameterizedTest
    @ValueSource(strings = {"LESSER", "STANDARD", "GREATER", "MAJOR"})
    void usePotionTest(String type) {
        HealthPotion healthPotion = new HealthPotion(HealthPotion.HealthPotionType.valueOf(type), player);
        ResourcePotion resourcePotion = new ResourcePotion(ResourcePotion.ResourcePotionType.valueOf(type), player);
        int healthRestoreAmount = healthPotion.getRestoreAmount();
        int resourceRestoreAmount = resourcePotion.getRestoreAmount();

        player.takeDamage(50);
        int healthBeforePotion = player.getHealthPoints();
        int expectedHealthAfter = Math.min(healthBeforePotion + healthRestoreAmount, player.getMaxHealthPoints()) ;

        player.decreaseResource(50);
        int resourceBeforePotion = player.getResourcePoints();
        int expectedResourceAfter = Math.min(resourceBeforePotion + resourceRestoreAmount, player.getMaxResourcePoints());

        healthPotion.use();
        assertEquals(expectedHealthAfter, player.getHealthPoints());

        resourcePotion.use();
        assertEquals(expectedResourceAfter, player.getResourcePoints());
    }



}
