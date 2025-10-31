import greenfoot.*;  
public class Menu extends World
{
    private GreenfootSound backgroundMusic = new GreenfootSound("soundtrack zombie.mp3");

    public Menu()
    {
        super(700, 700, 1);

        Start start1 = new Start();
        addObject(start1, 350, 465);

        HTP htp1 = new HTP();
        addObject(htp1, 350, 565);
        
        backgroundMusic.playLoop(); 
    }

    public void started()
    {
        if (backgroundMusic != null && !backgroundMusic.isPlaying()) {
            backgroundMusic.playLoop();
        }
    }

    public void stopped()
    {
        if (backgroundMusic != null) {
            backgroundMusic.stop();
        }
    }


    public void stopMusic() {
        if (backgroundMusic != null) backgroundMusic.stop();
    }
}
