    import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
    
    public class Skeleton extends Enemy implements Attackable, IChaseable {
        private int speed = 2; 
        private GreenfootImage spriteSheetIdle, spriteSheetHurt, spriteSheetWalkRight, spriteSheetWalkLeft, spriteSheetDeath, spriteSheetAttackRight, spriteSheetAttackLeft;
        private GreenfootImage[] idleFrames, hurtFrames, walkRightFrames, walkLeftFrames, deathFrames, attackRightFrames, attackLeftFrames;
        private int currentFrame = 0, animationSpeed = 6, animationCounter = 0;
        private double scale = 2.0;
        private int health = 100; 
        private boolean isHurt, isDead, isWalkingRight, isWalkingLeft, isDying, isAttackingRight, isAttackingLeft; 
        private double stoppingDistance = 40; 
        private int hurtAnimationDuration = 10, hurtAnimationCounter = 0; 
        private int deathAnimationDuration = 20, deathAnimationCounter = 0; 
        private int attackRange = 40, attackCooldownCounter = 0; // Range and cooldown for attack 
        private int attackAnimationCounter = 0; // Duration of attack animation
        // Inisialisasi variabel attackCooldown agar sinkron dengan durasi animasi
        private int attackAnimationDuration = 15; // Durasi animasi serangan
        private int attackCooldown = attackAnimationDuration * 5; // Cooldown serangan dua kali durasi animasi (30)
        private int damage = 10; // Kerusakan yang diberikan oleh Skeleton
        private GreenfootSound attackSound; // Sound for the attack
    
        
        public Skeleton() {
            animasiSkeleton(); 
            loadHurtFrames(); 
            loadWalkFrames(); 
            loadDeathFrames(); 
            loadAttackFrames();
            setImage(idleFrames[0]);
            attackSound = new GreenfootSound("sak.wav");
        }
        
        public void act() {
        if (isDead) {
            handleDeath();
            return;
        }
        // Prioritas: Jika terluka, jalankan animasi terluka dan jangan lakukan apa-apa
        if (isHurt) {
            handleHurtAnimation();
            return; // Keluar dari metode act jika sedang terluka
        }
    
        // Jika sedang menyerang, jalankan animasi serangan
        else if (isAttackingRight || isAttackingLeft) {
            handleAttackAnimation(); // Pastikan ini dipanggil saat menyerang
        }
    
        // Jika tidak terluka atau menyerang, update animasi lain dan cek serangan
        else {
            updateAnimation();
            checkForAttack();
            if (!isDead) {
                Actor player = getWorld().getObjects(Player.class).isEmpty() ? null : getWorld().getObjects(Player.class).get(0);
                chaseTarget(player);
            }
        }
    
        // Kurangi attackCooldownCounter jika lebih besar dari 0
        if (attackCooldownCounter > 0) {
            attackCooldownCounter--;
        }
    }
    
        public void animasiSkeleton() {
            spriteSheetIdle = new GreenfootImage("Skeleton-Idle.png"); 
            int frameCount = 6; 
            int frameWidth = spriteSheetIdle.getWidth() / frameCount; 
            int frameHeight = spriteSheetIdle.getHeight(); 
            idleFrames = new GreenfootImage[frameCount];
            for (int i = 0; i < frameCount; i++) {
                idleFrames[i] = new GreenfootImage(frameWidth, frameHeight);
                idleFrames[i].drawImage(spriteSheetIdle, -i * frameWidth, 0); 
                idleFrames[i].scale((int)(idleFrames[i].getWidth() * scale), (int)(idleFrames[i].getHeight() * scale)); 
            }
        }
    
        public void updateAnimation() {
            if (isDead) return; 
    
            animationCounter++;
            if (isHurt) {
                handleHurtAnimation();
                isAttackingRight = false;
                isAttackingLeft = false;
                isHurt = false;
            } else if (isWalkingRight || isWalkingLeft) {
                handleWalkAnimation();
            } else if(isAttackingRight || isAttackingLeft && !isHurt){
                handleAttackAnimation();
            }else {
                handleIdleAnimation();
            }
        }
     
        public void loadAttackFrames() {
            spriteSheetAttackRight = new GreenfootImage("Skeleton-Attack-Right.png");
            spriteSheetAttackLeft = new GreenfootImage("Skeleton-Attack-Left.png");
            
            int frameCount = 6; // Misal ada 8 frame dalam satu baris
            int frameWidth = spriteSheetAttackRight.getWidth() / frameCount;
            int frameHeight = spriteSheetAttackRight.getHeight();
    
            // Inisialisasi array walkRightFrames dan walkLeftFrames
            attackRightFrames = new GreenfootImage[frameCount];
            attackLeftFrames = new GreenfootImage[frameCount];
    
            for (int i = 0; i < frameCount; i++) {
                attackRightFrames[i] = new GreenfootImage(frameWidth, frameHeight);
                attackRightFrames[i].drawImage(spriteSheetAttackRight, -i * frameWidth, 0);
                attackRightFrames[i].scale((int)(attackRightFrames[i].getWidth() * scale), (int)(attackRightFrames[i].getHeight() * scale));
            }
    
            for (int i = 0; i < frameCount; i++) {
                attackLeftFrames[i] = new GreenfootImage(frameWidth, frameHeight);
                attackLeftFrames[i].drawImage(spriteSheetAttackLeft, -i * frameWidth, 0);
                attackLeftFrames[i].scale((int)(attackLeftFrames[i].getWidth() * scale), (int)(attackLeftFrames[i].getHeight() * scale));
            }
        }
        
        private void handleAttackAnimation() {
        // Jika Skeleton sedang terluka, keluar dari animasi serangan
        if (isHurt) {
            return; // Langsung keluar dari metode jika sedang terluka
        }
    
        // Tambah penghitung animasi serangan
        attackAnimationCounter++;
        if (attackAnimationCounter >= attackAnimationDuration) {
            // Setelah animasi selesai, hentikan status menyerang
            isAttackingRight = false;
            isAttackingLeft = false;
            attackAnimationCounter = 0; // Reset penghitung animasi serangan
        } else {
            // Pilih frame animasi serangan berdasarkan arah
            if (isAttackingRight) {
                currentFrame = (attackAnimationCounter / animationSpeed) % attackRightFrames.length;
                setImage(attackRightFrames[currentFrame]); // Set gambar ke frame serangan kanan
            } else if (isAttackingLeft) {
                currentFrame = (attackAnimationCounter / animationSpeed) % attackLeftFrames.length;
                setImage(attackLeftFrames[currentFrame]); // Set gambar ke frame serangan kiri
            }
        }
    }
    
    
        private void checkForAttack() {
            if (isHurt) {
                return;
            }
    
            Actor player = getOneIntersectingObject(Player.class);
            if (player != null) {
                double distance = Math.hypot(player.getX() - getX(), player.getY() - getY());
    
                // Jika Player mati, Skeleton tidak menyerang
                if (((Player)player).isDeath) {
                    return; // Player sudah mati, Skeleton tidak menyerang
                }
    
                if (distance <= attackRange && attackCooldownCounter == 0) {
                    int dx = player.getX() - getX();
                    if (dx > 0) {
                        isAttackingRight = true;
                        isAttackingLeft = false;
                    } else {
                        isAttackingRight = false;
                        isAttackingLeft = true;
                    }
    
                    attackAnimationCounter = 0;
                    // Play the attack sound
                    attackSound.play(); // Play the attack sound effect
                    ((Player) player).takeDamage(10); // Misal damage sebesar 10
                    attackCooldownCounter = attackCooldown;
                }
            }
        }
    
        private void handleIdleAnimation() {
            if (animationCounter >= animationSpeed) {
                currentFrame = (currentFrame + 1) % idleFrames.length; 
                animationCounter = 0; 
            }
            setImage(idleFrames[currentFrame]); 
        }
    
        private void handleWalkAnimation() {
            if (animationCounter >= animationSpeed) {
                currentFrame = (currentFrame + 1) % (isWalkingRight ? walkRightFrames.length : walkLeftFrames.length);
                animationCounter = 0; 
            }
            setImage(isWalkingRight ? walkRightFrames[currentFrame] : walkLeftFrames[currentFrame]);
        }
    
        private void handleHurtAnimation() {
            hurtAnimationCounter++;
            if (hurtAnimationCounter >= hurtAnimationDuration) {
                isHurt = false; 
                currentFrame = 0; 
                setImage(hurtFrames[currentFrame]); 
            } else {
                currentFrame = (hurtAnimationCounter / animationSpeed) % hurtFrames.length;
                setImage(hurtFrames[currentFrame]); 
            }
        }
    
        private void handleDeath() {
            if (isDying) {
                deathAnimationCounter++;
                if (deathAnimationCounter >= deathAnimationDuration) {
                    isDying = false;
                    deathAnimationCounter = 0;
                } else {
                    currentFrame = (deathAnimationCounter / animationSpeed) % deathFrames.length;
                    setImage(deathFrames[currentFrame]);
                    return;
                }
            }
            if (!isDying) {
                getWorld().removeObject(this);
            }
        }
    
        @Override
        public void chaseTarget(Actor player) {
        if (player != null && !isHurt && !isAttackingRight && !isAttackingLeft) { 
            int targetX = player.getX();
            int targetY = player.getY();
            int skeletonX = getX();
            int skeletonY = getY();
            
            int dx = targetX - skeletonX;
            int dy = targetY - skeletonY;
            double distance = Math.hypot(dx, dy);
    
            // Jika Skeleton berada lebih jauh dari stoppingDistance, lanjutkan pengejaran
            if (distance > stoppingDistance) { 
                if (dx > 0) {
                    isWalkingRight = true; 
                    isWalkingLeft = false; 
                } else {
                    isWalkingRight = false; 
                    isWalkingLeft = true; 
                }
    
                int moveX = (int) (speed * dx / distance);
                int moveY = (int) (speed * dy / distance);
                setLocation(skeletonX + moveX, skeletonY + moveY);
    
            } else {
                // Skeleton sudah mencapai stopping distance, hentikan pergerakan dan cek serangan
                isWalkingRight = false;
                isWalkingLeft = false;
                currentFrame = 0; 
                checkForAttack(); // Cek apakah Skeleton bisa menyerang jika dalam jangkauan serangan
    
                // Jika tidak sedang menyerang dan di luar attackRange, jalankan animasi idle
                if (!isAttackingRight && !isAttackingLeft && distance > attackRange) {
                    handleIdleAnimation();
                }
            }
        }
    }
    
    
    
        public void loadHurtFrames() {
            spriteSheetHurt = new GreenfootImage("Skeleton-Hurt.png");
            int frameCount = 4;
            int frameWidth = spriteSheetHurt.getWidth() / frameCount;
            int frameHeight = spriteSheetHurt.getHeight();
    
            hurtFrames = new GreenfootImage[frameCount];
    
            for (int i = 0; i < frameCount; i++) {
                hurtFrames[i] = new GreenfootImage(frameWidth, frameHeight);
                hurtFrames[i].drawImage(spriteSheetHurt, -i * frameWidth, 0);
                hurtFrames[i].scale((int)(hurtFrames[i].getWidth() * scale), (int)(hurtFrames[i].getHeight() * scale));
            }
        } 
        
        @Override
        public void takeDamage(int damage) {
        health -= damage;
    
        if (health > 0 && !isDead) {
            // Jika Skeleton masih hidup dan menerima damage, set status terluka
            isHurt = true;
            isAttackingRight = false;  // Hentikan aksi serang kanan
            isAttackingLeft = false;   // Hentikan aksi serang kiri
            attackAnimationCounter = 0; // Reset penghitung animasi serangan
            hurtAnimationCounter = 0;  // Reset animasi hurt
            handleHurtAnimation();     // Jalankan animasi hurt
        }
    
        if (health <= 0 && !isDead) {
            isDead = true;
            isDying = true; 
            deathAnimationCounter = 0; 
        }
    }
    
    
    // Fungsi untuk memotong sprite sheet menjadi frame individual untuk walk
        public void loadWalkFrames() {
            spriteSheetWalkRight = new GreenfootImage("Skeleton-Walk-Right.png"); // Path untuk sprite sheet walk right
            spriteSheetWalkLeft = new GreenfootImage("Skeleton-Walk-Left.png"); // Path untuk sprite sheet walk left
    
            int frameCount = 8; // Misal ada 8 frame dalam satu baris
            int frameWidth = spriteSheetWalkRight.getWidth() / frameCount; // Lebar setiap frame
            int frameHeight = spriteSheetWalkRight.getHeight(); // Tinggi frame
    
            // Inisialisasi array walkRightFrames dan walkLeftFrames
            walkRightFrames = new GreenfootImage[frameCount];
            walkLeftFrames = new GreenfootImage[frameCount];
    
            // Potong sprite sheet walk right menjadi frame individual
            for (int i = 0; i < frameCount; i++) {
                walkRightFrames[i] = new GreenfootImage(frameWidth, frameHeight);
                walkRightFrames[i].drawImage(spriteSheetWalkRight, -i * frameWidth, 0);
                walkRightFrames[i].scale((int)(walkRightFrames[i].getWidth() * scale), (int)(walkRightFrames[i].getHeight() * scale));
            }
    
            // Potong sprite sheet walk left menjadi frame individual
            for (int i = 0; i < frameCount; i++) {
                walkLeftFrames[i] = new GreenfootImage(frameWidth, frameHeight);
                walkLeftFrames[i].drawImage(spriteSheetWalkLeft, -i * frameWidth, 0);
                walkLeftFrames[i].scale((int)(walkLeftFrames[i].getWidth() * scale), (int)(walkLeftFrames[i].getHeight() * scale));
            }
        }
        
        public void loadDeathFrames() {
        spriteSheetDeath = new GreenfootImage("Skeleton-Death.png"); // Path for the death sprite sheet
        int frameCount = 4; // Number of frames in the death animation
        int frameWidth = spriteSheetDeath.getWidth() / frameCount; // Width of each frame
        int frameHeight = spriteSheetDeath.getHeight(); // Height of each frame
    
        deathFrames = new GreenfootImage[frameCount];
    
            for (int i = 0; i < frameCount; i++) {
                deathFrames[i] = new GreenfootImage(frameWidth, frameHeight);
                deathFrames[i].drawImage(spriteSheetDeath, -i * frameWidth, 0);
                deathFrames[i].scale((int)(deathFrames[i].getWidth() * scale), (int)(deathFrames[i].getHeight() * scale));
            }
        }
        
        
    }
    
    
    
