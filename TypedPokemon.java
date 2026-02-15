/**
 * This is a class that represents the types of Pokémon.
 * It extends the Pokémon class and considers when there are Pokémon with two types.
 *
 */
public class TypedPokemon extends Pokemon
{

    public TypedPokemon(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
    }

//    public static String replaceAll(String s, String s1)
//    {
//        return s;
//    }

    /**
     * This method is a method to print out the Pokémon's special move based on the only/first type.
     * It is a switch statement that checks the type of the Pokémon and prints out the special move.
     */
    public void specialMove()
    {
        switch (pokemonType.toLowerCase())
        {
            case "bug":
                System.out.println(pokemonName + " can use special attack: String Shot!");
                break;
            case "dragon":
                System.out.println(pokemonName + " can use special attack: Dragon Rage!");
                break;
            case "electric":
                System.out.println(pokemonName + " can use special attack: Thunderbolt!");
                break;
            case "fairy":
                System.out.println(pokemonName + " can use special ability: Sweet Kiss!");
                break;
            case "fighting":
                System.out.println(pokemonName + " can use special attack: Double Kick!");
                break;
            case "fire":
                System.out.println(pokemonName + " can use special attack: Flamethrower!");
                break;
            case "flying":
                System.out.println(pokemonName + " can use special attack: Wing Attack!");
                break;
            case "ghost":
                System.out.println(pokemonName + " can use special attack: Lick!");
                break;
            case "grass":
                System.out.println(pokemonName + " can use special attack: Razor Leaf!");
                break;
            case "ground":
                System.out.println(pokemonName + " can use special attack: Earthquake!");
                break;
            case "ice":
                System.out.println(pokemonName + " can use special attack: Ice Beam!");
                break;
            case "normal":
                System.out.println(pokemonName + " can use special attack: Body Slam!");
                break;
            case "poison":
                System.out.println(pokemonName + " can use special ability: Toxic!");
                break;
            case "psychic":
                System.out.println(pokemonName + " can use special ability: Dream Eater!");
                break;
            case "rock":
                System.out.println(pokemonName + " can use special attack: Rock Slide!");
                break;
            case "water":
                System.out.println(pokemonName + " can use special ability: Hydro Cannon!");
                break;
        }
    }

    /**
     * This method is a method to print out the Pokémon's special move based on the second type.
     * It is a switch statement that checks the type of the Pokémon and prints out the special move.
     */
    public void specialMove2()
    {
        switch (pokemonType2.toLowerCase())
        {
            case "bug":
                System.out.println(pokemonName + " can use special attack: String Shot!");
                break;
            case "dragon":
                System.out.println(pokemonName + " can use special attack: Dragon Rage!");
                break;
            case "electric":
                System.out.println(pokemonName + " can use special attack: Thunderbolt!");
                break;
            case "fairy":
                System.out.println(pokemonName + " can use special ability: Sweet Kiss!");
                break;
            case "fighting":
                System.out.println(pokemonName + " can use special attack: Double Kick!");
                break;
            case "fire":
                System.out.println(pokemonName + " can use special attack: Flamethrower!");
                break;
            case "flying":
                System.out.println(pokemonName + " can use special attack: Wing Attack!");
                break;
            case "ghost":
                System.out.println(pokemonName + " can use special attack: Lick!");
                break;
            case "grass":
                System.out.println(pokemonName + " can use special attack: Razor Leaf!");
                break;
            case "ground":
                System.out.println(pokemonName + " can use special attack: Earthquake!");
                break;
            case "ice":
                System.out.println(pokemonName + " can use special attack: Ice Beam!");
                break;
            case "normal":
                System.out.println(pokemonName + " can use special attack: Body Slam!");
                break;
            case "poison":
                System.out.println(pokemonName + " can use special ability: Toxic!");
                break;
            case "psychic":
                System.out.println(pokemonName + " can use special ability: Dream Eater!");
                break;
            case "rock":
                System.out.println(pokemonName + " can use special attack: Rock Slide!");
                break;
            case "water":
                System.out.println(pokemonName + " can use special ability: Hydro Cannon!");
                break;

        }
    }
}