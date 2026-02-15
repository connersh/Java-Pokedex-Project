public class Ghost extends Pokemon
{
    String ghostType = "Ghost";
    String ghostType2 = "Ghost";

    public Ghost(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = ghostType;
        this.pokemonType2 = ghostType2;
    }
}
