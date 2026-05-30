package ca.bcit.comp2522.termproject.mygame;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Grid Guardian game implementation using JavaFX.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public class GridGuardian
{
    private static final int    GRID_DIMENSION_COUNT   = 10;
    private static final int    TRAP_COUNT             = 10;
    private static final int    STARTING_ENEMY_COUNT   = 2;
    private static final int    TRAP_DAMAGE_POINTS     = 15;
    private static final int    BASE_COMBAT_DAMAGE     = 40;
    private static final double BEETLE_CHANCE_VALUE    = 0.25;
    private static final int    SCENE_WIDTH_PX         = 1000;
    private static final int    SCENE_HEIGHT_PX        = 850;
    private static final int    SPACING_LARGE_PX       = 30;
    private static final int    SPACING_MEDIUM_PX      = 25;
    private static final int    SPACING_SMALL_PX       = 20;
    private static final int    STARTING_VALUE         = 0;
    private static final int    ONE_LESS               = 1;
    private static final int    CELL_SIZE_PX           = 50;
    private static final int    DPAD_GAP_PX            = 5;
    private static final int    HERO_CATCH_DISTANCE    = 1;
    private static final double BEETLE_REFLECT_PORTION = 0.25;
    private static final double BEETLE_DAMAGE_PORTION  = 0.75;
    private static final String COLOR_HERO_CATCH       = "#FFD700";
    private static final String COLOR_ENEMY_CATCH      = "#DA70D6";
    private static final int    LEGEND_SPACING_PX      = 15;
    private static final int    INDEX_ZERO             = 0;
    private static final int    INDEX_ONE              = 1;
    private static final int    DPAD_BUTTON_SIZE_PX    = 40;
    private static final int    SAFE_ZONE_SIZE_OFFSET  = 1;
    private static final int    MOVE_UP_INDEX          = 0;
    private static final int    MOVE_DOWN_INDEX        = 1;
    private static final int    MOVE_LEFT_INDEX        = 2;
    private static final int    MOVE_RIGHT_INDEX       = 3;
    private static final int    MIN_GRID_INDEX         = 0;
    private static final int    DPAD_CENTER            = 1;
    private static final int    DPAD_TOP               = 0;
    private static final int    DPAD_BOTTOM            = 2;
    private static final int    DPAD_LEFT              = 0;
    private static final int    DPAD_RIGHT             = 2;
    private static final int    X_COORDINATE_ZERO      = 0;
    private static final int    Y_COORDINATE_ZERO      = 0;
    private static final int    X_COORDINATE_PLUS_ONE  = 1;
    private static final int    X_COORDINATE_MINUS_ONE = -1;
    private static final int    Y_COORDINATE_PLUS_ONE  = 1;
    private static final int    Y_COORDINATE_MINUS_ONE = -1;

    private static final int[] DELTA_X = {0, 0, -1, 1};
    private static final int[] DELTA_Y = {-1, 1, 0, 0};

    private final Label               statsLabel;
    private final Label               caughtLabel;
    private final Label               roundMoveLabel;
    private final Map<String, String> catchHighlights;
    private final GridPane            grid;
    private final List<Enemy>         enemies;
    private final List<int[]>         traps;
    private final Random              randomGenerator;

    private Hero    hero;
    private int[]   safeZoneTopLeft;
    private int     totalScore;
    private int     enemiesCaughtCount;
    private int     movesInCurrentRound;
    private int     totalMovesAcrossSessions;
    private int     roundsPlayedTotal;
    private int     winsCount;
    private int     lossesCount;

    /**
     * Initializes game state and UI labels.
     */
    public GridGuardian()
    {
        statsLabel               = new Label();
        caughtLabel              = new Label("Enemies Caught: 0");
        roundMoveLabel           = new Label("Moves (Round): 0");
        catchHighlights          = new HashMap<>();
        grid                     = new GridPane();
        enemies                  = new ArrayList<>();
        traps                    = new ArrayList<>();
        randomGenerator          = new Random();
        totalScore               = STARTING_VALUE;
        enemiesCaughtCount       = STARTING_VALUE;
        totalMovesAcrossSessions = STARTING_VALUE;
        roundsPlayedTotal        = STARTING_VALUE;
        winsCount                = STARTING_VALUE;
        lossesCount              = STARTING_VALUE;
    }

    /**
     * Prepares the game UI and sets up the primary scene.
     *
     * @param stage the stage provided by the GUIHandler.
     */
    public void loadGame(final Stage stage)
    {
        final Scene scene;
        final HBox  header;
        final VBox  gameContainer;
        final VBox  glossary;
        final HBox  root;
        final URL   cssFileUrl;

        setupNewRound();

        header = new HBox(SPACING_SMALL_PX, statsLabel, caughtLabel, roundMoveLabel);
        header.getStyleClass().add("stats-header");
        header.setAlignment(Pos.CENTER);

        grid.setAlignment(Pos.CENTER);
        gameContainer = new VBox(SPACING_MEDIUM_PX, header, grid, createMovementButtons());
        gameContainer.setAlignment(Pos.CENTER);
        HBox.setHgrow(gameContainer, Priority.ALWAYS);

        glossary = createGlossary();
        root     = new HBox(SPACING_LARGE_PX, gameContainer, glossary);
        root.getStyleClass().add("main-root");

        scene      = new Scene(root, SCENE_WIDTH_PX, SCENE_HEIGHT_PX);
        cssFileUrl = getClass().getResource("/styles.css");

        if (cssFileUrl != null)
        {
            scene.getStylesheets().add(cssFileUrl.toExternalForm());
        }

        stage.setScene(scene);
        stage.setTitle("The Grid Guardian");
        stage.setOnCloseRequest(event -> saveStatsToFile("src/res/mygame_stats.txt"));
        stage.show();
    }

    /**
     * Resets round-specific variables and regenerates game entities.
     */
    private void setupNewRound()
    {
        int heroStartLine;
        int heroStartColumn;

        grid.getChildren().clear();
        traps.clear();
        enemies.clear();
        catchHighlights.clear();
        movesInCurrentRound = STARTING_VALUE;

        safeZoneTopLeft = new int[]{
                randomGenerator.nextInt(GRID_DIMENSION_COUNT - ONE_LESS),
                randomGenerator.nextInt(GRID_DIMENSION_COUNT - ONE_LESS)
        };

        do
        {
            heroStartColumn = randomGenerator.nextInt(GRID_DIMENSION_COUNT);
            heroStartLine   = randomGenerator.nextInt(GRID_DIMENSION_COUNT);
        }
        while (isInsideSafeZone(heroStartColumn, heroStartLine));

        hero = new Hero(heroStartColumn, heroStartLine);

        while (traps.size() < TRAP_COUNT)
        {
            final int trapColumn;
            final int trapLine;
            trapColumn = randomGenerator.nextInt(GRID_DIMENSION_COUNT);
            trapLine   = randomGenerator.nextInt(GRID_DIMENSION_COUNT);

            if (!isInsideSafeZone(trapColumn, trapLine) &&
                !(trapColumn == heroStartColumn &&
                trapLine == heroStartLine))
            {
                traps.add(new int[]{trapColumn, trapLine});
            }
        }

        while (enemies.size() < STARTING_ENEMY_COUNT)
        {
            final int enemyColumn;
            final int enemyLine;
            boolean   occupied;

            enemyColumn = randomGenerator.nextInt(GRID_DIMENSION_COUNT);
            enemyLine   = randomGenerator.nextInt(GRID_DIMENSION_COUNT);
            occupied    = (enemyColumn == hero.getX() &&
                           enemyLine == hero.getY());

            for (final Enemy other : enemies)
            {
                if (other.getX() == enemyColumn &&
                    other.getY() == enemyLine)
                {
                    occupied = true;
                }
            }

            if (!occupied &&
                !isInsideSafeZone(enemyColumn, enemyLine))
            {
                enemies.add(EnemyFactory.createRandomEnemy(enemyColumn, enemyLine));
            }
        }
        updateBoard();
    }

    /**
     * Moves the hero and triggers enemy logic and game state checks.
     *
     * @param deltaX direction on the horizontal axis.
     * @param deltaY direction on the vertical axis.
     */
    private void moveHero(final int deltaX,
                          final int deltaY)
    {
        final int newXCoordinate;
        final int newYCoordinate;

        newXCoordinate = Math.max(MIN_GRID_INDEX, Math.min(GRID_DIMENSION_COUNT - ONE_LESS, hero.getX() + deltaX));
        newYCoordinate = Math.max(MIN_GRID_INDEX, Math.min(GRID_DIMENSION_COUNT - ONE_LESS, hero.getY() + deltaY));

        hero.setX(newXCoordinate);
        hero.setY(newYCoordinate);
        totalMovesAcrossSessions++;
        movesInCurrentRound++;

        for (final int[] trapLocation : traps)
        {
            if (trapLocation[INDEX_ZERO] == newXCoordinate &&
                trapLocation[INDEX_ONE] == newYCoordinate)
            {
                hero.takeDamage(TRAP_DAMAGE_POINTS);
            }
        }

        enemies.forEach(enemy -> {
            moveEnemyRandomly(enemy);
            if (enemy instanceof SwiftBug)
            {
                moveEnemyRandomly(enemy);
            }
        });

        checkGameState();
        updateBoard();
    }

    /**
     * Executes logic to determine if the game has ended or an enemy was caught.
     */
    private void checkGameState()
    {
        final Iterator<Enemy> enemyIterator;
        enemyIterator = enemies.iterator();

        while (enemyIterator.hasNext())
        {
            final Enemy currentEnemy;
            final int   manhattanDistance;

            currentEnemy      = enemyIterator.next();
            manhattanDistance = Math.abs(hero.getX() - currentEnemy.getX()) +
                                Math.abs(hero.getY() - currentEnemy.getY());

            if (manhattanDistance <= HERO_CATCH_DISTANCE)
            {
                enemiesCaughtCount++;
                totalScore += currentEnemy.getPointValue();

                catchHighlights.put(hero.getX() + "," + hero.getY(), COLOR_HERO_CATCH);
                catchHighlights.put(currentEnemy.getX() + "," + currentEnemy.getY(), COLOR_ENEMY_CATCH);

                handleCombat(currentEnemy);
                enemyIterator.remove();
            }
        }

        updateBoard();

        for (final Enemy enemyEntity : enemies)
        {
            if (isInsideSafeZone(enemyEntity.getX(), enemyEntity.getY()))
            {
                Platform.runLater(() -> endGame(false, "Enemy breached the Safe Zone!"));
                return;
            }
        }

        if (hero.getHealth() <= STARTING_VALUE)
        {
            Platform.runLater(() -> endGame(false, "Hero health depleted!"));
        }
        else if (enemies.isEmpty())
        {
            winsCount++;
            roundsPlayedTotal++;
            Platform.runLater(() -> endGame(true, "CONGRATULATIONS! Round Cleared."));
        }
    }

    /**
     * Resolves damage and healing during enemy encounters.
     *
     * @param enemyEntity the enemy being engaged.
     */
    private void handleCombat(final Enemy enemyEntity)
    {
        if (enemyEntity instanceof BeetleBug)
        {
            if (randomGenerator.nextDouble() < BEETLE_CHANCE_VALUE)
            {
                hero.takeDamage((int)(BEETLE_REFLECT_PORTION * BASE_COMBAT_DAMAGE));
                enemyEntity.takeDamage((int)(BEETLE_DAMAGE_PORTION * BASE_COMBAT_DAMAGE));
            }
            else
            {
                enemyEntity.takeDamage(BASE_COMBAT_DAMAGE);
            }
        }
        hero.heal(enemyEntity.getHealAmount());
    }

    /**
     * Displays the round result and handles user decision to continue or quit.
     *
     * @param win    victory status.
     * @param reason the descriptive string for the game end.
     */
    private void endGame(final boolean win,
                         final String reason)
    {
        final String     alertMessage;
        final Alert      endAlert;
        final ButtonType yesButton;
        final ButtonType noButton;

        if (!win)
        {
            lossesCount++;
        }

        alertMessage = String.format("%s\n\n--- Current Stats ---\nScore: %d\nEnemies Caught: %d\n\nTry again?",
                reason, totalScore, enemiesCaughtCount);

        endAlert  = new Alert(Alert.AlertType.CONFIRMATION, alertMessage, ButtonType.YES, ButtonType.NO);
        yesButton = ButtonType.YES;
        noButton  = ButtonType.NO;

        endAlert.setTitle(win ? "Victory!" : "Game Over");

        endAlert.showAndWait().ifPresent(response ->
        {
            if (response == yesButton)
            {
                setupNewRound();
            }
            else
            {
                saveStatsToFile("src/res/mygame_stats.txt");
                ((Stage) grid.getScene().getWindow()).close();
            }
        });
    }

    /**
     * Persists session statistics to a local text file.
     *
     * @param filename the path to the save file.
     */
    private void saveStatsToFile(final String filename)
    {
        try (final FileWriter fileWriter = new FileWriter(filename, true))
        {
            final String statsSummary;
            statsSummary = String.format(
                    "--- Session Date: %s ---\n" +
                            "Final Score: %d\n" +
                            "Enemies Caught: %d\n" +
                            "Wins: %d\n" +
                            "Losses: %d\n" +
                            "Total Moves: %d\n" +
                            "Rounds Played: %d\n\n",
                    getFormattedDateTime(),
                    totalScore,
                    enemiesCaughtCount,
                    winsCount,
                    lossesCount,
                    totalMovesAcrossSessions,
                    roundsPlayedTotal
            );
            fileWriter.write(statsSummary);
        }
        catch (final IOException e)
        {
            System.err.println("Could not save session stats: " + e.getMessage());
        }
    }

    /**
     * Refreshes the GUI grid based on current object positions.
     */
    private void updateBoard()
    {
        grid.getChildren().clear();

        statsLabel.setText(String.format("Hero HP: %d | Total Moves: %d | Wins: %d | Losses: %d",
                hero.getHealth(), totalMovesAcrossSessions, winsCount, lossesCount));
        caughtLabel.setText("Enemies Caught: " + enemiesCaughtCount);
        roundMoveLabel.setText("Moves (Round): " + movesInCurrentRound);

        for (int r = 0; r < GRID_DIMENSION_COUNT; r++)
        {
            for (int c = 0; c < GRID_DIMENSION_COUNT; c++)
            {
                final StackPane cell;
                cell = new StackPane();
                cell.setPrefSize(CELL_SIZE_PX, CELL_SIZE_PX);
                cell.getStyleClass().add("grid-cell");

                if (isInsideSafeZone(c, r))
                {
                    cell.getStyleClass().add("cell-safe");
                }
                else if (isTrapAt(c, r))
                {
                    cell.getStyleClass().add("cell-trap");
                }
                else if (catchHighlights.containsKey(c + "," + r))
                {
                    final String highlightColor;
                    highlightColor = catchHighlights.get(c + "," + r);
                    if (highlightColor.equals(COLOR_HERO_CATCH))
                    {
                        cell.getStyleClass().add("cell-highlight-hero");
                    }
                    else
                    {
                        cell.getStyleClass().add("cell-highlight-enemy");
                    }
                }

                if (hero.getX() == c &&
                    hero.getY() == r)
                {
                    final Label heroLabel;
                    heroLabel = new Label("H");
                    heroLabel.getStyleClass().add("hero-label");
                    cell.getChildren().add(heroLabel);
                }

                for (final Enemy enemyEntity : enemies)
                {
                    if (enemyEntity.getX() == c &&
                        enemyEntity.getY() == r)
                    {
                        final Label enemyLabel;
                        enemyLabel = new Label(enemyEntity.getSymbol());
                        enemyLabel.getStyleClass().add("enemy-label");
                        cell.getChildren().add(enemyLabel);
                    }
                }
                grid.add(cell, c, r);
            }
        }
    }

    /**
     * Checks if a coordinate falls within the Safe Zone.
     *
     * @param xCoordinate column position.
     * @param yCoordinate row position.
     * @return true if inside, false otherwise.
     */
    private boolean isInsideSafeZone(final int xCoordinate,
                                     final int yCoordinate)
    {
        return (xCoordinate >= safeZoneTopLeft[INDEX_ZERO] &&
                xCoordinate <= safeZoneTopLeft[INDEX_ZERO] + SAFE_ZONE_SIZE_OFFSET &&
                yCoordinate >= safeZoneTopLeft[INDEX_ONE] &&
                yCoordinate <= safeZoneTopLeft[INDEX_ONE] + SAFE_ZONE_SIZE_OFFSET);
    }

    /**
     * Checks if a coordinate contains a trap.
     *
     * @param xCoordinate column position.
     * @param yCoordinate row position.
     * @return true if trap present.
     */
    private boolean isTrapAt(final int xCoordinate,
                             final int yCoordinate)
    {
        return traps.stream()
                    .anyMatch(trap -> trap[INDEX_ZERO] == xCoordinate &&
                                           trap[INDEX_ONE] == yCoordinate);
    }

    /**
     * Creates the movement D-pad using a GridPane.
     *
     * @return configured GridPane.
     */
    private GridPane createMovementButtons()
    {
        final GridPane dpad;
        final Button   northButton;
        final Button   southButton;
        final Button   eastButton;
        final Button   westButton;
        final double   buttonSizeDimension;

        dpad = new GridPane();
        dpad.setAlignment(Pos.CENTER);
        dpad.setHgap(DPAD_GAP_PX);
        dpad.setVgap(DPAD_GAP_PX);

        northButton = new Button("N");
        southButton = new Button("S");
        eastButton  = new Button("E");
        westButton  = new Button("W");

        northButton.getStyleClass().add("button-2");
        southButton.getStyleClass().add("button-2");
        eastButton.getStyleClass().add("button-2");
        westButton.getStyleClass().add("button-2");

        buttonSizeDimension = DPAD_BUTTON_SIZE_PX;
        northButton.setPrefSize(buttonSizeDimension, buttonSizeDimension);
        southButton.setPrefSize(buttonSizeDimension, buttonSizeDimension);
        eastButton.setPrefSize(buttonSizeDimension, buttonSizeDimension);
        westButton.setPrefSize(buttonSizeDimension, buttonSizeDimension);

        northButton.setOnAction(ev -> moveHero(X_COORDINATE_ZERO, Y_COORDINATE_MINUS_ONE));
        southButton.setOnAction(ev -> moveHero(X_COORDINATE_ZERO, Y_COORDINATE_PLUS_ONE));
        eastButton.setOnAction(ev -> moveHero(X_COORDINATE_PLUS_ONE, Y_COORDINATE_ZERO));
        westButton.setOnAction(ev -> moveHero(X_COORDINATE_MINUS_ONE, Y_COORDINATE_ZERO));

        dpad.add(northButton, DPAD_CENTER, DPAD_TOP);
        dpad.add(westButton, DPAD_LEFT, DPAD_CENTER);
        dpad.add(eastButton, DPAD_RIGHT, DPAD_CENTER);
        dpad.add(southButton, DPAD_CENTER, DPAD_BOTTOM);

        return dpad;
    }

    /**
     * Generates the sidebar legend for the game entities.
     *
     * @return configured VBox.
     */
    private VBox createGlossary()
    {
        final VBox  legend;
        final Label title;
        final Label heroInfo;
        final Label swiftInfo;
        final Label tankInfo;
        final Label beetleInfo;
        final Label trapInfo;
        final Label safeInfo;

        legend = new VBox(LEGEND_SPACING_PX);
        legend.getStyleClass().add("glossary-container");
        legend.setAlignment(Pos.CENTER_LEFT);

        title      = new Label("GAME LEGEND");
        heroInfo   = new Label("H : Hero (You)");
        swiftInfo  = new Label("(S) : SwiftBug (Moves 2x)");
        tankInfo   = new Label("[T] : TankBug (High HP)");
        beetleInfo = new Label("{B} : BeetleBug (Fights Back)");
        trapInfo   = new Label("■ : Trap (-15 HP)");
        safeInfo   = new Label("■ : Safe Zone (Defend!)");

        title.getStyleClass().add("glossary-title");
        heroInfo.getStyleClass().add("legend-hero");
        swiftInfo.getStyleClass().add("legend-enemy");
        tankInfo.getStyleClass().add("legend-enemy");
        beetleInfo.getStyleClass().add("legend-enemy");
        trapInfo.getStyleClass().add("legend-trap");
        safeInfo.getStyleClass().add("legend-safe");

        legend.getChildren().addAll(title, heroInfo, swiftInfo, tankInfo, beetleInfo, trapInfo, safeInfo);
        return legend;
    }

    /**
     * Formats the current time for the session log.
     *
     * @return formatted String.
     */
    private String getFormattedDateTime()
    {
        final LocalDateTime     currentTime;
        final DateTimeFormatter dateTimeFormatter;
        final String            formattedDateTime;

        currentTime       = LocalDateTime.now();
        dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        formattedDateTime = currentTime.format(dateTimeFormatter);

        return formattedDateTime;
    }

    /**
     * Logic for randomized enemy movement.
     *
     * @param enemyEntity the enemy instance to move.
     */
    private void moveEnemyRandomly(final Enemy enemyEntity)
    {
        final List<Integer> directionIndexes;

        directionIndexes = new ArrayList<>(Arrays.asList(MOVE_UP_INDEX,
                                                         MOVE_DOWN_INDEX,
                                                         MOVE_LEFT_INDEX,
                                                         MOVE_RIGHT_INDEX));

        Collections.shuffle(directionIndexes);

        for (final int direction : directionIndexes)
        {
            final int nextXCoordinate;
            final int nextYCoordinate;
            boolean   occupied;

            nextXCoordinate = enemyEntity.getX() + DELTA_X[direction];
            nextYCoordinate = enemyEntity.getY() + DELTA_Y[direction];
            occupied        = false;

            if (nextXCoordinate >= X_COORDINATE_ZERO &&
                nextXCoordinate < GRID_DIMENSION_COUNT &&
                nextYCoordinate >= Y_COORDINATE_ZERO &&
                nextYCoordinate < GRID_DIMENSION_COUNT)
            {
                for (final Enemy other : enemies)
                {
                    if (other != enemyEntity &&
                        other.getX() == nextXCoordinate &&
                        other.getY() == nextYCoordinate)
                    {
                        occupied = true;
                        break;
                    }
                }

                if (!occupied)
                {
                    enemyEntity.setX(nextXCoordinate);
                    enemyEntity.setY(nextYCoordinate);
                    return;
                }
            }
        }
    }
}