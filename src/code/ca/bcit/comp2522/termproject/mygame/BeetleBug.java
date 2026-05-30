package ca.bcit.comp2522.termproject.mygame;

/**
 * Creates a specialized enemy that possesses a feedback mechanism,
 * creating a 25% chance to deal reciprocal damage to the hero during combat.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class BeetleBug
             extends Enemy
{
    private static final int STARTING_HEALTH = 80;
    private static final int HEAL_VALUE      = 10;
    private static final int SCORE_VALUE     = 1;

    public BeetleBug(final int xCoordinate,
                     final int yCoordinate)
    {
        super(xCoordinate, yCoordinate, STARTING_HEALTH);
    }

    @Override
    public String getSymbol()
    {
        return "(B)";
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