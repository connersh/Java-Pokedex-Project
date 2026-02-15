public class Fairy extends Pokemon 
{
    String fairyType = "Fairy";
    String fairyType2 = "Fairy";

    public Fairy(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = fairyType;
        this.pokemonType2 = fairyType2;
    }
}
