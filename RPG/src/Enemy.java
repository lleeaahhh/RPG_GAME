import java.awt.Rectangle;

public abstract class Enemy {

    protected String name;
    protected int health;
    protected int damage;

    protected int x = 720;
    protected int y = 330;

    public Enemy(String n, int h, int d) {
        name = n;
        health = h;
        damage = d;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void damage(int n) {
        health = Math.max(0, health - n);
    }

    public boolean alive() {
        return health > 0;
    }

    public Rectangle bounds() {
        return new Rectangle(x, y, 50, 50);
    }

    public abstract int risk();
}