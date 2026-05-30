package ca.bcit.comp2522.termproject.mygame;

import java.util.Random;

/**
 * Factory for creating random Enemy instances.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class EnemyFactory
{
    private static final int ENEMY_TYPE_COUNT = 3;
    private static final int CASE_SWIFTBUG    = 0;
    private static final int CASE_TANKBUG     = 1;

    /**
     * Creates a random enemy at the given coordinates.
     *
     * @param xCoordinate the spawn x position.
     * @param yCoordinate the spawn y position.
     * @return a concrete Enemy instance.
     */
    public static Enemy createRandomEnemy(final int xCoordinate,
                                          final int yCoordinate)
    {
        final Random rand;
        final int    choice;

        rand   = new Random();
        choice = rand.nextInt(ENEMY_TYPE_COUNT);

        return switch (choice)
        {
            case CASE_SWIFTBUG -> new SwiftBug(xCoordinate, yCoordinate);
            case CASE_TANKBUG  -> new TankBug(xCoordinate, yCoordinate);
            default            -> new BeetleBug(xCoordinate, yCoordinate);
        };
    }
}