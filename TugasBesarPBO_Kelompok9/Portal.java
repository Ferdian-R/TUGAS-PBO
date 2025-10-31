import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Portal extends Environtment {
    private GreenfootImage spriteSheetPortal;
    private GreenfootImage[] portalFrames;
    private int currentFrame = 0; // Untuk melacak frame saat ini
    private int animationSpeed = 5; // Semakin kecil, semakin cepat animasinya
    private int animationCounter = 0; // Untuk menghitung waktu antara frame
    private double scale = 3.0; // Skala gambar

    public Portal() {
        // Panggil metode untuk mempersiapkan animasi saat objek diinisialisasi
        prepareAnimation();
    }

    public void act() {
        animasiPortal();
        // Check for collision with Player
    }

    // Inisialisasi frame animasi hanya sekali
    public void prepareAnimation() {
        spriteSheetPortal = new GreenfootImage("portal1.png"); 
        int frameCount = 3; // Misalnya sprite sheet memiliki 6 frame animasi
        int frameWidth = spriteSheetPortal.getWidth() / frameCount; 
        int frameHeight = spriteSheetPortal.getHeight(); 
        portalFrames = new GreenfootImage[frameCount];

        for (int i = 0; i < frameCount; i++) {
            portalFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            portalFrames[i].drawImage(spriteSheetPortal, -i * frameWidth, 0); 
            portalFrames[i].scale((int)(portalFrames[i].getWidth() * scale), (int)(portalFrames[i].getHeight() * scale)); 
        }

        // Set gambar awal untuk objek portal
        setImage(portalFrames[0]);
    }

    public void animasiPortal() {
        animationCounter++; // Hitung waktu antara frame

        // Ganti frame setiap beberapa waktu (berdasarkan animationSpeed)
        if (animationCounter >= animationSpeed) {
            currentFrame = (currentFrame + 1) % portalFrames.length; // Looping frame
            setImage(portalFrames[currentFrame]); // Set gambar sesuai frame saat ini
            animationCounter = 0; // Reset counter
        }
    }
    private void checkCollisionWithPlayer() {
        Actor player = getOneIntersectingObject(Player.class);
        if (player != null) {
            // Trigger victory
            Greenfoot.setWorld(new Victory());
        }
    }
}
