package ca.bcit.comp2522.termproject.mygame;

/**
 * Abstract base class for all enemy types.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public abstract class Enemy
                extends GameEntity
{
    /**
     * Constructs an Enemy at the specified location.
     *
     * @param xCoordinate  initial x position.
     * @param yCoordinate  initial y position.
     * @param healthPoints initial health value.
     */
    public Enemy(final int xCoordinate,
                 final int yCoordinate,
                 final int healthPoints)
    {
        super(xCoordinate, yCoordinate, healthPoints);
    }

    /**
     * Returns the visual symbol for the enemy.
     * @return symbol as a String.
     */
    public abstract String getSymbol();

    /**
     * Returns the amount of health restored to the hero upon capture.
     * @return healAmount as an int.
     */
    public abstract int getHealAmount();

    /**
     * Returns the score value of the enemy.
     * @return pointValue as an int.
     */
    public abstract int getPointValue();
}