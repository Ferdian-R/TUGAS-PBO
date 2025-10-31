import greenfoot.*;  // Import Greenfoot library

public class GameOver extends World {
    public GameOver() {
        // Set ukuran dunia (misalnya, 800x600)
        super(1024, 1024, 1);
        GreenfootImage bg = new GreenfootImage("GAME OVER.png"); // Muat gambar Game Over
        setBackground(bg); // Set latar belakang
    }

    // Anda bisa menambahkan metode lain di sini, seperti untuk restart game
}
