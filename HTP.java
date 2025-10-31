import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Tombol Start untuk memulai permainan.
 */
public class HTP extends Actor
{
    // Deklarasi variabel untuk suara klik tombol (Opsional, tapi lebih baik)
    private GreenfootSound clickSound = new GreenfootSound("button.mp3");

    public HTP()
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
            Greenfoot.setWorld(new HowToPlay());
        }
    }
}