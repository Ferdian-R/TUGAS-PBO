import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Tombol Start untuk memulai permainan.
 */
public class buttonBack extends Actor
{
    private GreenfootSound clickSound = new GreenfootSound("button.mp3");

    public buttonBack()
    {
    }

    public void act()
    {
        if (Greenfoot.mouseClicked(this))
        {
            clickSound.play();
            World currentWorld = getWorld();
            if (currentWorld instanceof Menu)
            {
                ((Menu) currentWorld).stopMusic();
            }

            Greenfoot.setWorld(new Menu());
        }
    }
}