public abstract class Character {
    protected String name;
    protected int health = 100;

    public Character(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean alive() {
        return health > 0;
    }

    public void damage(int n) {
        health = Math.max(0, health - n);
    }

    public abstract String abilityName();

    public abstract void special(Game g);
}