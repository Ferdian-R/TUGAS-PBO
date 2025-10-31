import greenfoot.*;

public class HealthBar extends Actor {
    private int maxHealth;
    private int currentHealth;
    private int barWidth = 200; 
    private int barHeight = 20; 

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
        healthBar.fillRect(0, 0, barWidth, barHeight); 

        int healthWidth = (int) ((double) currentHealth / maxHealth * barWidth);
        healthBar.setColor(Color.GREEN);
        healthBar.fillRect(0, 0, healthWidth, barHeight); 

        setImage(healthBar);
    }
}
