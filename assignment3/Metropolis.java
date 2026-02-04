public class Metropolis {
    private String Name;
    private  String Continent;
    private  int Population;

    public Metropolis (String Name, String Continent, int Population) {
        this.Name = Name;
        this.Continent = Continent;
        this.Population = Population;
    }
    public String getName () {
        return Name;
    }
    public String getContinent () {
        return Continent;
    }
    public int getPopulation () {
        return Population;
    }
}
