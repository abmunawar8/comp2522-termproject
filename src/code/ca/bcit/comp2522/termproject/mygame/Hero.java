package ca.bcit.comp2522.termproject.mygame;

/**
 * Represents the player-controlled hero.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public class Hero
       extends GameEntity
{
    private static final int MAX_HEALTH_POINTS = 100;

    /**
     * Constructs a Hero at the specified location.
     *
     * @param xCoordinate initial x position.
     * @param yCoordinate initial y position.
     */
    public Hero(final int xCoordinate,
                final int yCoordinate)
    {
        super(xCoordinate, yCoordinate, MAX_HEALTH_POINTS);
    }

    /**
     * Restores health up to the maximum limit.
     *
     * @param amount the health to restore.
     */
    public final void heal(final int amount)
    {
        this.takeDamage(-amount);
        if (this.getHealth() > MAX_HEALTH_POINTS)
        {
            this.setHealth(MAX_HEALTH_POINTS);
        }
    }

    /**
     * Internal helper to cap health by calculating the adjustment needed.
     * Since healthPoints is private in GameEntity, we use takeDamage to adjust.
     *
     * @param health the target health value
     */
    private void setHealth(final int health)
    {
        final int currentHealth;
        final int healthAdjustment;

        currentHealth    = getHealth();
        healthAdjustment = currentHealth - health;

        this.takeDamage(healthAdjustment);
    }
}