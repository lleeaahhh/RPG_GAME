public class FortuneTeller extends Player {

    public FortuneTeller() {
        super("Fortune Teller");
        abilities.add(new ReadOdds());
    }

    public String abilityName() {
        return "Read the Odds";
    }

    public void special(Game g) {
        abilities.get(0).use(this, g);
    }
}