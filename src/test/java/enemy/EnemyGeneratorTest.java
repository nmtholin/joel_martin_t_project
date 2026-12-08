package enemy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnemyGeneratorTest {

    @Test
    void testCreateImp() {
        Enemy enemy = EnemyGenerator.create(1, 0);

        assertEquals("Imp", enemy.getName());
        assertInstanceOf(NormalEnemy.class, enemy);
    }

    @Test
    void testCreateSkeletonWarrior() {
        Enemy enemy = EnemyGenerator.create(2, 0);

        assertEquals("Skeleton Warrior", enemy.getName());
        assertInstanceOf(NormalEnemy.class, enemy);
    }

    @Test
    void testCreateMinotaur() {
        Enemy enemy = EnemyGenerator.create(3, 0);

        assertEquals("Minotaur", enemy.getName());
        assertInstanceOf(NormalEnemy.class, enemy);
    }

    @Test
    void testCreateBoss() {
        Enemy enemy = EnemyGenerator.create(1, 3);

        assertInstanceOf(Boss.class, enemy);
    }
}