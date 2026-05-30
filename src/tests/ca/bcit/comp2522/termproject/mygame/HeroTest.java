package ca.bcit.comp2522.termproject.mygame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the Hero class for health and damage logic.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
class HeroTest {
    private Hero hero;

    @BeforeEach
    void setUp() {
        // Initialize hero at a neutral position
        hero = new Hero(5, 5);
    }

    @Test
    void testInitialHealth() {
        assertEquals(100, hero.getHealth(), "Hero should start with 100 HP.");
    }

    @Test
    void testTakeDamage() {
        hero.takeDamage(20);
        assertEquals(80, hero.getHealth(), "Hero HP should be 80 after 20 damage.");
    }

    @Test
    void testHealingLogic() {
        hero.takeDamage(50); // HP is now 50
        hero.heal(20);
        assertEquals(70, hero.getHealth(), "Hero HP should be 70 after healing 20.");
    }

    @Test
    void testHealingCap() {
        hero.takeDamage(10); // HP is now 90
        hero.heal(50);      // Healing past the 100 limit
        assertEquals(100, hero.getHealth(), "Hero HP must never exceed 100.");
    }
}