package ca.bcit.comp2522.termproject.numbergame;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.net.URL;
import java.util.Optional;
import java.util.Random;

/**
 * Implementation of the 20-Number Challenge using JavaFX.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class NumberGame
             extends AbstractNumberGame
{
    private static final int SCENE_WIDTH_PX   = 600;
    private static final int SCENE_HEIGHT_PX  = 500;
    private static final int RANDOM_MAX_BOUND = 1000;
    private static final int RANDOM_OFFSET    = 1;
    private static final int GRID_COLUMNS     = 5;
    private static final int BUTTON_WIDTH_PX  = 80;
    private static final int BUTTON_HEIGHT_PX = 60;
    private static final int SPACING_PX       = 20;
    private static final int GAP_PX           = 10;
    private static final int RESULT_VICTORY   = 0;
    private static final int RESULT_NO_MOVES  = 1;
    private static final int RESULT_BAD_SPOT  = 2;

    private final Button[] buttons;
    private final Label    statusLabel;
    private final Random   randomGenerator;

    /**
     * Initializes the UI components and random generator.
     */
    public NumberGame()
    {
        super();
        buttons         = new Button[GRID_SIZE_COUNT];
        statusLabel     = new Label("Welcome! Click 'Start' to begin.");
        randomGenerator = new Random();
    }

    /**
     * Starts the JavaFX application and initializes the main scene.
     *
     * @param primaryStage the primary stage for this application.
     */
    public void loadGame(final Stage primaryStage)
    {
        final VBox  root;
        final Scene scene;
        final URL   cssFileUrl;

        root  = createMainLayout();
        scene = new Scene(root, SCENE_WIDTH_PX, SCENE_HEIGHT_PX);

        cssFileUrl = getClass().getResource("/styles.css");

        if (cssFileUrl != null)
        {
            scene.getStylesheets().add(cssFileUrl.toExternalForm());
        }

        primaryStage.setTitle("20-Number Challenge (JavaFX)");
        primaryStage.setScene(scene);
        primaryStage.show();

        showStartDialog();
    }

    /**
     * Creates the main UI layout including the grid and status label.
     *
     * @return the constructed VBox layout for the scene.
     */
    private VBox createMainLayout()
    {
        final VBox     root;
        final GridPane grid;

        root = new VBox(SPACING_PX);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(SPACING_PX));
        root.getStyleClass().add("root-box");

        statusLabel.getStyleClass().add("label");

        grid = new GridPane();
        grid.setHgap(GAP_PX);
        grid.setVgap(GAP_PX);
        grid.setAlignment(Pos.CENTER);

        for (int i = 0; i < GRID_SIZE_COUNT; i++)
        {
            final int index;
            index = i;

            buttons[i] = new Button("[ ]");
            buttons[i].setPrefSize(BUTTON_WIDTH_PX, BUTTON_HEIGHT_PX);
            buttons[i].getStyleClass().add("button");
            buttons[i].setOnAction(e -> placeNumber(index));

            grid.add(buttons[i], i % GRID_COLUMNS, i / GRID_COLUMNS);
        }

        root.getChildren().addAll(statusLabel, grid);
        return root;
    }

    /**
     * Displays the initial welcome dialog and starts a new game.
     */
    private void showStartDialog()
    {
        final Alert welcomeAlert;
        welcomeAlert = makeAlert("Welcome", null, "Welcome to the 20-Numbers Game! Click OK to start.", "Information");
        welcomeAlert.showAndWait();
        setNewGame();
    }

    /**
     * Resets the game state and prepares a new round.
     * Clears the grid and generates the first random number.
     */
    @Override
    public void setNewGame()
    {
        gridNumbers               = new int[GRID_SIZE_COUNT];
        successfulPlacementsCount = STARTING_VALUE;

        for (final Button button : buttons)
        {
            button.setText("[ ]");
            button.setDisable(false);
        }

        generateNumber();
    }

    /**
     * Generates a new random number for the player to place.
     * Ends the game if no valid moves are available.
     */
    @Override
    public void generateNumber()
    {
        do
        {
            currentRandomNumber = randomGenerator.nextInt(RANDOM_MAX_BOUND) + RANDOM_OFFSET;
        }
        while (isNumberUsed(currentRandomNumber));

        if (!canPlaceNumber(currentRandomNumber))
        {
            endGame(false, currentRandomNumber, RESULT_NO_MOVES);
        }
        else
        {
            statusLabel.setText("Next number: " + currentRandomNumber + " - Select a slot.");
        }
    }

    /**
     * Checks whether a number has already been placed on the grid.
     *
     * @param number the number to check.
     * @return true if the number is already used, false otherwise.
     */
    private boolean isNumberUsed(final int number)
    {
        for (final int current : gridNumbers)
        {
            if (current == number)
            {
                return true;
            }
        }
        return false;
    }

    /**
     * Determines whether a given number can be placed on the grid
     * according to the game rules.
     *
     * @param value the number to check.
     * @return true if the number can be placed, false otherwise.
     */
    @Override
    public boolean canPlaceNumber(final int value)
    {
        for (int i = 0; i < GRID_SIZE_COUNT; i++)
        {
            if (gridNumbers[i] == EMPTY_GRID_VALUE &&
                isValidMove(i, value))
            {
                return true;
            }
        }
        return false;
    }

    /**
     * Determines whether placing a value at a specific index is valid
     * according to the game rules.
     *
     * @param index the grid position.
     * @param value the number to place.
     * @return true if the move is valid, false otherwise.
     */
    private boolean isValidMove(final int index,
                                final int value)
    {
        for (int i = 0; i < index; i++)
        {
            if (gridNumbers[i] != EMPTY_GRID_VALUE &&
                gridNumbers[i] > value)
            {
                return false;
            }
        }

        for (int i = index + 1; i < GRID_SIZE_COUNT; i++)
        {
            if (gridNumbers[i] != EMPTY_GRID_VALUE &&
                gridNumbers[i] < value)
            {
                return false;
            }
        }

        return true;
    }

    /**
     * Attempts to place the current number at the selected grid index.
     * Updates game state and checks for win/loss conditions.
     *
     * @param index the position in the grid where the number is placed.
     */
    @Override
    public void placeNumber(final int index)
    {
        if (gridNumbers[index] != EMPTY_GRID_VALUE)
        {
            return;
        }

        if (isValidMove(index, currentRandomNumber))
        {
            gridNumbers[index] = currentRandomNumber;
            buttons[index].setText(String.valueOf(currentRandomNumber));

            successfulPlacementsCount++;
            totalPlacementsAcrossGamesCount++;

            if (successfulPlacementsCount == GRID_SIZE_COUNT)
            {
                endGame(true, currentRandomNumber, RESULT_VICTORY);
            }
            else
            {
                generateNumber();
            }
        }
        else
        {
            endGame(false, currentRandomNumber, RESULT_BAD_SPOT);
        }
    }

    /**
     * Handles the end-of-game logic including score updates,
     * alerts, and restarting or exiting the application.
     *
     * @param win        whether the player won the game.
     * @param lastNumber the last number generated or placed.
     * @param reasonCode the reason the game ended (win, invalid move, no moves left).
     */
    private void endGame(final boolean win,
                         final int lastNumber,
                         final int reasonCode)
    {
        totalGamesPlayedCount++;

        if (win)
        {
            gamesWonCount++;
        }
        else
        {
            gamesLostCount++;
        }

        final String     header;
        final String     content;
        final Alert      confirmAlert;
        final ButtonType tryAgain;
        final ButtonType quit;

        header = win ? "Congratulations!" : switch (reasonCode)
        {
            case RESULT_NO_MOVES -> "No valid moves left for " + lastNumber;
            case RESULT_BAD_SPOT -> lastNumber + " was placed incorrectly!";
            default -> "Game Over";
        };

        content = getScoreSummary() + "\nTry again?";
        confirmAlert = makeAlert("Game Over", header, content, "Confirmation");

        tryAgain = new ButtonType("Try Again");
        quit     = new ButtonType("Quit");
        confirmAlert.getButtonTypes().setAll(tryAgain, quit);

        final Optional<ButtonType> result;
        result = confirmAlert.showAndWait();

        if (result.isPresent() &&
            result.get() == tryAgain)
        {
            setNewGame();
        }
        else
        {
            ((Stage) statusLabel.getScene().getWindow()).close();
        }
    }
}