public class RiskTaker extends Player {

    public RiskTaker() {
        super("Risk Taker");
        abilities.add(new SecondChance());
    }

    public String abilityName() {
        return "Second Chance";
    }

    public void special(Game g) {
        abilities.get(0).use(this, g);
    }
}