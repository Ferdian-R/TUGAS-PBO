import greenfoot.*;  

/**
 * Tombol Start untuk memulai permainan.
 */
public class Start extends Actor
{
    private GreenfootSound clickSound = new GreenfootSound("button.mp3");

    public Start()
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

            Greenfoot.setWorld(new Level1());
        }
    }
}