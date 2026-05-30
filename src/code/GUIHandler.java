import ca.bcit.comp2522.termproject.mygame.GridGuardian;
import ca.bcit.comp2522.termproject.numbergame.NumberGame;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

/**
 * Orchestrates the JavaFX lifecycle to allow multiple GUI games to run.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public class GUIHandler
       extends Application
{
    private static final int     THREAD_SLEEP_MS = 50;
    private static       Stage   primaryStage;
    private static       boolean isStarted       = false;

    /**
     * Initializes the JavaFX toolkit and captures the primary stage.
     *
     * @param stage the primary stage for this application.
     */
    @Override
    public void start(final Stage stage)
    {
        primaryStage = stage;
        isStarted    = true;

        Platform.setImplicitExit(false);
    }

    /**
     * Launches the specified game type on the JavaFX thread.
     *
     * @param gameType the String identifier for the game ('M' or 'N').
     */
    public static void launchGame(final String gameType)
    {
        if (!isStarted)
        {
            new Thread(() -> Application.launch(GUIHandler.class)).start();

            while (primaryStage == null)
            {
                try
                {
                    Thread.sleep(THREAD_SLEEP_MS);
                }
                catch (final Exception _) {}
            }
        }

        Platform.runLater(() ->
        {
            if (gameType.equals("M"))
            {
                new GridGuardian().loadGame(primaryStage);
            }
            else if (gameType.equals("N"))
            {
                new NumberGame().loadGame(primaryStage);
            }
            primaryStage.show();
        });
    }
}