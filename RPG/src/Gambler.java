public class Gambler extends Player {

    public Gambler() {
        super("Gambler");
        abilities.add(new LuckyBreak());
    }

    public String abilityName() {
        return "Lucky Break";
    }

    public void special(Game g) {
        abilities.get(0).use(this, g);
    }
}