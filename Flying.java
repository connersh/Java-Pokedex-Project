public class Flying extends Pokemon
{
    String flyingType = "Flying";
    String flyingType2 = "Flying";

    public Flying(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = flyingType;
        this.pokemonType2 = flyingType2;
    }
}
