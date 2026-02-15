public class Electric extends Pokemon
{
    String electricType = "Electric";
    String electricType2 = "Electric";

    public Electric(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = electricType;
        this.pokemonType2 = electricType2;
    }
}
