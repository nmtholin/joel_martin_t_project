package enemy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BossNameGeneratorTest {

    @Test
    void testGenerateNotNull() {
        String name = BossNameGenerator.generate();

        assertNotNull(name);
    }

    @Test
    void testGenerateNotEmpty() {
        String name = BossNameGenerator.generate();

        assertFalse(name.isBlank());
    }
}