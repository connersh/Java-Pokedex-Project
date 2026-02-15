public class Fighting extends Pokemon
{
    String fightingType = "Fighting";
    String fightingType2 = "Fighting";

    public Fighting(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = fightingType;
        this.pokemonType2 = fightingType2;
    }
}
