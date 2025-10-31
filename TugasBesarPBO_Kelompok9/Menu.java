import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Menu extends World
{
    public Menu(){    
        super(700, 700, 1);
        
        Start start1 = new Start();
        addObject(start1, 500,860);
    }
    
    private void prepare() 
    {
    
    }
}