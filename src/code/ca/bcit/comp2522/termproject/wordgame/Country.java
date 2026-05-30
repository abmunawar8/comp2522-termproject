package ca.bcit.comp2522.termproject.wordgame;

/**
 * Represents a country with its capital and descriptive facts.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class Country
{
    private final String   name;
    private final String   capitalCity;
    private final String[] facts;

    /**
     * Constructs a Country object.
     *
     * @param name        the name of the country.
     * @param capitalCity the capital city of the country.
     * @param facts       an array of three facts about the country.
     */
    public Country(final String name,
                   final String capitalCity,
                   final String[] facts)
    {
        validateName(name);
        validateCapitalCity(capitalCity);
        validateFacts(facts);

        this.name        = name;
        this.capitalCity = capitalCity;
        this.facts       = facts;
    }

    /**
     * Validates the country name.
     *
     * @param name the country name to validate.
     * @throws IllegalArgumentException if name is invalid.
     */
    private static void validateName(final String name)
    {
        if (name == null ||
            name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Country name cannot be null or empty.");
        }
    }

    /**
     * Validates the capital city.
     *
     * @param capitalCity the capital city to validate.
     * @throws IllegalArgumentException if capitalCity is invalid.
     */
    private static void validateCapitalCity(final String capitalCity)
    {
        if (capitalCity == null ||
            capitalCity.trim().isEmpty())
        {
            throw new IllegalArgumentException("Capital city cannot be null or empty.");
        }
    }

    /**
     * Validates the facts array.
     *
     * @param facts the array of facts to validate.
     * @throws IllegalArgumentException if facts is invalid.
     */
    private static void validateFacts(final String[] facts)
    {
        if (facts == null)
        {
            throw new IllegalArgumentException("Facts array cannot be null.");
        }

        if (facts.length != 3)
        {
            throw new IllegalArgumentException("Facts array must contain exactly 3 items.");
        }

        for (String fact : facts)
        {
            if (fact == null ||
                fact.trim().isEmpty())
            {
                throw new IllegalArgumentException("Facts cannot contain null or empty values.");
            }
        }
    }

    /**
     * Gets the country name.
     *
     * @return the name of the country.
     */
    public String getName()
    {
        return name;
    }

    /**
     * Gets the capital city.
     *
     * @return the capital city of the country.
     */
    public String getCapitalCity()
    {
        return capitalCity;
    }

    /**
     * Gets the facts array.
     *
     * @return the facts array.
     */
    public String[] getFacts()
    {
        return facts;
    }
}
