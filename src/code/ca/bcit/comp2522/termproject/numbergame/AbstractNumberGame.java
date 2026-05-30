package ca.bcit.comp2522.termproject.numbergame;

import javafx.scene.control.Alert;

/**
 * Provides basic game state and utility methods for number games.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
abstract class AbstractNumberGame
         implements NumberGameActions
{
    static final int GRID_SIZE_COUNT  = 20;
    static final int STARTING_VALUE   = 0;
    static final int EMPTY_GRID_VALUE = 0;

    int[] gridNumbers;
    int   currentRandomNumber;
    int   successfulPlacementsCount;
    int   totalPlacementsAcrossGamesCount;
    int   gamesWonCount;
    int   gamesLostCount;
    int   totalGamesPlayedCount;

    /**
     * Constructs the abstract game and initializes tracking variables.
     */
    AbstractNumberGame()
    {
        gridNumbers                     = new int[GRID_SIZE_COUNT];
        successfulPlacementsCount       = STARTING_VALUE;
        totalPlacementsAcrossGamesCount = STARTING_VALUE;
        gamesWonCount                   = STARTING_VALUE;
        gamesLostCount                  = STARTING_VALUE;
        totalGamesPlayedCount           = STARTING_VALUE;
    }

    /**
     * Generates a string summary of the player's performance.
     *
     * @return A formatted string of game statistics.
     */
    public final String getScoreSummary()
    {
        final double averagePlacements;

        if (totalGamesPlayedCount == STARTING_VALUE)
        {
            averagePlacements = STARTING_VALUE;
        }
        else
        {
            averagePlacements = (double) successfulPlacementsCount / totalGamesPlayedCount;
        }

        final StringBuilder record;
        record = new StringBuilder();

        record.append("Won: ").append(gamesWonCount)
              .append(" | Lost: ").append(gamesLostCount)
              .append(" | Successful Placements: ").append(successfulPlacementsCount)
              .append(" | Average: ").append(String.format("%.2f", averagePlacements));

        return record.toString();
    }

    /**
     * Creates JavaFX Alerts.
     *
     * @param title   the window title.
     * @param header  the header text.
     * @param content the body text.
     * @param type    the type of alert (Information or Confirmation).
     * @return a configured Alert object.
     */
    public final Alert makeAlert(final String title,
                                 final String header,
                                 final String content,
                                 final String type)
    {
        final Alert alert;

        if (type.equalsIgnoreCase("Information"))
        {
            alert = new Alert(Alert.AlertType.INFORMATION);
        }
        else if (type.equalsIgnoreCase("Confirmation"))
        {
            alert = new Alert(Alert.AlertType.CONFIRMATION);
        }
        else
        {
            throw new IllegalArgumentException("Alert type isn't valid.");
        }

        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);

        return alert;
    }
}