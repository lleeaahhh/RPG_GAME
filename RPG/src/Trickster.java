public class Trickster extends Player {

    public Trickster() {
        super("Trickster");
        abilities.add(new DoubleDown());
    }

    public String abilityName() {
        return "Double Down";
    }

    public void special(Game g) {
        abilities.get(0).use(this, g);
    }
}