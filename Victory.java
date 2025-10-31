import greenfoot.*;

public class Victory extends World {
    private GreenfootSound victorySound;

    public Victory() {
        super(700, 700, 1);
        setBackground(new GreenfootImage("Victory1.png"));
        victorySound = new GreenfootSound("victory.mp3");
        victorySound.play();
        addObject(new ButtonMenu(victorySound), getWidth() / 2, 600);
    }

    public void stopped() {
        if (victorySound != null) victorySound.stop();
    }

    public void started() {
        if (victorySound != null && !victorySound.isPlaying()) victorySound.play();
    }
}
