public class Grass extends Pokemon
{
    String grassType = "Grass";
    String grassType2 = "Grass";

    public Grass(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = grassType;
        this.pokemonType2 = grassType2;
    }
}
