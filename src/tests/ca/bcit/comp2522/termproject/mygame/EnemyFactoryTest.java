package ca.bcit.comp2522.termproject.mygame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the EnemyFactory for proper entity creation.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
class EnemyFactoryTest {

    @Test
    void testCreateRandomEnemy() {
        final int testX = 5;
        final int testY = 5;

        // Generate several enemies to ensure variety doesn't crash
        for (int i = 0; i < 10; i++) {
            final Enemy enemy = EnemyFactory.createRandomEnemy(testX, testY);
            assertNotNull(enemy, "Factory should not return null.");
            assertEquals(testX, enemy.getX());
            assertEquals(testY, enemy.getY());
        }
    }
}