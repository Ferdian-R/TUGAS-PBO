import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Orc_Rider extends Enemy implements Attackable, IChaseable {
    private int speed = 3;  // Kecepatan Orc Rider mungkin lebih tinggi
    private GreenfootImage spriteSheetIdle, spriteSheetHurt, spriteSheetWalkRight, spriteSheetWalkLeft, spriteSheetDeath, spriteSheetAttackRight, spriteSheetAttackLeft;
    private GreenfootImage[] idleFrames, hurtFrames, walkRightFrames, walkLeftFrames, deathFrames, attackRightFrames, attackLeftFrames;
    private int currentFrame = 0, animationSpeed = 6, animationCounter = 0;
    private double scale = 2.0;
    private int health = 150; // Kesehatan Orc Rider lebih tinggi
    private boolean isHurt, isDead, isWalkingRight, isWalkingLeft, isDying, isAttackingRight, isAttackingLeft; 
    private double stoppingDistance = 50; // Stopping distance lebih jauh
    private int hurtAnimationDuration = 10, hurtAnimationCounter = 0; 
    private int deathAnimationDuration = 20, deathAnimationCounter = 0; 
    private int attackRange = 50, attackCooldownCounter = 0; // Jangkauan serangan lebih jauh
    private int attackAnimationCounter = 0; 
    private int attackAnimationDuration = 15; 
    private int attackCooldown = attackAnimationDuration * 5; 
    private int damage = 15; // Kerusakan yang diberikan oleh Orc Rider lebih tinggi
    private GreenfootSound attackSound; // Suara untuk serangan

    
    public Orc_Rider() {
        animasiOrcRider(); 
        loadHurtFrames(); 
        loadWalkFrames(); 
        loadDeathFrames(); 
        loadAttackFrames();
        setImage(idleFrames[0]);
        attackSound = new GreenfootSound("sak.wav"); // Ganti dengan file suara yang sesuai
    }
    
    public void act() {
        if (isDead) {
            handleDeath();
            return;
        }
        if (isHurt) {
            handleHurtAnimation();
            return; 
        } else if (isAttackingRight || isAttackingLeft) {
            handleAttackAnimation(); 
        } else {
            updateAnimation();
            checkForAttack();
            if (!isDead) {
                Actor player = getWorld().getObjects(Player.class).isEmpty() ? null : getWorld().getObjects(Player.class).get(0);
                chaseTarget(player);
            }
        }

        if (attackCooldownCounter > 0) {
            attackCooldownCounter--;
        }
    }

    public void animasiOrcRider() {
        spriteSheetIdle = new GreenfootImage("Orc rider-Idle.png"); 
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
        } else if (isAttackingRight || isAttackingLeft && !isHurt) {
            handleAttackAnimation();
        } else {
            handleIdleAnimation();
        }
    }

    public void loadAttackFrames() {
        spriteSheetAttackRight = new GreenfootImage("Orc rider-Attack-Right.png");
        spriteSheetAttackLeft = new GreenfootImage("Orc rider-Attack-Left.png");
        
        int frameCount = 8; 
        int frameWidth = spriteSheetAttackRight.getWidth() / frameCount;
        int frameHeight = spriteSheetAttackRight.getHeight();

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
        if (isHurt) {
            return; 
        }

        attackAnimationCounter++;
        if (attackAnimationCounter >= attackAnimationDuration) {
            isAttackingRight = false;
            isAttackingLeft = false;
            attackAnimationCounter = 0; 
        } else {
            if (isAttackingRight) {
                currentFrame = (attackAnimationCounter / animationSpeed) % attackRightFrames.length;
                setImage(attackRightFrames[currentFrame]);
            } else if (isAttackingLeft) {
                currentFrame = (attackAnimationCounter / animationSpeed) % attackLeftFrames.length;
                setImage(attackLeftFrames[currentFrame]);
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

            if (((Player)player).isDeath) {
                return; 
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
                attackSound.play(); 
                ((Player) player).takeDamage(damage); 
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
            int orcRiderX = getX();
            int orcRiderY = getY();
            
            int dx = targetX - orcRiderX;
            int dy = targetY - orcRiderY;
            double distance = Math.hypot(dx, dy);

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
                setLocation(orcRiderX + moveX, orcRiderY + moveY);

            } else {
                isWalkingRight = false;
                isWalkingLeft = false;
                currentFrame = 0; 
                checkForAttack(); 

                if (!isAttackingRight && !isAttackingLeft && distance > attackRange) {
                    handleIdleAnimation();
                }
            }
        }
    }

    public void loadHurtFrames() {
        spriteSheetHurt = new GreenfootImage("Orc rider-Hurt.png");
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
            isHurt = true;
            isAttackingRight = false;  
            isAttackingLeft = false;   
            attackAnimationCounter = 0; 
            hurtAnimationCounter = 0;  
            handleHurtAnimation();     
        }

        if (health <= 0 && !isDead) {
            isDead = true;
            isDying = true; 
            deathAnimationCounter = 0; 
        }
    }

    public void loadWalkFrames() {
        spriteSheetWalkRight = new GreenfootImage("Orc rider-Walk-Right.png"); 
        spriteSheetWalkLeft = new GreenfootImage("Orc rider-Walk-Left.png"); 

        int frameCount = 8; 
        int frameWidth = spriteSheetWalkRight.getWidth() / frameCount; 
        int frameHeight = spriteSheetWalkRight.getHeight(); 

        walkRightFrames = new GreenfootImage[frameCount];
        walkLeftFrames = new GreenfootImage[frameCount];

        for (int i = 0; i < frameCount; i++) {
            walkRightFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            walkRightFrames[i].drawImage(spriteSheetWalkRight, -i * frameWidth, 0);
            walkRightFrames[i].scale((int)(walkRightFrames[i].getWidth() * scale), (int)(walkRightFrames[i].getHeight() * scale));
        }

        for (int i = 0; i < frameCount; i++) {
            walkLeftFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            walkLeftFrames[i].drawImage(spriteSheetWalkLeft, -i * frameWidth, 0);
            walkLeftFrames[i].scale((int)(walkLeftFrames[i].getWidth() * scale), (int)(walkLeftFrames[i].getHeight() * scale));
        }
    }
    
    public void loadDeathFrames() {
        spriteSheetDeath = new GreenfootImage("Orc rider-Death.png"); 
        int frameCount = 4; 
        int frameWidth = spriteSheetDeath.getWidth() / frameCount; 
        int frameHeight = spriteSheetDeath.getHeight(); 

        deathFrames = new GreenfootImage[frameCount];

        for (int i = 0; i < frameCount; i++) {
            deathFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            deathFrames[i].drawImage(spriteSheetDeath, -i * frameWidth, 0);
            deathFrames[i].scale((int)(deathFrames[i].getWidth() * scale), (int)(deathFrames[i].getHeight() * scale));
        }
    }
}
