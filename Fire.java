public class Fire extends Pokemon
{
    String fireType = "Fire";
    String fireType2 = "Fire";

    public Fire(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = fireType;
        this.pokemonType2 = fireType2;
    }
}
