public class Ice extends Pokemon
{
    String iceType = "Ice";
    String iceType2 = "Ice";

    public Ice(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = iceType;
        this.pokemonType2 = iceType2;
    }
}
