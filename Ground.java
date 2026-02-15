public class Ground extends Pokemon
{
    String groundType = "Ground";
    String groundType2 = "Ground";

    public Ground(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = groundType;
        this.pokemonType2 = groundType2;
    }
}
