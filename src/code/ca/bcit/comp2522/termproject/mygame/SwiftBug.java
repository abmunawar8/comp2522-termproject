package ca.bcit.comp2522.termproject.mygame;

/**
 * Creates a fast-moving enemy that executes two movements for every
 * single hero turn, rewarding the player with higher points for its capture.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class SwiftBug
             extends Enemy
{
    private static final int STARTING_HEALTH = 30;
    private static final int HEAL_VALUE      = 5;
    private static final int SCORE_VALUE     = 2;

    public SwiftBug(final int xCoordinate,
                    final int yCoordinate)
    {
        super(xCoordinate, yCoordinate, STARTING_HEALTH);
    }

    @Override
    public String getSymbol()
    {
        return "(S)";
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