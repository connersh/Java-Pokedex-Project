public class Psychic extends Pokemon 
{
    String psychicType = "Psychic";
    String psychicType2 = "Psychic";

    public Psychic(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = psychicType;
        this.pokemonType2 = psychicType2;
    }
}
