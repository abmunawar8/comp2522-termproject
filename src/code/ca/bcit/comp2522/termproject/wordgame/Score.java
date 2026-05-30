package ca.bcit.comp2522.termproject.wordgame;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Handles game scoring logic and persistence to file.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class Score
{
    private static final int FIRST_ATTEMPT_POINTS  = 2;
    private static final int SECOND_ATTEMPT_POINTS = 1;
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final LocalDateTime dateTimePlayed;
    private final int           gamesPlayedCount;
    private final int           correctFirstAttemptCount;
    private final int           correctSecondAttemptCount;
    private final int           incorrectAfterTwoAttemptsCount;

    /**
     * Constructs a Score record.
     */
    public Score(final LocalDateTime dateTimePlayed,
                 final int           gamesCount,
                 final int           firstAttemptCount,
                 final int           secondAttemptCount,
                 final int           incorrectCount)
    {
        this.dateTimePlayed                 = dateTimePlayed;
        this.gamesPlayedCount               = gamesCount;
        this.correctFirstAttemptCount       = firstAttemptCount;
        this.correctSecondAttemptCount      = secondAttemptCount;
        this.incorrectAfterTwoAttemptsCount = incorrectCount;
    }

    /**
     * Calculates total score based on attempts.
     * @return total points as an integer.
     */
    public int getScore()
    {
        return (correctFirstAttemptCount * FIRST_ATTEMPT_POINTS) +
                (correctSecondAttemptCount * SECOND_ATTEMPT_POINTS);
    }

    /**
     * Calculates the average score per game.
     * @return average as a double.
     */
    public double getAverage()
    {
        return (double) getScore() / gamesPlayedCount;
    }

    /**
     * Gets the timestamp of the game.
     * @return LocalDateTime object.
     */
    public LocalDateTime getDateTimePlayed()
    {
        return dateTimePlayed;
    }

    /**
     * Returns a formatted string representation of the score record.
     *
     * @return formatted score summary string.
     */
    @Override
    public String toString() {
        return String.format(
                "Date and Time: %s\nGames Played: %d\nCorrect First Attempts: %d\n" +
                        "Correct Second Attempts: %d\nIncorrect Attempts: %d\nScore: %d points\n",
                dateTimePlayed.format(FORMATTER),
                gamesPlayedCount,
                correctFirstAttemptCount,
                correctSecondAttemptCount,
                incorrectAfterTwoAttemptsCount,
                getScore()
        );
    }

    /**
     * Appends a score record to a text file.
     * @param score    the score to save.
     * @param filename the destination file.
     * @throws IOException if file access fails.
     */
    public static void appendScoreToFile(final Score  score,
                                         final String filename)
            throws IOException
    {
        try (final FileWriter fileWriter = new FileWriter(filename, true))
        {
            fileWriter.write(score.toString() + "\n");
        }
    }

    /**
     * Reads all scores from a specified file.
     * @param filename the file to read.
     * @return a List of Score objects.
     * @throws IOException if file access fails.
     */
    public static List<Score> readScoresFromFile(final String filename)
            throws IOException
    {
        final List<Score> scores;
        final File        file;

        scores = new ArrayList<>();
        file   = new File(filename);

        if (!file.exists())
        {
            return scores;
        }

        try (final Scanner fileScanner = new Scanner(file))
        {
            while (fileScanner.hasNextLine())
            {
                final String dateInfo;
                final int    games;
                final int    first;
                final int    second;
                final int    incorrect;

                dateInfo  = fileScanner.nextLine().replace("Date and Time: ", "");
                games     = Integer.parseInt(fileScanner.nextLine().replace("Games Played: ", ""));
                first     = Integer.parseInt(fileScanner.nextLine().replace("Correct First Attempts: ", ""));
                second    = Integer.parseInt(fileScanner.nextLine().replace("Correct Second Attempts: ", ""));
                incorrect = Integer.parseInt(fileScanner.nextLine().replace("Incorrect Attempts: ", ""));

                fileScanner.nextLine();

                if (fileScanner.hasNextLine())
                {
                    fileScanner.nextLine();
                }

                scores.add(new Score(LocalDateTime.parse(dateInfo, FORMATTER),
                                     games, first, second, incorrect));
            }
        }
        return scores;
    }
}