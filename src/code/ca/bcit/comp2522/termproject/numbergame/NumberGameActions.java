package ca.bcit.comp2522.termproject.numbergame;

/**
 * Defines the required actions for a number-based game.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public interface NumberGameActions
{
    /**
     * Generates a new random number for the game.
     */
    void generateNumber();

    /**
     * Determines if a number can be placed in any available slot.
     *
     * @param value the integer value to check.
     * @return true if placement is possible, false otherwise.
     */
    boolean canPlaceNumber(final int value);

    /**
     * Places the current number into the specified grid index.
     *
     * @param index the position in the grid.
     */
    void placeNumber(final int index);

    /**
     * Resets the game for a new round.
     */
    void setNewGame();
}