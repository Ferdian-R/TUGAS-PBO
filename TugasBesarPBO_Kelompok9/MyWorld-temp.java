import greenfoot.*;
import java.util.ArrayList;

public class MyWorld extends World {
    // Inisialisasi waktu mulai
    private Actor timeDisplay;
    private GreenfootImage bg;
    private GreenfootSound backgroundMusic;
    private int roomWidth = 1024;
    private int roomHeight = 1024;
    private HealthBar healthBar;
    private GreenfootImage victoryImage; // Gambar kemenangan
    private boolean gameWon = false; // Status apakah game sudah dimenangkan
    // Enemy counters and maximums
    private int skeletonCount = -5;
    private int maxSkeletons = 0;
    private int orcCount = -5;
    private int maxOrcs = 0;
    private int werewolfCount = -5;
    private int maxWerewolves = 0;
    private int slimeCount = -5;
    private int maxSlimes = 0;
    private int greatswordSkeletonCount = -5;
    private int maxGreatswordSkeletons = 0; // Total number of Greatsword Skeletons to summon
    private int orcRiderCount = -5; // Counter for Orc Riders
    private int maxOrcRiders = 0; // Total number of Orc Riders to summon
    // Tambahan variabel untuk timer
    private long startTime;
    private static final int GAME_TIME_LIMIT = 1 * 5 * 1000; // 2 menit dalam milidetik

    private int victoryTimer = 5; // Timer dalam detik
    private int countdownTimer = 0; // Timer untuk menghitung mundur
    // Spawn timers
    private int skeletonSpawnTime;
    private int orcSpawnTime;
    private int werewolfSpawnTime;
    private int slimeSpawnTime;
    private int greatswordSkeletonSpawnTime; // Timer for Greatsword Skeleton
    private int orcRiderSpawnTime; // Timer for Orc Rider
    private int skeletonSpawnCounter = -5;
    private int orcSpawnCounter = -5;
    private int werewolfSpawnCounter = -5;
    private int slimeSpawnCounter = -5;
    private int greatswordSkeletonSpawnCounter = -5; // Counter for tracking time until next spawn
    private int orcRiderSpawnCounter = -5; // Counter for tracking time until next Orc Rider spawn

    // Spawn delays
    private int skeletonDelay = 200;
    private int orcDelay = 250;
    private int werewolfDelay = 300;
    private int slimeDelay = 150;
    private int greatswordSkeletonDelay = 350; // Delay for Greatsword Skeleton
    private int orcRiderDelay = 400; // Delay for Orc Rider

    private int worldWidth = 800;
    private int worldHeight = 600;
    private Player player;

    private ArrayList<int[]> portalPositions;
    
    // Variabel untuk menampilkan waktu
    private int remainingTime; // Waktu tersisa dalam detik

    public MyWorld() {
        super(1024, 1024, 1, false);
        bg = new GreenfootImage("map-1.png");
        setBackground(bg);
        backgroundMusic = new GreenfootSound("backsound.mp3");
        backgroundMusic.playLoop();

        startTime = System.currentTimeMillis();
        player = new Player();
        addObject(player, roomWidth / 2, roomHeight / 2);
        
        addWalls();
        
        // Add the health bar at the top-left corner
        healthBar = new HealthBar(player.getMaxHealth());
        addObject(healthBar, 130, 50);
        
        Flag flag1 = new Flag();
        addObject(flag1, 473,820);
    
        Flag flag2 = new Flag();
        addObject(flag2, 610,820);
        
        Torch torch1 = new Torch();
        addObject(torch1, 343, 375); // Posisi torch (ubah sesuai kebutuhan)
    
        Torch torch2 = new Torch();
        addObject(torch2, 724, 375);
    
        Torch torch3 = new Torch();
        addObject(torch3, 345, 730);
    
        Torch torch4 = new Torch();
        addObject(torch4, 724, 730);

        portalPositions = new ArrayList<>();
        addPortal(540, 350);
        addPortal(790, 550);
        addPortal(255, 550);
        addPortal(540, 830);
        
        victoryImage = new GreenfootImage("VICTORY.png"); // Load victory image
        
        // Set spawn times
        skeletonSpawnTime = Greenfoot.getRandomNumber(200) + 100;
        orcSpawnTime = Greenfoot.getRandomNumber(200) + 100;
        werewolfSpawnTime = Greenfoot.getRandomNumber(200) + 100;
        slimeSpawnTime = Greenfoot.getRandomNumber(200) + 100;
        greatswordSkeletonSpawnTime = Greenfoot.getRandomNumber(200) + 100; // Random time for Greatsword Skeleton
        orcRiderSpawnTime = Greenfoot.getRandomNumber(200) + 100; // Random time for Orc Rider
        
        // Inisialisasi objek untuk menampilkan waktu
        timeDisplay = new Actor() {
            public void act() {
                updateTimeDisplay(); // Update waktu setiap act
            }
        };
        addObject(timeDisplay, 150, 30); // Posisi untuk menampilkan waktu
    }

    private void addPortal(int x, int y) {
        Portal portal = new Portal();
        addObject(portal, x, y);
        portalPositions.add(new int[] {x, y});
    }

    private void addWalls() {
        Wall01 wall01 = new Wall01();
        addObject(wall01, 367, 353);
        
        Wall02 wall02 = new Wall02();
        addObject(wall02, 687, 352);
        
        Wall03 wall03 = new Wall03();
        addObject(wall03, 264, 495);
    
        Wall04 wall04 = new Wall04();
        addObject(wall04, 264, 687);
        
        Wall05 wall05 = new Wall05();
        addObject(wall05, 370, 827);
        
        Wall06 wall06 = new Wall06();
        addObject(wall06, 705, 827);
        
        Wall07 wall07 = new Wall07();
        addObject(wall07, 799, 689);
        
        Wall08 wall08 = new Wall08();
        addObject(wall08, 802, 421);
        
        Wall09 wall09 = new Wall09();
        addObject(wall09, 809, 218);
        
        Wall10 wall10 = new Wall10();
        addObject(wall10, 722, 110);
        
        Wall11 wall11 = new Wall11();
        addObject(wall11, 273, 218);
        
        Wall12 wall12 = new Wall12();
        addObject(wall12, 340, 106);
    }

    public int getRoomWidth() {
        return roomWidth;
    }

    public int getRoomHeight() {
        return roomHeight;
    }
    
    public void act() {
        // Cek apakah pemain mati (HP <= 0)
        if (player.getHealth() <= 0) {
            Greenfoot.setWorld(new GameOver()); // Pindah ke dunia Game Over
            return; // Keluar dari metode act agar tidak mengeksekusi kode di bawahnya
        }   
        
        // Periksa apakah waktu sudah habis
        if (System.currentTimeMillis() - startTime >= GAME_TIME_LIMIT) {
            removeObjects(getObjects(Enemy.class));
            removeObjects(getObjects(Portal.class));
            return; // Keluar dari metode act agar tidak mengeksekusi kode di bawahnya
        }
        
        if (skeletonCount <= maxSkeletons) {
            skeletonSpawnCounter++;
            if (skeletonSpawnCounter >= skeletonSpawnTime + skeletonDelay) {
                summonSkeleton();
                skeletonSpawnCounter = 0;
                skeletonSpawnTime = Greenfoot.getRandomNumber(200) + 100;
            }
        }

        if (orcCount <= maxOrcs) {
            orcSpawnCounter++;
            if (orcSpawnCounter >= orcSpawnTime + orcDelay) {
                summonOrc();
                orcSpawnCounter = 0;
                orcSpawnTime = Greenfoot.getRandomNumber(200) + 100;
            }
        }

        if (werewolfCount <= maxWerewolves) {
            werewolfSpawnCounter++;
            if (werewolfSpawnCounter >= werewolfSpawnTime + werewolfDelay) {
                summonWerewolf();
                werewolfSpawnCounter = 0;
                werewolfSpawnTime = Greenfoot.getRandomNumber(200) + 100;
            }
        }

        if (slimeCount <= maxSlimes) {
            slimeSpawnCounter++;
            if (slimeSpawnCounter >= slimeSpawnTime + slimeDelay) {
                summonSlime();
                slimeSpawnCounter = 0;
                slimeSpawnTime = Greenfoot.getRandomNumber(200) + 100;
            }
        }
        
        // Summon Greatsword Skeleton
        if (greatswordSkeletonCount <= maxGreatswordSkeletons) {
            greatswordSkeletonSpawnCounter++;
            if (greatswordSkeletonSpawnCounter >= greatswordSkeletonSpawnTime + greatswordSkeletonDelay) {
                summonGreatswordSkeleton();
                greatswordSkeletonSpawnCounter = 0;
                greatswordSkeletonSpawnTime = Greenfoot.getRandomNumber(200) + 100;
            }
        }

        // Summon Orc Rider
        if (orcRiderCount <= maxOrcRiders) {
            orcRiderSpawnCounter++;
            if (orcRiderSpawnCounter >= orcRiderSpawnTime + orcRiderDelay) {
                summonOrcRider();
                orcRiderSpawnCounter = 0;
                orcRiderSpawnTime = Greenfoot.getRandomNumber(200) + 100;
            }
        }

        // Update h ealth bar according to player's current health
        healthBar.updateHealth(player.getHealth());
        // Periksa kondisi kemenangan
        // Hitung waktu tersisa
        remainingTime = (int) ((GAME_TIME_LIMIT - (System.currentTimeMillis() - startTime)) / 1000);
        updateTimeDisplay(); // Update display waktu
    }

    private void summonSkeleton() {
        Skeleton skeleton = new Skeleton();
        int[] randomPortal = portalPositions.get(Greenfoot.getRandomNumber(portalPositions.size()));
        addObject(skeleton, randomPortal[0], randomPortal[1]);
    }

    private void summonOrc() {
        Orc orc = new Orc();
        int[] randomPortal = portalPositions.get(Greenfoot.getRandomNumber(portalPositions.size()));
        addObject(orc, randomPortal[0], randomPortal[1]);
    }

    private void summonWerewolf() {
        Werewolf werewolf = new Werewolf();
        int[] randomPortal = portalPositions.get(Greenfoot.getRandomNumber(portalPositions.size()));
        addObject(werewolf, randomPortal[0], randomPortal[1]);
    }

    private void summonSlime() {
        Slime slime = new Slime();
        int[] randomPortal = portalPositions.get(Greenfoot.getRandomNumber(portalPositions.size()));
        addObject(slime, randomPortal[0], randomPortal[1]);
    }

    // Method to summon Greatsword Skeleton
    private void summonGreatswordSkeleton() {
        Greatsword_Skeleton greatswordSkeleton = new Greatsword_Skeleton();
        int[] randomPortal = portalPositions.get(Greenfoot.getRandomNumber(portalPositions.size()));
        addObject(greatswordSkeleton, randomPortal[0], randomPortal[1]);
    }

    // Method to summon Orc Rider
    private void summonOrcRider() {
        Orc_Rider orcRider = new Orc_Rider();
        int[] randomPortal = portalPositions.get(Greenfoot.getRandomNumber(portalPositions.size()));
        addObject(orcRider, randomPortal[0], randomPortal[1]);
    }
    
    public void decreaseSkeletonCount() {
        skeletonCount++;
    }

    public void decreaseOrcCount() {
        orcCount++;
    }

    public void decreaseWerewolfCount() {
        werewolfCount++;
    }

    public void decreaseSlimeCount() {
        slimeCount++;
    }

    public void decreaseGreatswordSkeletonCount() {
        greatswordSkeletonCount++;
    }

    public void decreaseOrcRiderCount() {
        orcRiderCount++;
    }
    
    private void updateTimeDisplay() {
        // Menggambar teks pada objek timeDisplay
        GreenfootImage img = new GreenfootImage(200, 50); // Ukuran gambar
        img.setColor(Color.WHITE); // Set warna teks
        img.drawString("Time Remaining: " + remainingTime + "s", 10, 30); // Tampilkan waktu
        timeDisplay.setImage(img); // Set gambar ke objek timeDisplay
    }
}