package ca.bcit.comp2522.termproject.mygame;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Verifies that all Enemy subclasses have correct symbols and stats.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
class EnemyTest {

    @Test
    void testSwiftBugStats() {
        final Enemy swift = new SwiftBug(0, 0);
        assertEquals("(S)", swift.getSymbol());
        assertEquals(2, swift.getPointValue());
        assertEquals(5, swift.getHealAmount());
    }

    @Test
    void testTankBugStats() {
        final Enemy tank = new TankBug(0, 0);
        assertEquals("(T)", tank.getSymbol());
        assertEquals(1, tank.getPointValue());
        assertEquals(20, tank.getHealAmount());
    }

    @Test
    void testBeetleBugStats() {
        final Enemy beetle = new BeetleBug(0, 0);
        assertEquals("(B)", beetle.getSymbol());
        assertEquals(1, beetle.getPointValue());
    }
}