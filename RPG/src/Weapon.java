public abstract class Weapon {

    protected String name;
    protected int damage;

    public Weapon(String n, int d) {
        name = n;
        damage = d;
    }

    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }

    public abstract String use();
}