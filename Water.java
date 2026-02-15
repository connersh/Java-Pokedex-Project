public class Water extends Pokemon 
{
    String waterType = "Water";
    String waterType2 = "Water";

    public Water(int pokemonNumber, String pokemonType, String pokemonType2, String pokemonName)
    {
        super(pokemonNumber, pokemonType, pokemonType2, pokemonName);
        this.pokemonType = waterType;
        this.pokemonType2 = waterType2;
    }
}
