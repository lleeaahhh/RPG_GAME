public class House extends Enemy {

    public House() {
        super("The House", 110, 18);
    }

    public int risk() {
        return (int)(Math.random() * 6) + 4;
    }
}