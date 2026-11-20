import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.util.ArrayList;

// levels werent working because of the way the game was set up, so I had to make a new class for the levels. to i asked ai to help me with my code andit helped make this java...thats why its so long.
public class GameLevel extends JPanel {


    protected Game game;
    protected Character character;
    protected int levelNumber;
    protected String enemyName;


    protected int playerX = 300;
    protected int playerY = 400;
    protected int enemyX = 800;
    protected int enemyY = 400;
    protected int cameraX = 0;


    protected int playerHealth;
    protected int enemyHealth = 100;
    protected int facing = 1;
    protected int collisionWait = 0;


    protected String weapon;
    protected String message = "Find a weapon and defeat the enemy!";


    protected ArrayList<Bullet> bullets;
    protected BufferedImage background;
    protected Timer timer;


    protected boolean bladeTaken = false;
    protected boolean diceTaken = false;
    protected boolean cardTaken = false;


    protected boolean luckyBreak = false;
    protected boolean doubleDown = false;
    protected boolean readOdds = false;
    protected boolean secondChance = false;


    protected boolean gameOver = false;
    protected boolean gameWon = false;


    private long lastShot = 0;


    public GameLevel(Game game, Character character,
                     int levelNumber, String enemyName) {


        this.game = game;
        this.character = character;
        this.levelNumber = levelNumber;
        this.enemyName = enemyName;

//ai fixer tool helped
        playerHealth = 100;
        weapon = "Unarmed";


        bullets = new ArrayList<Bullet>();


        setFocusable(true);
        setBackground(Color.BLACK);


        try {
            background = ImageIO.read(
                new File("src/images/background.png")
            );
        } catch (Exception e) {
            background = null;
        }


        addControls();


        timer = new Timer(30, e -> updateGame());
        timer.start();
    }


    private void addControls() {
        bind(KeyEvent.VK_UP, "up", () -> movePlayer(0, -10));
        bind(KeyEvent.VK_DOWN, "down", () -> movePlayer(0, 10));
        bind(KeyEvent.VK_LEFT, "left", () -> movePlayer(-10, 0));
        bind(KeyEvent.VK_RIGHT, "right", () -> movePlayer(10, 0));
        bind(KeyEvent.VK_SPACE, "fire", () -> fireWeapon());
        bind(KeyEvent.VK_E, "pickup", () -> pickUpWeapon());
        bind(KeyEvent.VK_1, "ability", () -> useAbility());
        bind(KeyEvent.VK_ENTER, "continue", () -> {
            if (gameWon) {
                game.advanceLevel(character, levelNumber);
            }
        });
    }


    private void bind(int key, String name, Runnable action) {
        getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
            KeyStroke.getKeyStroke(key, 0), name
        );


        getActionMap().put(name, new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                action.run();
            }
        });
    }


    private void movePlayer(int dx, int dy) {
        if (gameOver || gameWon) {
            return;
        }


        int oldX = playerX;
        int oldY = playerY;


        playerX += dx;
        playerY += dy;


        playerX = Math.max(0, Math.min(playerX, 1555));
        playerY = Math.max(100, Math.min(playerY, 650));


        if (dx != 0) {
            facing = dx > 0 ? 1 : -1;
        }


        // Collision with the enemy
        if (Math.abs(playerX - enemyX) < 45 &&
            Math.abs(playerY - enemyY) < 45) {


            playerX = oldX;
            playerY = oldY;


            if (collisionWait == 0) {
                if (secondChance) {
                    secondChance = false;
                    message = "Second Chance blocked the damage!";
                } else {
                    playerHealth -= 10;
                    message = "Enemy collision! You lost 10 health.";
                }


                collisionWait = 20;
            }
        }


        cameraX = Math.max(0, Math.min(playerX - 400, 600));


        repaint();
    }


    private void fireWeapon() {
        if (gameOver || gameWon) {
            return;
        }


        long now = System.currentTimeMillis();


        if (now - lastShot < 300) {
            return;
        }


        lastShot = now;


        int damage = getDamage();


        if (readOdds) {
            damage += 10;
            readOdds = false;
        }


        if (luckyBreak) {
            damage += 10;
            luckyBreak = false;
        }


        if (doubleDown) {
            damage += 15;
            doubleDown = false;
        }


        bullets.add(new Bullet(
            playerX + (facing == 1 ? 40 : -15),
            playerY + 20,
            facing * 15,
            damage
        ));


        message = "You fired your " + weapon + "!";
        repaint();
    }


    private int getDamage() {
        if (weapon.equals("Razor Card")) {
            return 25;
        }


        if (weapon.equals("Risk Blade")) {
            return 20;
        }


        if (weapon.equals("Loaded Dice")) {
            return 15;
        }


        return 10;
    }


    private void pickUpWeapon() {
        if (near(450, 400) && !bladeTaken) {
            weapon = "Risk Blade";
            bladeTaken = true;
        } else if (near(560, 300) && !diceTaken) {
            weapon = "Loaded Dice";
            diceTaken = true;
        } else if (near(650, 500) && !cardTaken) {
            weapon = "Razor Card";
            cardTaken = true;
        } else {
            message = "Move closer to a weapon first.";
            return;
        }


        message = "You picked up " + weapon + "!";
        repaint();
    }


    private boolean near(int x, int y) {
        return Math.abs(playerX - x) < 50 &&
               Math.abs(playerY - y) < 50;
    }


    private void useAbility() {
        String name = character.getName();


        if (name.equals("Gambler")) {
            luckyBreak = true;
            message = "Lucky Break boosts your next shot!";
        } else if (name.equals("Trickster")) {
            doubleDown = true;
            message = "Double Down adds 15 damage!";
        } else if (name.equals("Fortune Teller")) {
            readOdds = true;
            message = "Read the Odds boosts your next shot!";
        } else if (name.equals("Risk Taker")) {
            secondChance = true;
            message = "Second Chance can block one collision!";
        }


        repaint();
    }


    private void updateGame() {
        if (collisionWait > 0) {
            collisionWait--;
        }


        if (playerHealth <= 0) {
            playerHealth = 0;
            gameOver = true;
            timer.stop();
            repaint();
            return;
        }


        // Move bullets and check for hits
        for (int i = bullets.size() - 1; i >= 0; i--) {
            Bullet bullet = bullets.get(i);
            bullet.move();


            boolean hitEnemy =
                bullet.x + 15 >= enemyX &&
                bullet.x <= enemyX + 50 &&
                bullet.y + 8 >= enemyY &&
                bullet.y <= enemyY + 50;


            if (hitEnemy) {
                enemyHealth -= bullet.damage;
                enemyHealth = Math.max(0, enemyHealth);
                bullets.remove(i);


                message = enemyName + " took " + bullet.damage +
                          " damage! Health: " + enemyHealth + "/100";


                if (enemyHealth == 0) {
                    finishLevel();
                    return;
                }


            } else if (bullet.x < 0 || bullet.x > 1600) {
                bullets.remove(i);
            }
        }


        repaint();
    }


    private void finishLevel() {
        timer.stop();
        gameWon = true;
        repaint();
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);


        if (background != null) {
            g.drawImage(background, -cameraX, 0, 1600, 900, this);
        } else {
            g.setColor(new Color(20, 15, 30));
            g.fillRect(0, 0, getWidth(), getHeight());
        }


        drawWeapons(g);


        g.setColor(Color.CYAN);
        g.fillRect(playerX - cameraX, playerY, 40, 40);


        g.setColor(Color.RED);
        g.fillRect(enemyX - cameraX, enemyY, 50, 50);


        g.setColor(Color.WHITE);
        g.drawString(enemyName, enemyX - cameraX, enemyY - 10);


        g.setColor(Color.GRAY);
        g.fillRect(enemyX - cameraX, enemyY - 25, 100, 10);


        g.setColor(Color.RED);
        g.fillRect(enemyX - cameraX, enemyY - 25, enemyHealth, 10);


        for (Bullet bullet : bullets) {
            bullet.draw(g, cameraX);
        }


        drawInformation(g);
//ai fixer tool helped
        if (gameOver || gameWon) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 36));
            String ending = gameWon ? "You Win!" : "Game Over";
            FontMetrics metrics = g.getFontMetrics();
            g.drawString(ending, (getWidth() - metrics.stringWidth(ending)) / 2,
                         getHeight() / 2);
        }
    }


    private void drawWeapons(Graphics g) {
        if (!bladeTaken) {
            g.setColor(Color.RED);
            g.fillRect(450 - cameraX, 400, 25, 10);
        }


        if (!diceTaken) {
            g.setColor(Color.YELLOW);
            g.fillRect(560 - cameraX, 300, 20, 20);
        }


        if (!cardTaken) {
            g.setColor(Color.WHITE);
            g.fillRect(650 - cameraX, 500, 25, 35);
        }
    }


    private void drawInformation(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 15));


        g.drawString("Level: " + levelNumber, 20, 25);
        g.drawString("Character: " + character.getName(), 20, 50);
        g.drawString("Ability: " + character.abilityName(), 20, 75);
        g.drawString("Player Health: " + playerHealth, 20, 100);
        g.drawString("Weapon: " + weapon, 20, 125);
        g.drawString("Enemies left: " + (enemyHealth > 0 ? 1 : 0), 20, 150); // ai fixer tool helped
        g.drawString(message, 20, 180);


        g.drawString("ARROWS: Move", 20, 590);
        g.drawString("E: Pick up weapon", 20, 615);
        g.drawString("SPACE: Fire weapon", 20, 640);
        g.drawString("1: Use ability", 20, 665);
        if (gameWon) {
            String instruction = levelNumber < 4
                ? "Press ENTER to continue to the next level"
                : "Press ENTER to return to character selection";
            g.drawString(instruction, 20, 690);
        }
    }
}

