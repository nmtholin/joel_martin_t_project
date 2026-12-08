package enemy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BossTest {

    @Test
    void testSpecialAttack() {
        Boss boss = new Boss("Demon King", 100, 1, 10, 10, 5);
        assertEquals(5, boss.getSpecialAttack());

    }
    @Test
    void testEnemyAttack() {
        Boss boss = new Boss("Demon King", 100, 1, 10, 10, 5);
        assertEquals(15, boss.enemyAttack());
    }
}
