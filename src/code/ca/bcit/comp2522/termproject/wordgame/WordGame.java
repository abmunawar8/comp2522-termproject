package ca.bcit.comp2522.termproject.wordgame;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.time.LocalDateTime;

/**
 * Console-based word game focusing on world geography.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class WordGame
{
    private static final int    QUESTIONS_PER_ROUND      = 10;
    private static final int    MAX_ATTEMPTS             = 2;
    private static final int    STARTING_VALUE           = 0;
    private static final int    TOTAL_QUESTION_TYPES     = 3;
    private static final int    TOTAL_COUNTRY_FACTS      = 3;
    private static final int    QUESTION_COUNTRY_NAME    = 0;
    private static final int    QUESTION_COUNTRY_CAPITAL = 1;
    private static final int    ANSWERED_FIRST_ATTEMPT   = 1;
    private static final String SCORE_FILE_PATH          = "src/res/score.txt";

    private World   world;
    private Scanner consoleInput;
    private int     totalGamesPlayedCount;
    private int     totalFirstAttemptCorrectCount;
    private int     totalSecondAttemptCorrectCount;
    private int     totalIncorrectCount;

    /**
     * Initializes a new WordGame session.
     */
    public WordGame()
    {
        totalGamesPlayedCount          = STARTING_VALUE;
        totalFirstAttemptCorrectCount  = STARTING_VALUE;
        totalSecondAttemptCorrectCount = STARTING_VALUE;
        totalIncorrectCount            = STARTING_VALUE;
    }

    /**
     * Starts the main game loop.
     */
    public void play()
    {
        world        = new World();
        consoleInput = new Scanner(System.in);
        
        boolean keepPlaying;
        keepPlaying = true;

        while (keepPlaying)
        {
            playRound();
            totalGamesPlayedCount++;

            displayCurrentStats();

            while (true)
            {
                final String choice;
                System.out.print("Play again? (Yes/No): ");
                choice = consoleInput.nextLine().trim().toLowerCase();

                if (choice.equals("yes"))
                {
                    break;
                }
                else if (choice.equals("no"))
                {
                    keepPlaying = false;
                    finishGame();
                    break;
                }
                System.out.println("Error: Please enter 'Yes' or 'No'.");
            }
        }
    }

    /**
     * Displays the current game statistics including correct and incorrect answers.
     */
    private void displayCurrentStats()
    {
        System.out.println(totalGamesPlayedCount + " word game(s) played");
        System.out.println(totalFirstAttemptCorrectCount + " correct on first attempt");
        System.out.println(totalSecondAttemptCorrectCount + " correct on second attempt");
        System.out.println(totalIncorrectCount + " incorrect after two attempts");
    }

    /**
     * Runs a full round of 10 random geography questions.
     * Each question is randomly selected from the world data set.
     */
    private void playRound()
    {
        final List<Country> countryList;
        final Random        randomGenerator;

        countryList     = new ArrayList<>(world.getCountries().values());
        randomGenerator = new Random();

        for (int i = 0; i < QUESTIONS_PER_ROUND; i++)
        {
            final Country target;
            final int     questionType;
            final String  question;
            final String  answer;

            target       = countryList.get(randomGenerator.nextInt(countryList.size()));
            questionType = randomGenerator.nextInt(TOTAL_QUESTION_TYPES);

            if (questionType == QUESTION_COUNTRY_NAME)
            {
                question = "What country has " + target.getCapitalCity() + " as its capital?";
                answer   = target.getName();
            }
            else if (questionType == QUESTION_COUNTRY_CAPITAL)
            {
                question = "What is the capital of " + target.getName() + "?";
                answer   = target.getCapitalCity();
            }
            else
            {
                final String fact;
                fact     = target.getFacts()[randomGenerator.nextInt(TOTAL_COUNTRY_FACTS)];
                question = "Which country is described: " + fact;
                answer   = target.getName();
            }

            askQuestion(question, answer);
        }
    }

    /**
     * Prompts the user with a question and handles up to two attempts.
     *
     * @param questionText  the question shown to the user.
     * @param correctAnswer the correct answer for validation.
     */
    private void askQuestion(final String questionText,
                             final String correctAnswer)
    {
        System.out.println(questionText);

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++)
        {
            final String userGuess;
            userGuess = consoleInput.nextLine().trim();

            if (userGuess.equalsIgnoreCase(correctAnswer))
            {
                System.out.println("CORRECT");
                if (attempt == ANSWERED_FIRST_ATTEMPT)
                {
                    totalFirstAttemptCorrectCount++;
                }
                else
                {
                    totalSecondAttemptCorrectCount++;
                }
                return;
            }

            System.out.println("INCORRECT");
            if (attempt == ANSWERED_FIRST_ATTEMPT)
            {
                System.out.print("Try again: ");
            }
        }

        System.out.println("The correct answer was " + correctAnswer);
        totalIncorrectCount++;
    }

    /**
     * Finalizes the game session, calculates the score,
     * saves it to file, and compares it with the high score history.
     */
    private void finishGame()
    {
        Score currentScore = new Score(LocalDateTime.now(),
                                       totalGamesPlayedCount,
                                       totalFirstAttemptCorrectCount,
                                       totalSecondAttemptCorrectCount,
                                       totalIncorrectCount);
        try
        {
            List<Score> history;
            Score high;

            history = Score.readScoresFromFile(SCORE_FILE_PATH);
            high = history.stream()
                          .max(Comparator.comparingDouble(Score::getAverage))
                          .orElse(null);

            if (high == null ||
                currentScore.getAverage() > high.getAverage())
            {
                System.out.printf("CONGRATULATIONS! You are the new high score with an average of %.2f points per game; ", currentScore.getAverage());
                if (high != null)
                {
                    System.out.printf("the previous record was %.2f points per game on %s\n", high.getAverage(), high.getDateTimePlayed());
                }
                else
                {
                    System.out.println("you are the first recorded player!");
                }
            }
            else
            {
                System.out.printf("You did not beat the high score of %.2f points per game from %s\n", high.getAverage(), high.getDateTimePlayed());
            }

            Score.appendScoreToFile(currentScore, SCORE_FILE_PATH);
        }
        catch (Exception exception)
        {
            System.out.println("Error saving score.");
        }
    }
}