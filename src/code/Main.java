import ca.bcit.comp2522.termproject.wordgame.WordGame;
import javafx.application.Platform;
import java.util.Scanner;

/**
 * Entry point for the multi-game application.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class Main
{
    /**
     * Entry point for the multi-game application.
     * Provides a console menu for selecting and launching games.
     *
     * @param args command line arguments (not used)
     */
    public static void main(final String[] args)
    {
        final Scanner scanner;
        boolean running;

        scanner   = new Scanner(System.in);
        running   = true;

        while (running)
        {
            System.out.println("Press W to play the Word game.");
            System.out.println("Press N to play the Number game.");
            System.out.println("Press M to play the GridGuardian game.");
            System.out.println("Press Q to quit.");

            final String input;
            input = scanner.nextLine().trim();

            if (input.length() != 1)
            {
                System.out.println("\nError: Enter a single character.\n");
                continue;
            }

            final char choice;
            choice = Character.toUpperCase(input.charAt(0));

            switch (choice) {
                case 'W' -> {
                    WordGame wordGame;
                    wordGame = new WordGame();
                    wordGame.play();
                }
                case 'N' -> {
                    GUIHandler.launchGame("N");
                }
                case 'M' -> {
                    GUIHandler.launchGame("M");
                }
                case 'Q' -> {
                    Platform.exit();
                    running = false;
                }
                default  -> System.out.println("\nError: Invalid option. Please enter W, N, M, or Q.\n");
            }
        }
        scanner.close();
    }
}
