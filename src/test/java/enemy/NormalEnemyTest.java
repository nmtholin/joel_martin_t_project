package enemy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NormalEnemyTest {

    @Test
    void testConstructor() {
        NormalEnemy enemy = new NormalEnemy("Imp", 25, 1, 5, 10);

        assertEquals("Imp", enemy.getName());
        assertEquals(25, enemy.getHp());
        assertEquals(1, enemy.getLevel());
        assertEquals(5, enemy.getMinDamage());
        assertEquals(10, enemy.getMaxDamage());
    }

}