import greenfoot.*;

public class ButtonRetry extends Actor {
    private GreenfootSound sound;

    public ButtonRetry(GreenfootSound sound) {
        this.sound = sound;
        setImage("8.png");
    }

    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            if (sound != null) sound.stop();
            Greenfoot.playSound("button.mp3");
            Greenfoot.setWorld(new Level1());
        }
    }
}
