public class GamblerEnemy extends Enemy {

    public GamblerEnemy() {
        super("The Gambler", 85, 15);
    }

    public int risk() {
        return (int)(Math.random() * 6) + 3;
    }
}