public class Poison extends Pokemon
{
    String poisonType = "Poison";
    String poisonType2 = "Poison";

    public Poison(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = poisonType;
        this.pokemonType2 = poisonType2;
    }
}
