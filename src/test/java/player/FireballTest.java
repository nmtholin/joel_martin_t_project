package player;

import enemy.Enemy;
import enemy.EnemyGenerator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FireballTest {

    private final Mage player;
    private final Enemy enemy;

    private FireballTest() {
        player = new Mage("Test");
        enemy = EnemyGenerator.create(1, 0);
    }

    @Test
    void getNameTest() {
        assertEquals("Fireball", player.getFireball().getName());
    }

    @Test
    void castTest() {
        int enemyHealthBefore = enemy.getHp();
        int playerResource = player.getResourcePoints();
        int expectedResourceAfter = playerResource - 5;

        player.getFireball().cast(enemy);

        assertTrue(enemy.getHp() < enemyHealthBefore);
        assertEquals(player.getResourcePoints(), expectedResourceAfter);

        assertThrows(NullPointerException.class, () -> player.getFireball().cast(null));

    }

}
