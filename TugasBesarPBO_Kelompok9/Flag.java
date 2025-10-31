import greenfoot.*;

public class Flag extends Environtment {
    private GreenfootImage[] frames; // Array untuk menyimpan frame gambar
    private int currentFrame; // Frame saat ini
    private int frameDelay; // Delay antar frame
    private int delayCounter; // Counter untuk delay

    public Flag() {
        // Inisialisasi array dengan gambar-gambar animasi
        frames = new GreenfootImage[4]; // Ganti angka 2 dengan jumlah frame yang kamu punya
        frames[0] = new GreenfootImage("flag_1.png");
        frames[1] = new GreenfootImage("flag_2.png");
        frames[2] = new GreenfootImage("flag_3.png");
        frames[3] = new GreenfootImage("flag_4.png");
        
        // Ubah ukuran gambar (misalnya, 2 kali lebih besar)
        for (int i = 0; i < frames.length; i++) {
            frames[i].scale(frames[i].getWidth() * 4    , frames[i].getHeight() * 4); // Menggandakan ukuran gambar
        }

        currentFrame = 0; // Mulai dari frame pertama
        frameDelay = 10; // Delay antara frame (ubah sesuai kebutuhan)
        delayCounter = 0; // Inisialisasi counter delay

        setImage(frames[currentFrame]); // Set gambar awal
    }

    public void act() {
        animateFlag(); // Panggil metode untuk animasi
    }

    // Method untuk melakukan animasi torch
    private void animateFlag() {
        delayCounter++; // Increment counter delay

        // Periksa apakah delay counter sudah mencapai frameDelay
        if (delayCounter >= frameDelay) {
            currentFrame = (currentFrame + 1) % frames.length; // Ganti ke frame berikutnya
            setImage(frames[currentFrame]); // Set gambar saat ini
            delayCounter = 0; // Reset counter delay
        }
    }
}
