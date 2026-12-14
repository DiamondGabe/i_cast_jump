import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Entity {
    public int x;
    public int y;
    public int width;
    public int height;
    protected int maxHealth;
    protected int currentHealth;
    public int iFrames = 15;
    public int damage = 5;
    private Rectangle bounds;
    public boolean facingLeft = false;
    public int speed = 2;
    public Platform base;

    public Entity(int posX, int posY, int width, int height, int maxHealth, int damage, Platform base) {
        this.x = posX;
        this.y = posY;
        this.width = width;
        this.height = height;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.damage = damage;
        this.base = base;
        this.bounds = new Rectangle(posX, posY, width, height);
    }

    public void update() {
        if (facingLeft == false) {
            x += speed;
        } else {x -= speed;}
        if ((x+width) >= (base.getX() + base.getWidth())) {
            swapDirection();
        } 
        if (x <= base.getX()) {
            swapDirection();
        }
        
    }

    public void swapDirection() {
        facingLeft = !facingLeft;
    }

    public Rectangle getBounds() {
        bounds = new Rectangle(x, y - height, width, height);
        return bounds;
    }

    public int getDamage() {
        return damage;
    }

    public void damage(int dmg) {
        if (iFrames == 0) {
            iFrames = 10;
            currentHealth -= dmg;
            Sound hurt_sound = new Sound();
            hurt_sound.loadFile("res/ouch.wav");
            hurt_sound.setVolume(150);
            hurt_sound.play();
        } else {iFrames -= 1;}
    }

    public void draw(Graphics g, BufferedImage sprite) {
        if (sprite != null) {
            if (facingLeft == true) {
                g.drawImage(sprite, x, y-height, width, height, null);
            } else {g.drawImage(sprite, x+width, y-height, -width, height, null);}
        } else {
            // In case the image failed to load, so enemies aren't invisible
            g.setColor(Color.ORANGE);
            g.fillRect(x, y, width, height);
        }

        // Entity Health Bar
        int healthBarValue = currentHealth;
        if (healthBarValue < 0) {healthBarValue = 0;}
        g.setColor(Color.WHITE);
        g.fillRect(x - width, y - 20 - height, maxHealth*5, 10);
        g.setColor(Color.RED);
        g.fillRect(x - width, y - 20 - height, healthBarValue*5, 10);

        //g.setColor(Color.ORANGE);
        // g.fillRect(x, y-height, width, height);
    }
}
