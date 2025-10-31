import greenfoot.*;

public class Portal extends Environtment {
    private GreenfootImage spriteSheetPortal;
    private GreenfootImage[] portalFrames;
    private int currentFrame = 0;
    private int animationSpeed = 5;
    private int animationCounter = 0;
    private double scale = 3.0;

    private int savedRotation = 0;

    public Portal() {
        prepareAnimation();
    }

    public void act() {
        animasiPortal();
    }

    @Override
    public void setRotation(int rotation) {
        super.setRotation(rotation);
        savedRotation = rotation;
    }

    private void prepareAnimation() {
        spriteSheetPortal = new GreenfootImage("portal3.png");
        int frameCount = 3;
        int frameWidth = spriteSheetPortal.getWidth() / frameCount;
        int frameHeight = spriteSheetPortal.getHeight();
        portalFrames = new GreenfootImage[frameCount];

        for (int i = 0; i < frameCount; i++) {
            portalFrames[i] = new GreenfootImage(frameWidth, frameHeight);
            portalFrames[i].drawImage(spriteSheetPortal, -i * frameWidth, 0);
            portalFrames[i].scale((int)(portalFrames[i].getWidth() * scale),
                                  (int)(portalFrames[i].getHeight() * scale));
        }

        setImage(portalFrames[0]);
    }

    private void animasiPortal() {
        animationCounter++;
        if (animationCounter >= animationSpeed) {
            currentFrame = (currentFrame + 1) % portalFrames.length;

            int currentRotation = savedRotation;

            setImage(portalFrames[currentFrame]);

            setRotation(currentRotation);

            animationCounter = 0;
        }
    }

        
}