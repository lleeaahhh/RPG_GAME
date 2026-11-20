public abstract class Ability {

    protected String name;
    protected int uses = 2;

    public Ability(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }

    public boolean available() {
        return uses > 0;
    }

    public abstract void use(Player p, Game g);
}