package ca.bcit.comp2522.termproject.wordgame;

import java.io.File;
import java.util.Scanner;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 * Data loader for country information stored in text files.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class World
{
    private static final String DATA_DIRECTORY_PATH = "src/res/CountryFiles";
    private static final int    FACTS_PER_COUNTRY   = 3;
    private static final int    COUNTRY_AND_CAPITAL = 2;
    private static final int    NAME_INDEX          = 0;
    private static final int    CAPITAL_INDEX       = 1;

    private final Map<String, Country> countries;

    /**
     * Initializes the world and loads country data.
     */
    public World()
    {
        countries = new HashMap<>();
        loadCountries();
    }

    /**
     * Loads all country data files from the data directory
     * and initializes the countries map.
     */
    private void loadCountries()
    {
        final File   folder;
        final File[] files;

        folder = new File(DATA_DIRECTORY_PATH);
        files  = folder.listFiles();

        if (files == null)
        {
            System.out.println("Directory not found!");
            return;
        }

        final List<File> txtFiles;
        txtFiles = Arrays.stream(files)
                         .filter(f -> f.isFile() &&
                                           f.getName().endsWith(".txt"))
                         .toList();

        for (final File file : txtFiles)
        {
            processFile(file);
        }
    }

    /**
     * Reads a single country data file and extracts country information.
     *
     * @param file the file containing country data.
     */
    private void processFile(final File file)
    {
        try (final Scanner fileScanner = new Scanner(file))
        {
            while (fileScanner.hasNextLine())
            {
                final String   line;
                final String[] parts;

                line = fileScanner.nextLine().trim();
                if (line.isEmpty())
                {
                    continue;
                }

                parts = line.split(":");
                if (parts.length < COUNTRY_AND_CAPITAL)
                {
                    continue;
                }

                final String   name;
                final String   capital;
                final String[] facts;

                name    = parts[NAME_INDEX];
                capital = parts[CAPITAL_INDEX];
                facts   = new String[FACTS_PER_COUNTRY];

                for (int i = 0; i < FACTS_PER_COUNTRY; i++)
                {
                    if (fileScanner.hasNextLine())
                    {
                        facts[i] = fileScanner.nextLine().trim();
                    }
                }
                countries.put(name, new Country(name, capital, facts));
            }
        }
        catch (final Exception exception)
        {
            System.out.println("Error reading: " + file.getName());
        }
    }

    /**
     * Returns the map of countries.
     * @return Map where key is country name.
     */
    public Map<String, Country> getCountries()
    {
        return countries;
    }
}