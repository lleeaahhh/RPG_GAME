import java.awt.*;

public class Bullet {

    int x;
    int y;
    int speed;
    int damage;

    public Bullet(int x, int y, int speed, int damage) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.damage = damage;
    }

    public void move() {
        x = x + speed;
    }

    public void draw(Graphics g, int cameraX) {
        g.setColor(Color.YELLOW);
        g.fillOval(x - cameraX, y, 15, 8);
    }
}

