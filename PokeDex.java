/**
 * This class represents a PokéDex. It loads Pokémon data from a CSV file of Pokémon names,
 * types, and numbers. It is made to allow for looking up Pokémon by name and adding Pokémon
 * to the PokéDex.
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class PokeDex
{
    /**
     * Pokédex is made using a HashMap for ease on the user to look up Pokémon their name
     * instead of their number. The Pokémon name is the key and the Pokémon object is the value.
     *
     * @param pokeDex HashMap<String, Pokemon> is the HashMap that stores the Pokémon name and Pokémon object
     */

    HashMap<String, Pokemon> pokeDex = new HashMap<>();

    /**
     * This method to load the CSV file was created using help from StackOverflow users
     * and AI for formatting and fixing any errors
     * @param fileName The name of the CSV file stored in the project's file that contains the Pokémon data
     */
    public void loadPokemonCSV(String fileName)
    {
        String line;
        try (BufferedReader br = new BufferedReader(new FileReader(fileName)))
        {
            while ((line = br.readLine()) != null)
            {
                String[] parts = line.split(",");
                int pokemonNumber = Integer.parseInt(parts[0]);
                String pokemonType = parts[1];
                String pokemonType2 = parts[2];
                String pokemonName = parts[3];

                Pokemon pokemon = new TypedPokemon(pokemonNumber, pokemonType, pokemonType2, pokemonName);

                // Remove quotes from the Pokémon name and trim whitespace
                String pokeName = pokemonName.replaceAll("[\"']", "");
                pokeDex.put(pokeName.trim().toLowerCase(), pokemon);
            }
        }

        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    /**
     * This method looks up a Pokémon by its name in the PokéDex.
     * @param pokemonName The name of the Pokémon to look up
     * @return The Pokémon object if found, null otherwise
     */
    public Pokemon pokeDexLookUp(String pokemonName)
    {
        return pokeDex.get(pokemonName);
    }

    /**
     * This method adds a Pokémon to the PokéDex.
     * @param pokemon The Pokémon object to add to the team
     */
    public void addToTeam(Pokemon pokemon)
    {
        String pokeName = pokemon.getPokemonName().replaceAll("[\"']", "");
        pokeDex.put(pokeName, pokemon);
    }

}
