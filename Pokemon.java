/**
 * This is a class that represents a Pokémon with two types.
 * It extends the BasicPokemon class and adds the ability to have a second type.
 */
public class Pokemon extends BasicPokemon
{
    /**
     * The second type of the Pokémon (e.g., fire, water, grass, etc.).
     */
    String pokemonType2;

    /**
     * This method returns the Pokémon's second type.
     * @return The Pokémon's second type found in a PokéDex
     */
    public String getPokemonType2()
    {
        return pokemonType2;
    }

    /**
     * This is a parameterized constructor of a Pokémon object.
     * @param pokemonNumber The Pokémon's number found in a PokéDex
     * @param pokemonType The Pokémon's type found in a PokéDex
     * @param pokemonType2 The Pokémon's second type found in a PokéDex
     * @param pokemonName The Pokémon's name found in a PokéDex
     */
    public Pokemon(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonName);
        this.pokemonType2 = pokemonType2;
    }

    /**
     * This method returns the Pokémon's number, type, and name as a string.
     * @return A string representation of the Pokémon's information found in a PokéDex
     */
    public void displayTeam()
    {
        // Loop to check if the Pokémon has a second type or not and print accordingly
        if (pokemonType2.equals("null"))
        {
            System.out.println("PokéDex Number: " + pokemonNumber +
                    "\nPokémon Type: " + pokemonType +
                    "\nPokémon Name: " + pokemonName);
        }
        else
        {
            System.out.println("PokéDex Number: " + pokemonNumber +
                    "\nPokémon Type: " + pokemonType + " / " + pokemonType2 +
                    "\nPokémon Name: " + pokemonName);
        }
    }
}