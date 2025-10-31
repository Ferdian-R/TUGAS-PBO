import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Victory here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Victory extends World
{

    public Victory() {
        // Set ukuran dunia (misalnya, 800x600)
        super(1024, 1024, 1);
        GreenfootImage bg = new GreenfootImage("VICTORY.png"); // Muat gambar Game Over
        setBackground(bg); // Set latar belakang
    }
}
