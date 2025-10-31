import greenfoot.*;

public class Player extends Actor{ 
    int speed = 3;
    private GreenfootImage spriteSheetRight, spriteSheetLeft, spriteSheetIdle, spriteSheetIdleLeft, spriteSheetAttack, spriteSheetAttackLeft, spriteSheetHurtRight, spriteSheetHurtLeft, spriteSheetDeath;
    private GreenfootImage[] movingRightFrames, movingLeftFrames, idleRightFrames, idleLeftFrames, attackFrames, attackLeftFrames, hurtRightFrames, hurtLeftFrames, deathFrames;
    private int currentFrame = 0, animationSpeed = 3, animationCounter = 0, attackFrame = 0,hurtAnimationFrame, hurtAnimationCounter = 0,deathAnimationFrame, deathAnimationCounter = 0;
    public boolean facingLeft = false, facingRight = true, isMovingRight = false, isMovingLeft = false, isAttacking = false, isHurt = false, isDeath = false, isGettingHurt = false;
    private double scale = 2.0;
    private int mouseClickCount = 0; // Counts the number of mouse clicks
    private int attackStage = 0;// Tracks the current stage of the attack
    private int attackRadius = 50;
    private int health = 1000;
    private GreenfootSound attack1, attack2, attack3;
    private GreenfootImage healthBar;
    private int maxHealthWidth = 100; // Lebar maksimum HP bar
    private int maxHealth = 1000;
    private int currentHealth = health;
    
    public Player() {
        // Panggil metode untuk menginisialisasi animasi dari sprite sheet
        AnimasiPlayerRight(); // Untuk animasi menghadap kanan
        AnimasiPlayerLeft();
        AnimasiPlayerIdleRight(); // Untuk animasi idle menghadap kanan
        AnimasiPlayerIdleLeft(); // Untuk animasi idle menghadap kiri
        AnimasiPlayerAttack();
        AnimasiPlayerAttackLeft();
        AnimasiPlayerHurtRight();
        AnimasiPlayerHurtLeft();
        AnimasiPlayerDeath();
        
        attack1 = new GreenfootSound("swordsman-att1.wav");
        attack2 = new GreenfootSound("swordsman-att2.wav");
        attack3 = new GreenfootSound("swordsman-att3.wav");
        // Inisialisasi HP bar
        healthBar = new GreenfootImage(maxHealthWidth, 10);
        updateHealthBar();
        
        setImage(idleRightFrames[0]); // Set gambar pertama sebagai gambar awal
    }
    
    // Metode untuk menggambar HP bar
    private void updateHealthBar() {
        healthBar.clear();
        int healthWidth = (int) ((double) health / 1000 * maxHealthWidth);
        healthBar.setColor(Color.RED);
        healthBar.fillRect(0, 0, healthWidth, 10);
        setImage(healthBar);
    }
    // Metode untuk memotong dan menginisialisasi frame dari sprite sheet hurt
    public void AnimasiPlayerDeath() {
        spriteSheetDeath = new GreenfootImage("Swordsman-Death.png"); // Path untuk sprite sheet hurt
        int frameCount = 4; // Misal ada 4 frame dalam satu baris
        int frameWidth = spriteSheetDeath.getWidth() / frameCount; // Lebar setiap frame
        int frameHeight = spriteSheetDeath.getHeight(); // Tinggi frame

        // Inisialisasi array hurtFrames
        deathFrames = new GreenfootImage[frameCount];

        // Potong sprite sheet hurt menjadi frame individual
        for (int i = 0; i < frameCount; i++) {
            deathFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            deathFrames[i].drawImage(spriteSheetDeath, -i * frameWidth, 0); // Potong gambar
            deathFrames[i].scale((int)(deathFrames[i].getWidth() * scale), (int)(deathFrames[i].getHeight() * scale)); // Perbesar ukuran frame
        }
    }
    
    // Metode untuk memotong dan menginisialisasi frame dari sprite sheet hurt
    public void AnimasiPlayerHurtRight() {
        spriteSheetHurtRight = new GreenfootImage("Swordsman-Hurt-Right.png"); // Path untuk sprite sheet hurt
        int frameCount = 5; // Misal ada 6 frame dalam satu baris
        int frameWidth = spriteSheetHurtRight.getWidth() / frameCount; // Lebar setiap frame
        int frameHeight = spriteSheetHurtRight.getHeight(); // Tinggi frame

        // Inisialisasi array hurtFrames
        hurtRightFrames = new GreenfootImage[frameCount];

        // Potong sprite sheet hurt menjadi frame individual
        for (int i = 0; i < frameCount; i++) {
            hurtRightFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            hurtRightFrames[i].drawImage(spriteSheetHurtRight, -i * frameWidth, 0); // Potong gambar
            hurtRightFrames[i].scale((int)(hurtRightFrames[i].getWidth() * scale), (int)(hurtRightFrames[i].getHeight() * scale)); // Perbesar ukuran frame
        }
    }
    
    // Metode untuk memotong dan menginisialisasi frame dari sprite sheet hurt
    public void AnimasiPlayerHurtLeft() {
        spriteSheetHurtLeft = new GreenfootImage("Swordsman-Hurt-Left.png"); // Path untuk sprite sheet hurt
        int frameCount = 5; // Misal ada 6 frame dalam satu baris
        int frameWidth = spriteSheetHurtLeft.getWidth() / frameCount; // Lebar setiap frame
        int frameHeight = spriteSheetHurtLeft.getHeight(); // Tinggi frame

        // Inisialisasi array hurtFrames
        hurtLeftFrames = new GreenfootImage[frameCount];

        // Potong sprite sheet hurt menjadi frame individual
        for (int i = 0; i < frameCount; i++) {
            hurtLeftFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            hurtLeftFrames[i].drawImage(spriteSheetHurtLeft, -i * frameWidth, 0); // Potong gambar
            hurtLeftFrames[i].scale((int)(hurtLeftFrames[i].getWidth() * scale), (int)(hurtLeftFrames[i].getHeight() * scale)); // Perbesar ukuran frame
        }
    }
    
    // Animation for attacking
    public void AnimasiPlayerAttack() {
        spriteSheetAttack = new GreenfootImage("Swordsman-Attack02-right.png");
        int frameCount = 15;
        int frameWidth = spriteSheetAttack.getWidth() / frameCount;
        int frameHeight = spriteSheetAttack.getHeight();

        attackFrames = new GreenfootImage[frameCount];

        for (int i = 0; i < frameCount; i++) {
            attackFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            attackFrames[i].drawImage(spriteSheetAttack, -i * frameWidth, 0);
            attackFrames[i].scale((int)(attackFrames[i].getWidth() * scale), (int)(attackFrames[i].getHeight() * scale));
        }
    }
    
    // Left attack animation setup
    public void AnimasiPlayerAttackLeft() {
        spriteSheetAttackLeft = new GreenfootImage("Swordsman-Attack02-left.png");
        int frameCount = 15; // There are 15 frames in total for left attack as well
        int frameWidth = spriteSheetAttackLeft.getWidth() / frameCount;
        int frameHeight = spriteSheetAttackLeft.getHeight();

        attackLeftFrames = new GreenfootImage[frameCount];

        for (int i = 0; i < frameCount; i++) {
            attackLeftFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            attackLeftFrames[i].drawImage(spriteSheetAttackLeft, -i * frameWidth, 0);
            attackLeftFrames[i].scale((int)(attackLeftFrames[i].getWidth() * scale), (int)(attackLeftFrames[i].getHeight() * scale));
        }
    }
    
    // Metode untuk memotong dan menginisialisasi frame dari sprite sheet idle menghadap kanan
    public void AnimasiPlayerIdleRight() {
        spriteSheetIdle = new GreenfootImage("Swordsman-Idle-right.png"); // Path untuk sprite sheet idle
        int frameCount = 6; // Misal ada 6 frame dalam satu baris
        int frameWidth = spriteSheetIdle.getWidth() / frameCount; // Lebar setiap frame
        int frameHeight = spriteSheetIdle.getHeight(); // Tinggi frame

        // Inisialisasi array idleFrames
        idleRightFrames = new GreenfootImage[frameCount];

        // Potong sprite sheet idle menjadi frame individual
        for (int i = 0; i < frameCount; i++) {
            idleRightFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            idleRightFrames[i].drawImage(spriteSheetIdle, -i * frameWidth, 0); // Potong gambar
            idleRightFrames[i].scale((int)(idleRightFrames[i].getWidth() * scale), (int)(idleRightFrames[i].getHeight() * scale)); // Perbesar ukuran frame
        }
    }
    
    // Metode untuk memotong dan menginisialisasi frame dari sprite sheet idle menghadap kiri
    public void AnimasiPlayerIdleLeft() {
        spriteSheetIdleLeft = new GreenfootImage("Swordsman-Idle-left.png"); // Path untuk sprite sheet idle menghadap kiri
        int frameCount = 6; // Misal ada 6 frame dalam satu baris
        int frameWidth = spriteSheetIdleLeft.getWidth() / frameCount; // Lebar setiap frame
        int frameHeight = spriteSheetIdleLeft.getHeight(); // Tinggi frame

        // Inisialisasi array idleLeftFrames
        idleLeftFrames = new GreenfootImage[frameCount];

        // Potong sprite sheet idle menjadi frame individual
        for (int i = 0; i < frameCount; i++) {
            idleLeftFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            idleLeftFrames[i].drawImage(spriteSheetIdleLeft, -i * frameWidth, 0); // Potong gambar
            idleLeftFrames[i].scale((int)(idleLeftFrames[i].getWidth() * scale), (int)(idleLeftFrames[i].getHeight() * scale)); // Perbesar ukuran frame
        }
    }
    

    // Metode untuk memotong dan menginisialisasi frame dari sprite sheet kanan
    public void AnimasiPlayerRight() {
        spriteSheetRight = new GreenfootImage("Swordsman-Walk-right.png");
        int frameCount = 8; // Misal ada 8 frame dalam satu baris
        int frameWidth = spriteSheetRight.getWidth() / frameCount; // Lebar setiap frame
        int frameHeight = spriteSheetRight.getHeight(); // Tinggi frame

        // Inisialisasi array frames
        movingRightFrames = new GreenfootImage[frameCount];

        // Potong sprite sheet menjadi frame individual
        for (int i = 0; i < frameCount; i++) {
            movingRightFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            movingRightFrames[i].drawImage(spriteSheetRight, -i * frameWidth, 0); // Potong gambar
            movingRightFrames[i].scale((int)(movingRightFrames[i].getWidth() * scale), (int)(movingRightFrames[i].getHeight() * scale)); // Perbesar ukuran frame
        }
    }

    // Metode untuk memotong dan menginisialisasi frame dari sprite sheet kiri
    public void AnimasiPlayerLeft() {
        spriteSheetLeft = new GreenfootImage("Swordsman-Walk-left.png"); // Ganti dengan nama sprite sheet kiri
        int frameCount = 8; // Misal ada 8 frame dalam satu baris
        int frameWidth = spriteSheetLeft.getWidth() / frameCount; // Lebar setiap frame
        int frameHeight = spriteSheetLeft.getHeight(); // Tinggi frame

        // Inisialisasi array frames
        movingLeftFrames = new GreenfootImage[frameCount];

        // Potong sprite sheet menjadi frame individual
        for (int i = 0; i < frameCount; i++) {
            movingLeftFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            movingLeftFrames[i].drawImage(spriteSheetLeft, -i * frameWidth, 0); // Potong gambar
            movingLeftFrames[i].scale((int)(movingLeftFrames[i].getWidth() * scale), (int)(movingLeftFrames[i].getHeight() * scale)); // Perbesar ukuran frame
        }
    }


    public void act() {
        // Determine if the mouse is on the left or right of the player
        MouseInfo mouse = Greenfoot.getMouseInfo();
        if (mouse != null) {
            if (mouse.getX() < getX()) {
                facingRight = false; // Mouse is on the left side, face left
            } else {
                facingRight = true; // Mouse is on the right side, face right
            }
            
        // Check for left mouse click to initiate or progress attack
        if (Greenfoot.mousePressed(null) && Greenfoot.getMouseInfo().getButton() == 1 && !isAttacking) {
            // Check for left mouse button only (button 1 is the left mouse button)
            mouseClickCount++;
            if (mouseClickCount <= 3) { // Allow a maximum of 3 clicks for 3 attack stages
                isAttacking = true;
                // Set the starting frame for the current attack stage
                attackFrame = attackStage * 5; // Stage 0 starts at frame 0, Stage 1 at frame 5, Stage 2 at frame 10
            }
            
            if (isAttacking) {
            // Periksa musuh dalam radius serangan
            attackEnemiesInRadius();
            }
        }
        
        // Handle animations
        animate();
        updateDirection();
        moveAround();
    }
}

    public void moveAround() {
    int newX = getX();
    int newY = getY();
    boolean canMove = true; // Variabel untuk mengecek apakah pemain bisa bergerak
    isMovingRight = false; // Anggap pemain tidak bergerak
    isMovingLeft = false;

    // Tentukan pergerakan berdasarkan input
    if (Greenfoot.isKeyDown("w")) {
        newY -= speed; // Gerak atas
        isMovingRight = true; // Anggap pemain tidak bergerak
        isMovingLeft = true; // Pemain bergerak
    }
    if (Greenfoot.isKeyDown("a")) {
        newX -= speed; // Gerak kiri
        isMovingRight = true; // Anggap pemain tidak bergerak
        isMovingLeft = true;
    }
    if (Greenfoot.isKeyDown("s")) {
        newY += speed; // Gerak bawah
        isMovingRight = true; // Anggap pemain tidak bergerak
        isMovingLeft = true;
    }
    if (Greenfoot.isKeyDown("d")) {
        newX += speed; // Gerak kanan
        isMovingRight = true; // Anggap pemain tidak bergerak
        isMovingLeft = true;
    }

    // Menghitung posisi baru
    int halfWidth = getImage().getWidth() / 1; // Setengah lebar pemain
    int halfHeight = getImage().getHeight() / 1; // Setengah tinggi pemain

    // Membatasi gerakan agar tidak keluar dari batas peta
    MyWorld world = (MyWorld) getWorld();
    newX = Math.max(halfWidth, Math.min(newX, world.getRoomWidth() - halfWidth)); // Batas kiri dan kanan
    newY = Math.max(halfHeight, Math.min(newY, world.getRoomHeight() - halfHeight)); // Batas atas dan bawah

    int offset = 14;    // Cek tabrakan untuk setiap arah
    if (Greenfoot.isKeyDown("w") && getOneObjectAtOffset(0 , -speed - offset, Environtment.class) != null) {
        canMove = false; // Tidak bisa bergerak ke atas
    }
    if (Greenfoot.isKeyDown("a") && getOneObjectAtOffset(-speed - offset, 0, Environtment.class) != null) {
        canMove = false; // Tidak bisa bergerak ke kiri
    }
    if (Greenfoot.isKeyDown("s") && getOneObjectAtOffset(0, speed + offset, Environtment.class) != null) {
        canMove = false; // Tidak bisa bergerak ke bawah
    }
    if (Greenfoot.isKeyDown("d") && getOneObjectAtOffset(speed + offset, 0, Environtment.class) != null) {
        canMove = false; // Tidak bisa bergerak ke kanan
    }

    // Jika tidak ada tabrakan, set lokasi baru
    if (canMove) {
        setLocation(newX, newY);
    }

    // Jika tidak ada tombol yang ditekan, isMoving harus false
    if (!Greenfoot.isKeyDown("w") && !Greenfoot.isKeyDown("a") &&
        !Greenfoot.isKeyDown("s") && !Greenfoot.isKeyDown("d")) {
        isMovingRight = false; // Anggap pemain tidak bergerak
        isMovingLeft = false;
    }
}



    public void updateDirection() {
        // Mendapatkan informasi posisi mouse
        MouseInfo mouse = Greenfoot.getMouseInfo();
        if (mouse != null) {
            // Cek apakah kursor di kiri atau kanan aktor
            if (mouse.getX() < getX()) {
                if (facingRight) { // Jika sebelumnya menghadap kanan, ubah ke kiri
                    facingRight = false;
                    AnimasiPlayerLeft(); // Muat animasi kiri
                }
            } else {
                if (!facingRight) { // Jika sebelumnya menghadap kiri, ubah ke kanan
                    facingRight = true;
                    AnimasiPlayerRight(); // Muat animasi kanan
                }
            }
        }
    }


    public void animate() {
    animationCounter++;

    // Dapatkan posisi mouse untuk menentukan arah
    MouseInfo mouse = Greenfoot.getMouseInfo();
    if (mouse != null) {
        // Jika kursor di kanan pemain, set menghadap kanan
        if (mouse.getX() > getX()) {
            facingRight = true;
        } 
        // Jika kursor di kiri pemain, set menghadap kiri
        else if (mouse.getX() < getX()) {
            facingRight = false;
        }
    }

    // Animasi Death
    if (isDeath) {
    deathAnimationCounter++;
    if (deathAnimationCounter >= animationSpeed) {
        deathAnimationCounter = 0;
        
        // Pastikan deathAnimationFrame tidak melebihi panjang array deathFrames
        if (deathAnimationFrame < deathFrames.length) {
            setImage(deathFrames[deathAnimationFrame]); // Set gambar berdasarkan frame saat ini
            deathAnimationFrame++;
        } else {
            // Animasi sudah selesai, kunci pada frame terakhir
            setImage(deathFrames[deathFrames.length - 1]);
        }
    } else {
        // Jika animasi sedang berjalan, set frame terakhir untuk sementara
        setImage(deathFrames[deathFrames.length - 1]);
    }
}
    else if (isGettingHurt) {
            hurtAnimationCounter++;
            if (hurtAnimationCounter >= speed) {
                hurtAnimationCounter = 0; // Reset counter
                if(facingRight){
                    // Set image ke frame hurt
                    setImage(hurtRightFrames[hurtAnimationFrame]);
                    hurtAnimationFrame++;
                    // Cek apakah animasi selesai
                    if (hurtAnimationFrame >= hurtRightFrames.length) {
                        isGettingHurt = false; // Reset status hurt setelah animasi selesai
                        }
                }else {
                    // Set image ke frame hurt
                    setImage(hurtLeftFrames[hurtAnimationFrame]);
                    hurtAnimationFrame++;
                    // Cek apakah animasi selesai
                    if (hurtAnimationFrame >= hurtLeftFrames.length) {
                        isGettingHurt = false; // Reset status hurt setelah animasi selesai
                        }
                    }
                }
        }
    else if (isAttacking) {
        
        if (animationCounter >= animationSpeed) {
            animationCounter = 0;
            attackFrame++; // Move to the next frame of attack


            if (facingRight) {
                setImage(attackFrames[attackFrame]); // Animasi serangan sisi kanan
            } else {
                setImage(attackLeftFrames[attackFrame]); // Animasi serangan sisi kiri
            }
            
            if(attackStage == 0 && attackFrame <= 4){
                attack1.play();
            }
            if(attackStage == 1 && attackFrame <= 9){
                attack2.play();
            }
            if(attackStage == 2 && attackFrame <= 14){
                attack3.play();
            }
            // Mengecek apakah kita sudah selesai dengan frame attack pada stage ini
            if ((attackStage == 0 && attackFrame >= 4) || 
                (attackStage == 1 && attackFrame >= 9) || 
                (attackStage == 2 && attackFrame >= 14)) {
                
                isAttacking = false; // Berhenti menyerang setelah stage saat ini selesai

                if (attackStage == 2) {
                    // Jika sudah tahap terakhir, reset untuk cycle serangan baru
                    mouseClickCount = 0; // Reset hitungan klik
                    attackStage = 0;     // Reset ke stage pertama
                } else {
                    // Lanjutkan ke stage serangan berikutnya
                    attackStage++;
                }
            }
        }
    }
    // Animasi untuk berjalan ke kanan atau kiri berdasarkan posisi kursor
    else if (isMovingRight || isMovingLeft) {
        if (animationCounter >= animationSpeed) {
            animationCounter = 0;
            
            if (facingRight) {
                currentFrame = (currentFrame + 1) % movingRightFrames.length;
                setImage(movingRightFrames[currentFrame]); // Animasi bergerak ke kanan
            } else {
                currentFrame = (currentFrame + 1) % movingLeftFrames.length;
                setImage(movingLeftFrames[currentFrame]); // Animasi bergerak ke kiri
            }
        }
    } 
    // Animasi idle ketika tidak bergerak
    else {
        if (facingRight) {
            if (animationCounter >= animationSpeed) {
                animationCounter = 0;
                currentFrame = (currentFrame + 1) % idleRightFrames.length;
                setImage(idleRightFrames[currentFrame]); // Animasi idle kanan
            }
        } else {
            if (animationCounter >= animationSpeed) {
                animationCounter = 0;
                currentFrame = (currentFrame + 1) % idleLeftFrames.length;
                setImage(idleLeftFrames[currentFrame]); // Animasi idle kiri
            }
        }
    }
}

private void attackEnemiesInRadius() {
    // Mendapatkan semua musuh di dalam radius
    java.util.List<Enemy> enemies = getObjectsInRange(attackRadius, Enemy.class);
    
    for (Enemy enemy : enemies) {
        // Assuming the Enemy class implements Attackable interface
        if (enemy instanceof Attackable) {
            ((Attackable) enemy).takeDamage(30); // Mengurangi HP musuh
        }
    }
}

// Modifikasi metode untuk mengurangi health saat diserang
    public void takeDamage(int damage) {
        health -= damage;
        currentHealth = Math.max(0, currentHealth - damage);
        if (health <= 0) {
            // Pemain mati atau kalah
            isDeath = true;
            deathAnimationFrame = 0;
        } else {
            isGettingHurt = true; // Set status hurt menjadi true
            hurtAnimationFrame = 0; // Reset frame animasi hurt
        }
    }
    
    public int getMaxHealth() {
        return maxHealth;
    }

    public int getHealth() {
        return currentHealth;
    }
}


