public class Rock extends Pokemon 
{
    String rockType = "Rock";
    String rockType2 = "Rock";

    public Rock(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = rockType;
        this.pokemonType2 = rockType2;
    }
}
