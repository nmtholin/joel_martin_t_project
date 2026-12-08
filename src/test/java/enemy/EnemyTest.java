package enemy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnemyTest {

    @Test
    void testEnemyAttack() {
        Enemy enemy = new Enemy("Goblin", 100, 1, 5, 10, 0.5);

        for (int i = 0; i < 100; i++) {
            int damage = enemy.enemyAttack();

            assertTrue(damage >= 5 && damage <= 10);
        }
    }

    @Test
    void testTakeDamage() {
        Enemy enemy = new Enemy("Imp", 100, 1, 5, 10, 0.5);

        enemy.takeDamage(30);

        assertEquals(70, enemy.getHp());
    }

    @Test
    void testTakeDamageBelowZero() {
        Enemy enemy = new Enemy("Imp", 100, 1, 5, 10, 0.5);

        enemy.takeDamage(150);

        assertEquals(0, enemy.getHp());
    }

    @Test
    void testIsAlive() {
        Enemy enemy = new Enemy("Imp", 100, 1, 5, 10, 0.5);

        assertTrue(enemy.isAlive());
    }

    @Test
    void testEnemyDeath() {
        Enemy enemy = new Enemy("Imp", 100, 1, 5, 10, 0.5);

        enemy.takeDamage(100);

        assertFalse(enemy.isAlive());
    }
}