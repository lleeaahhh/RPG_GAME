public class Dealer extends Enemy {

    public Dealer() {
        super("Dealer", 55, 10);
    }

    public int risk() {
        return (int)(Math.random() * 6) + 1;
    }
}