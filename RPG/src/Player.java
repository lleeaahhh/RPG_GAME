import java.awt.Rectangle;
import java.util.ArrayList;

public abstract class Player extends Character {

    protected int lives = 3;
    protected int wins = 0;
    protected int x = 80;
    protected int y = 330;

    protected ArrayList<Ability> abilities = new ArrayList<>();

    public Player(String n) {
        super(n);
    }

    public ArrayList<Ability> getAbilities() {
        return abilities;
    }

    public int getLives() {
        return lives;
    }

    public int getWins() {
        return wins;
    }

    public Rectangle bounds() {
        return new Rectangle(x, y, 45, 45);
    }

    public void move(int dx, int dy) {
        x = Math.max(25, Math.min(1000, x + dx));
        y = Math.max(155, Math.min(570, y + dy));
    }

    public void resetPos() {
        x = 80;
        y = 330;
    }

    public void loseLife() {
        lives--;
    }

    public void winRound() {
        wins++;
    }
}