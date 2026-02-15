/**
 * This program is a Pokémon Comparison System that allows users to create a team of Pokémon, view information
 * about their Pokémon, and compare their effectiveness against other Pokémon in battles.
 *
 * The program uses:
 *      -> a PokéDex class to load Pokémon data from a CSV file
 *      -> a BasicPokemon class to represent the basic attributes of a Pokémon
 *      -> a Pokémon class to represent individual Pokémon
 *      -> a TypeEffectiveness class to determine the effectiveness of attacks and defenses
 *         based on the user's team of Pokémon types and an enemy's
 *      -> a TypedPokemon class to represent Pokémon types
 *
 * @author Haleigh Conners, Colleen Shabunas
 */

import java.util.*;

public class Main
{
    /**
     * This is a method to merge multiple lists into a single list without duplicates for easier reading
     * and to maintain the order of the elements.
     * This method was made at the suggestion and using help from a peer developer.
     *
     * @param lists The lists to be merged
     * @return A merged list containing all elements from the input lists without duplicates
     */
    public static List<String> mergeLists(List<String>... lists)
    {
        Set<String> merged = new LinkedHashSet<>();

        for (List<String> list : lists)
        {
            if (list != null) merged.addAll(list);
        }
        return new ArrayList<>(merged);
    }

    /**
     * This is a method to calculate the effectiveness of a Pokémon's attack.
     * This method uses the user's Pokémon's and enemy's types and a multiplier.
     *
     * @param attacker The attacking Pokémon
     * @param defender The defending Pokémon
     * @return A multiplier variable to determine the effectiveness of the attacking Pokémon
     */
    public static double getEffectiveness(Pokemon attacker, Pokemon defender)
    {
        double multiplier = 1.0;

        String[] attackerTypes = {attacker.getPokemonType(), attacker.getPokemonType2()};
        String[] defenderTypes = {defender.getPokemonType(), defender.getPokemonType2()};

        for (String atkType : attackerTypes)
        {
            if (atkType == null) continue;

            for (String defType : defenderTypes)
            {
                if (defType == null) continue;
                if (TypeEffectiveness.getSuperAttack(atkType).contains(defType.toLowerCase()))
                {
                    multiplier *= 2.0;
                }
                else if (TypeEffectiveness.getNVAttack(atkType).contains(defType.toLowerCase()))
                {
                    multiplier *= 0.5;
                }
                else if (TypeEffectiveness.getNoAttack(atkType).contains(defType.toLowerCase()))
                {
                    multiplier *= 0.0;
                }
                else
                {
                    multiplier *= 1.0;
                }
            }
        }

        return multiplier;
    }

    /**
     * This is the main method that runs the Pokémon Comparison System.
     *
     * @param args
     */
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        PokeDex gen1 = new PokeDex();
        gen1.loadPokemonCSV("pokemon.csv");

        System.out.println("Welcome to the Pokémon Comparison System!");
        System.out.printf("Please enter your team name: ");

        String teamName = input.nextLine();
        PokeDex team = new PokeDex();

        //Removed "In lower case" - CAS
        System.out.println("Separating by comma, please enter the names of the Pokémon"
                + "\nyou'd like to add to your team roster: ");
        String[] pokemonNames = input.nextLine().split(",");

        // Remove special characters from all elements in the pokemonNames array
        for (int i = 0; i < pokemonNames.length; i++)
        {
            pokemonNames[i] = pokemonNames[i].replaceAll("[\"']", "").trim();
        }

        // Iterate through the array of Pokémon names and add them to the user's team
        for (String pokemonName : pokemonNames)
        {
            //Trim and convert to lowercase
            pokemonName = pokemonName.trim().toLowerCase();
            Pokemon pokemon = gen1.pokeDexLookUp(pokemonName);

            if (pokemon == null)
            {
                System.out.println("Pokémon " + pokemonName + " not found");
            }
            else team.addToTeam(pokemon);
        }

        System.out.println(teamName + "'s Pokemon team is: ");

        // Display the user's team
        for (Pokemon pokemon : team.pokeDex.values())
        {
            System.out.println("----------");
            pokemon.displayTeam();
            if (pokemon instanceof TypedPokemon)
            {
                ((TypedPokemon) pokemon).specialMove();

                if(pokemon.getPokemonType2() != null)
                {
                    ((TypedPokemon) pokemon).specialMove2();
                }
            }

            // Get the Pokémon's type effectiveness for each Pokémon in the user's roster
            List<String> superAttack1 = TypeEffectiveness.getSuperAttack(pokemon.getPokemonType());
            List<String> superAttack2 = TypeEffectiveness.getSuperAttack(pokemon.getPokemonType2());

            List<String> normAttack1 = TypeEffectiveness.getNormAttack(pokemon.getPokemonType());
            List<String> normAttack2 = TypeEffectiveness.getNormAttack(pokemon.getPokemonType2());

            List<String> halfAttack1 = TypeEffectiveness.getNVAttack(pokemon.getPokemonType());
            List<String> halfAttack2 = TypeEffectiveness.getNVAttack(pokemon.getPokemonType2());

            List<String> noAttack1 = TypeEffectiveness.getNoAttack(pokemon.getPokemonType());
            List<String> noAttack2 = TypeEffectiveness.getNoAttack(pokemon.getPokemonType2());

            List<String> superDefense1 = TypeEffectiveness.getSuperDefense(pokemon.getPokemonType());
            List<String> superDefense2 = TypeEffectiveness.getSuperDefense(pokemon.getPokemonType2());

            List<String> normDefense1 = TypeEffectiveness.getNormDefense(pokemon.getPokemonType());
            List<String> normDefense2 = TypeEffectiveness.getNormDefense(pokemon.getPokemonType2());

            List<String> halfDefense1 = TypeEffectiveness.getNVDefense(pokemon.getPokemonType());
            List<String> halfDefense2 = TypeEffectiveness.getNVDefense(pokemon.getPokemonType2());

            List<String> noDefense1 = TypeEffectiveness.getNoDefense(pokemon.getPokemonType());
            List<String> noDefense2 = TypeEffectiveness.getNoDefense(pokemon.getPokemonType2());


            // Display the Pokémon's type effectiveness for attacks and defenses
            System.out.println("\n" + pokemon.getPokemonName() + "'s attacks are");
            System.out.println("super-effective against: " + mergeLists(superAttack1, superAttack2));
            System.out.println("not very effective against: " + mergeLists(halfAttack1, halfAttack2));
            System.out.println("normally effective against: " + mergeLists(normAttack1, normAttack2));
            System.out.println("no effect against: " + mergeLists(noAttack1, noAttack2));

            System.out.println("\n" + pokemon.getPokemonName() + " receives");
            System.out.println("most damage against: " + mergeLists(noDefense1, noDefense2));
            System.out.println("some damage against: " + mergeLists(halfDefense1, halfDefense2));
            System.out.println("normal damage against: " + mergeLists(normDefense1, normDefense2));
            System.out.println("no damage against: " + mergeLists(superDefense1, superDefense2));
        }
        System.out.println("----------");

        // Ask the user if they want to fight a Pokémon
        System.out.println("Are you going to fight a Pokémon? (yes/no)");
        String answer = input.nextLine().toLowerCase();
        // These methods loop until the user says "no"
        while (answer.equals("yes"))
        {
            System.out.println("Please enter the name of the Pokémon you'd like to fight: ");
            String enemyName = input.nextLine().toLowerCase();
            Pokemon enemyPokemon = gen1.pokeDexLookUp(enemyName);

            // Check if the Pokémon exists in the PokeDex
            if (enemyPokemon != null)
            {
                // If the Pokémon can be found in the PokéDex,
                // this method displays the enemy Pokémon's information
                System.out.println("You are fighting " + enemyPokemon.getPokemonName());

                for (Pokemon pokemon : team.pokeDex.values())
                {
                    double effectiveness = getEffectiveness(pokemon, enemyPokemon);

                    System.out.print(pokemon.getPokemonName() + ": ");

                    // This loop compares each Pokémon type in the user's roster against the enemy Pokemon's
                    // to determine the effectiveness of the user's attacks
                    if (effectiveness == 0.0)
                    {
                        System.out.println("has no effect on " + enemyPokemon.getPokemonName());
                    }
                    else if (effectiveness < 1.0)
                    {
                        System.out.println("is not very effective against " + enemyPokemon.getPokemonName());
                    }
                    else if (effectiveness == 1.0)
                    {
                        System.out.println("is normally effective against " + enemyPokemon.getPokemonName());
                    }
                    else
                    {
                        System.out.println("is super effective against " + enemyPokemon.getPokemonName());
                    }
                }
            }
            else
            {
                System.out.println("Pokémon " + enemyName + " not found");
                continue;
            }

            System.out.println("----------");
            System.out.println("Would you like to fight another Pokémon? (yes/no)");
            answer = input.nextLine().toLowerCase();
        }

        // When the user types "no," the loop ends and displays this message to the user
        System.out.println("Thank you for using the Pokémon Comparison System!");
        System.out.println("Your team is: ");
        for (Pokemon pokemon : team.pokeDex.values())
        {
            System.out.println(pokemon.getPokemonName());
        }
    }
}