public class Dragon extends Pokemon
{
    String dragonType = "Dragon";
    String dragonType2 = "Dragon";

    public Dragon(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = dragonType;
        this.pokemonType2 = dragonType2;
    }
}
