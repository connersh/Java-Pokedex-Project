/**
 * It is an abstract class used to create Pokémon objects.
 * It is used to create and store the Pokémon's number, type, and name.
 */
public abstract class BasicPokemon
{
    /**
     * The number assigned to the Pokémon in the Pokédex.
     */
    public int pokemonNumber;

    /**
     * The type of the Pokémon (e.g., fire, water, grass, etc.).
     */
    public String pokemonType;

    /**
     * The name of the Pokémon (e.g., Pikachu, Bulbasaur, etc.).
     */
    public String pokemonName;

    /**
     * This method returns the Pokémon number.
     * @return The Pokémon's number found in a PokéDex
     */
    public String getPokemonType()
    {
        return pokemonType;
    }

    /**
     * This method returns the Pokémon number.
     * @return The Pokémon's number found in a PokéDex
     */
    public String getPokemonName()
    {
        return pokemonName;
    }

    /**
     * This is a parameterized constructor of a basic Pokémon object.
     * @param pokemonNumber The Pokémon's number found in a PokéDex
     * @param pokemonType The Pokémon's type found in a PokéDex
     * @param pokemonName
     */
    public BasicPokemon(int pokemonNumber, String pokemonType, String pokemonName)
    {
        this.pokemonNumber = pokemonNumber;
        this.pokemonType = pokemonType;;
        this.pokemonName = pokemonName;
    }

    /**
     * This method returns the Pokémon's number, type, and name as a string.
     * @return A string representation of the Pokémon's information found in a PokéDex
     */
    public String toString()
    {
        return "PokéDex Number: " + pokemonNumber + "\nPokémon Type: " + pokemonType + "\nPokémon Name: " + pokemonName;
    }

}