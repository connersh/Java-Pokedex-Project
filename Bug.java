public class Bug extends Pokemon
{
    String bugType = "Bug";
    String bugType2 = "Bug";

    public Bug(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = bugType;
        this.pokemonType2 = bugType2;
    }
}
