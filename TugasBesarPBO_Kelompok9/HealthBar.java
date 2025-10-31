import greenfoot.*;

public class HealthBar extends Actor {
    private int maxHealth;
    private int currentHealth;
    private int barWidth = 200; // Width of the health bar
    private int barHeight = 20; // Height of the health bar

    public HealthBar(int maxHealth) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        updateImage();
    }

    public void updateHealth(int health) {
        this.currentHealth = health;
        updateImage();
    }

    private void updateImage() {
        GreenfootImage healthBar = new GreenfootImage(barWidth, barHeight);
        healthBar.setColor(Color.RED);
        healthBar.fillRect(0, 0, barWidth, barHeight); // Background color

        int healthWidth = (int) ((double) currentHealth / maxHealth * barWidth);
        healthBar.setColor(Color.GREEN);
        healthBar.fillRect(0, 0, healthWidth, barHeight); // Fill according to current health

        setImage(healthBar);
    }
}
