package ca.bcit.comp2522.termproject.mygame;

/**
 * Creates a high-durability enemy designed to withstand significant
 * damage due to its superior starting health pool.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class TankBug
             extends Enemy
{
    private static final int STARTING_HEALTH = 150;
    private static final int HEAL_VALUE      = 20;
    private static final int SCORE_VALUE     = 1;

    public TankBug(final int xCoordinate,
                    final int yCoordinate)
    {
        super(xCoordinate, yCoordinate, STARTING_HEALTH);
    }

    @Override
    public String getSymbol()
    {
        return "(T)";
    }

    @Override
    public int getHealAmount()
    {
        return HEAL_VALUE;
    }

    @Override
    public int getPointValue()
    {
        return SCORE_VALUE;
    }
}