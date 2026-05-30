package ca.bcit.comp2522.termproject.mygame;

/**
 * Represents a generic entity within the game grid.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
abstract class GameEntity
{
    private int xCoordinate;
    private int yCoordinate;
    private int healthPoints;

    /**
     * Constructs a GameEntity with specified coordinates and health.
     *
     * @param xCoordinate  the initial x-axis position.
     * @param yCoordinate  the initial y-axis position.
     * @param healthPoints the initial health of the entity.
     */
    public GameEntity(final int xCoordinate,
                      final int yCoordinate,
                      final int healthPoints)
    {
        this.xCoordinate  = xCoordinate;
        this.yCoordinate  = yCoordinate;
        this.healthPoints = healthPoints;
    }

    /**
     * Returns the current x-coordinate.
     * @return x-coordinate as an int.
     */
    public final int getX()
    {
        return xCoordinate;
    }

    /**
     * Returns the current y-coordinate.
     * @return y-coordinate as an int.
     */
    public final int getY()
    {
        return yCoordinate;
    }

    /**
     * Returns the current health points.
     * @return healthPoints as an int.
     */
    public final int getHealth()
    {
        return healthPoints;
    }

    /**
     * Sets the x-coordinate.
     * @param xCoordinate the new position.
     */
    public final void setX(final int xCoordinate)
    {
        this.xCoordinate = xCoordinate;
    }

    /**
     * Sets the y-coordinate.
     * @param yCoordinate the new position.
     */
    public final void setY(final int yCoordinate)
    {
        this.yCoordinate = yCoordinate;
    }

    /**
     * Reduces health points by the specified amount.
     * @param amount the damage taken.
     */
    public final void takeDamage(final int amount)
    {
        this.healthPoints -= amount;
    }
}