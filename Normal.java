public class Normal extends Pokemon
{
    String normalType = "Normal";
    String normalType2 = "Normal";

    public Normal(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = normalType;
        this.pokemonType2 = normalType2;
    }
}
