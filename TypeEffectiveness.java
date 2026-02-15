/**
 * This is a class that contains a Pokémon's types to compare the effectiveness of the different types.
 */

import java.util.*;

public class TypeEffectiveness
{
    /**
     * These are the maps that store the Pokémon types and their effectiveness against each other.
     * The keys are the Pokémon types, and the values are lists of types that follow a standard effectiveness
     * chart.
     *
     * The first four maps are the attack effectiveness, and the second four maps are the defense effectiveness.
     */
    private static final Map<String, List<String>> noAttack = new HashMap<>();
    private static final Map<String, List<String>> halfAttack = new HashMap<>();
    private static final Map<String, List<String>> normalAttack = new HashMap<>();
    private static final Map<String, List<String>> superAttack = new HashMap<>();

    private static final Map<String, List<String>> fullDefense = new HashMap<>();
    private static final Map<String, List<String>> halfDefense = new HashMap<>();
    private static final Map<String, List<String>> normalDefense = new HashMap<>();
    private static final Map<String, List<String>> noDefense = new HashMap<>();

    static
    {
        /**
         * Alphabetically, these are the attacking effectiveness where the user Pokémon attacks deal
         * 0%, 50%, 100%, or 200% damage to an enemy Pokémon.
         */
        halfAttack.put("bug", Arrays.asList("fire", "fighting", "flying", "ghost", "fairy"));
        normalAttack.put("bug", Arrays.asList("normal", "rock", "water", "bug", "electric",
                "ground", "ice"));
        superAttack.put("bug", Arrays.asList("grass", "psychic", "poison"));


        noAttack.put("dragon", Arrays.asList("fairy"));
        normalAttack.put("dragon", Arrays.asList("normal", "fire", "water", "electric",
                "grass", "ice", "fighting", "poison", "ground", "flying", "psychic",
                "bug", "rock", "ghost", "fairy"));
        superAttack.put("dragon", Arrays.asList("dragon"));


        noAttack.put("electric", Arrays.asList("ground"));
        halfAttack.put("electric", Arrays.asList("electric", "grass", "dragon"));
        normalAttack.put("electric", Arrays.asList("normal", "fire", "ice", "fighting",
                "poison", "psychic", "bug", "rock", "ghost", "fairy"));
        superAttack.put("electric", Arrays.asList("water", "flying"));


        halfAttack.put("fairy", Arrays.asList("fire", "poison"));
        normalAttack.put("fairy", Arrays.asList("normal", "water", "electric", "grass",
                "ice", "ground", "flying", "psychic", "bug", "rock", "ghost", "fairy"));
        superAttack.put("fairy", Arrays.asList("fighting", "dragon"));


        noAttack.put("fighting", Arrays.asList("ghost"));
        halfAttack.put("fighting", Arrays.asList("poison", "flying", "psychic", "bug", "fairy"));
        normalAttack.put("fighting", Arrays.asList("fire", "water", "electric", "grass",
                "fighting", "ground", "dragon"));
        superAttack.put("fighting", Arrays.asList("normal", "ice", "rock"));


        halfAttack.put("fire", Arrays.asList("fire", "water", "rock", "dragon"));
        normalAttack.put("fire", Arrays.asList("normal", "electric", "fighting",
                "poison", "ground", "flying", "psychic", "bug", "ghost", "fairy"));
        superAttack.put("fire", Arrays.asList("grass", "ice", "bug"));


        halfAttack.put("flying", Arrays.asList("electric", "rock"));
        normalAttack.put("flying", Arrays.asList("normal", "fire", "water", "ice", "poison",
                "ground", "flying", "psychic", "ghost", "dragon", "fairy"));
        superAttack.put("flying", Arrays.asList("grass", "fighting", "bug"));


        noAttack.put("ghost", Arrays.asList("normal", "psychic"));
        normalAttack.put("ghost", Arrays.asList("fire", "water", "electric", "grass", "ice",
                "fighting", "poison", "ground", "flying", "bug", "rock", "dragon", "fairy"));
        superAttack.put("ghost", Arrays.asList("ghost"));


        halfAttack.put("grass", Arrays.asList("fire", "grass", "poison", "flying",
                "bug", "dragon"));
        normalAttack.put("grass", Arrays.asList("normal", "electric", "ice", "fighting",
                "psychic", "ghost", "fairy"));
        superAttack.put("grass", Arrays.asList("water", "ground", "rock"));


        noAttack.put("ground", Arrays.asList("flying"));
        halfAttack.put("ground", Arrays.asList("grass", "bug"));
        normalAttack.put("ground", Arrays.asList("normal", "water", "ice", "fighting",
                "ground", "psychic", "ghost", "dragon", "fairy"));
        superAttack.put("ground", Arrays.asList("fire", "electric", "poison", "rock"));


        halfAttack.put("ice", Arrays.asList("water", "ice"));
        normalAttack.put("ice", Arrays.asList("normal", "fire", "electric", "fighting",
                "poison", "psychic", "bug", "rock", "ghost", "fairy"));
        superAttack.put("ice", Arrays.asList("grass", "ground", "flying", "dragon"));


        noAttack.put("normal", Arrays.asList("ghost"));
        halfAttack.put("normal", Arrays.asList("rock"));
        normalAttack.put("normal", Arrays.asList("normal", "fire", "water", "electric", "ice",
                "grass", "fighting", "poison", "ground", "flying", "psychic", "bug", "dragon", "fairy"));


        halfAttack.put("poison", Arrays.asList("poison", "ground", "rock", "ghost"));
        normalAttack.put("poison", Arrays.asList("normal", "fire", "water", "electric", "ice",
                "fighting", "flying", "psychic", "dragon"));
        superAttack.put("poison", Arrays.asList("grass", "bug", "fairy"));


        halfAttack.put("psychic", Arrays.asList("psychic"));
        normalAttack.put("psychic", Arrays.asList("normal", "fire", "water", "electric",
                "grass", "ice", "ground", "flying", "bug", "rock", "ghost", "dragon", "fairy"));
        superAttack.put("psychic", Arrays.asList("fighting", "poison"));


        halfAttack.put("rock", Arrays.asList("fighting", "ground"));
        normalAttack.put("rock", Arrays.asList("normal", "water", "electric", "grass",
                "poison", "psychic", "rock", "ghost", "dragon", "fairy"));
        superAttack.put("rock", Arrays.asList("fire", "ice", "flying", "bug"));


        halfAttack.put("water", Arrays.asList("water", "grass", "dragon"));
        normalAttack.put("water", Arrays.asList("normal", "electric", "ice", "fighting",
                "poison", "flying", "psychic", "bug", "ghost", "fairy"));
        superAttack.put("water", Arrays.asList("fire", "ground", "rock"));


        /**
         * These are the defending effectiveness where the enemy Pokémon's attack deals
         * 0%, 50%, 100%, or 200% damage to a user's Pokémon.
         */
        halfDefense.put("bug", Arrays.asList("grass", "fighting", "ground"));
        normalAttack.put("bug", Arrays.asList("normal", "water", "electric", "ice", "psychic",
                "bug", "ghost", "dragon", "fairy", "fairy"));
        noDefense.put("bug", Arrays.asList("fire", "poison", "flying", "rock"));


        normalDefense.put("dragon", Arrays.asList("normal", "fire", "water", "electric",
                "grass", "fighting", "poison", "ground", "flying", "psychic",
                "bug", "rock", "ghost"));
        noDefense.put("dragon", Arrays.asList("ice", "dragon", "fairy"));


        halfDefense.put("electric", Arrays.asList("electric", "flying"));
        normalDefense.put("electric", Arrays.asList("normal", "fire", "water", "grass", "ice",
                "fighting", "poison", "psychic", "bug", "rock", "ghost", "dragon", "fairy"));
        noDefense.put("electric", Arrays.asList("ground"));


        fullDefense.put("fairy", Arrays.asList("dragon"));
        halfDefense.put("fairy", Arrays.asList("fighting", "bug"));
        normalDefense.put("fairy", Arrays.asList("normal", "fire", "water", "electric", "grass",
                "ice", "ground", "flying", "psychic", "rock", "ghost", "fairy"));
        noDefense.put("fairy", Arrays.asList("poison"));


        halfDefense.put("fighting", Arrays.asList("bug", "rock"));
        normalDefense.put("fighting", Arrays.asList("normal", "fire", "water", "electric",
                "grass", "ice", "fighting", "poison", "ground", "ghost", "dragon"));
        noDefense.put("fighting", Arrays.asList("flying", "psychic", "fairy"));


        halfDefense.put("fire", Arrays.asList("fire", "grass", "bug", "fairy"));
        normalDefense.put("fire", Arrays.asList("normal", "electric", "ice", "fighting",
                "poison", "flying", "psychic", "ghost", "dragon", "fairy"));
        noDefense.put("fire", Arrays.asList("water", "ground", "rock"));


        fullDefense.put("flying", Arrays.asList("ground"));
        halfDefense.put("flying", Arrays.asList("grass", "fighting", "bug"));
        normalDefense.put("flying", Arrays.asList("normal", "fire", "water", "poison",
                "flying", "psychic", "ghost", "dragon", "fairy"));
        noDefense.put("flying", Arrays.asList("electric", "ice", "rock"));


        fullDefense.put("ghost", Arrays.asList("normal", "fighting"));
        halfDefense.put("ghost", Arrays.asList("poison", "bug"));
        normalDefense.put("ghost", Arrays.asList("fire", "water", "electric", "grass",
                "ice", "ground", "flying", "psychic", "rock", "dragon", "fairy"));


        halfDefense.put("grass", Arrays.asList("water", "electric", "grass", "ground"));
        normalDefense.put("grass", Arrays.asList("normal", "fighting", "psychic",
                "rock", "ghost", "dragon", "fairy"));
        noDefense.put("grass", Arrays.asList("fire", "ice", "poison", "flying", "bug"));


        fullDefense.put("ground", Arrays.asList("electric"));
        halfDefense.put("ground", Arrays.asList("poison", "rock"));
        normalDefense.put("ground", Arrays.asList("normal", "fire", "fighting", "ground",
                "flying", "psychic", "bug", "ghost", "dragon", "fairy"));
        noDefense.put("ground", Arrays.asList("water", "grass", "ice"));


        halfDefense.put("ice", Arrays.asList("ice"));
        normalDefense.put("ice", Arrays.asList("normal", "water", "electric", "grass", "poison",
                "ground", "flying", "psychic", "bug", "ghost", "dragon", "fairy"));
        noDefense.put("ice", Arrays.asList("fire", "fighting", "rock"));


        fullDefense.put("normal", Arrays.asList("ghost"));
        normalDefense.put("normal", Arrays.asList("normal", "fire", "water", "electric", "grass",
                "ice", "fighting", "poison", "ground", "flying", "psychic", "bug", "dragon", "fairy"));
        noDefense.put("normal", Arrays.asList("fighting"));


        halfDefense.put("poison", Arrays.asList("grass", "fighting", "poison", "fairy"));
        normalDefense.put("poison", Arrays.asList("normal", "fire", "water", "electric", "ice",
                "flying", "rock", "ghost", "dragon"));
        noDefense.put("poison", Arrays.asList("ground", "psychic", "bug"));


        fullDefense.put("psychic", Arrays.asList("ghost"));
        halfDefense.put("psychic", Arrays.asList("fighting", "psychic"));
        normalDefense.put("psychic", Arrays.asList("normal", "fire", "water", "electric",
                "grass", "ice", "poison", "ground", "flying", "rock", "dragon", "fairy"));
        noDefense.put("psychic", Arrays.asList("bug"));


        halfDefense.put("rock", Arrays.asList("normal", "fire", "poison", "flying"));
        normalDefense.put("rock", Arrays.asList("electric", "ice", "psychic", "bug", "rock",
                "ghost", "dragon", "fairy"));
        noDefense.put("rock", Arrays.asList("water", "grass", "fighting", "ground"));


        halfDefense.put("water", Arrays.asList("fire", "water", "ice"));
        normalDefense.put("water", Arrays.asList("normal", "fighting", "poison", "ground",
                "flying", "psychic", "bug", "rock", "ghost", "dragon", "fairy"));
        noDefense.put("water", Arrays.asList("electric", "grass"));
    }

    /**
     * These are the methods that return the effectiveness of the Pokémon attacks.
     * The methods take a type as a parameter and return the list of types that are
     * 0%, 50%, 100%, or 200% effective against that type.
     *
     * @param type The type of the Pokémon
     * @return A list of types that are effective against the given type
     */

    public static List<String> getNoAttack(String type)
    {
        return noAttack.getOrDefault(type.toLowerCase(), new ArrayList<>());
    }

    public static List<String> getNVAttack(String type)
    {
        return halfAttack.getOrDefault(type.toLowerCase(), new ArrayList<>());
    }

    public static List<String> getNormAttack(String type)
    {
        return normalAttack.getOrDefault(type.toLowerCase(), new ArrayList<>());
    }

    public static List<String> getSuperAttack(String type)
    {
        return superAttack.getOrDefault(type.toLowerCase(), new ArrayList<>());
    }

    /**
     * These are the methods that return the effectiveness of the Pokémon defenses.
     * The methods take a type as a parameter and return the list of types that are
     * 0%, 50%, 100%, or 200% effective against that type.
     *
     * @param type The type of the Pokémon
     * @return A list of types that are effective against the given type
     */

    public static List<String> getNoDefense(String type)
    {
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : superAttack.entrySet())
        {
            if (entry.getValue().contains(type.toLowerCase()))
            {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    public static List<String> getNVDefense(String type)
    {
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : halfAttack.entrySet())
        {
            if (entry.getValue().contains(type.toLowerCase()))
            {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    public static List<String> getNormDefense(String type)
    {
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : normalAttack.entrySet())
        {
            if (entry.getValue().contains(type.toLowerCase()))
            {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    public static List<String> getSuperDefense(String type)
    {
        List<String> result = new ArrayList<>();
        for (Map.Entry<String, List<String>> entry : noAttack.entrySet())
        {
            if (entry.getValue().contains(type.toLowerCase()))
            {
                result.add(entry.getKey());
            }
        }
        return result;
    }
}
