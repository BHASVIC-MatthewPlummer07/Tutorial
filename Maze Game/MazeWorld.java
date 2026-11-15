import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MazeWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MazeWorld extends World
{

    /**
     * Constructor for objects of class MazeWorld.
     * 
     */
    public MazeWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 600, 1); 
        prepare();
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        MazeBlock mazeBlock = new MazeBlock();
        addObject(mazeBlock,0,550);
        MazeBlock mazeBlock2 = new MazeBlock();
        addObject(mazeBlock2,100,550);
        MazeBlock mazeBlock3 = new MazeBlock();
        addObject(mazeBlock3,150,550);
        mazeBlock2.setLocation(50,550);
        mazeBlock3.setLocation(100,550);
        MazeBlock mazeBlock4 = new MazeBlock();
        addObject(mazeBlock4,0,0);
        MazeBlock mazeBlock5 = new MazeBlock();
        addObject(mazeBlock5,50,0);
        mazeBlock5.setLocation(50,0);
        MazeBlock mazeBlock6 = new MazeBlock();
        addObject(mazeBlock6,50,0);
        mazeBlock5.setLocation(150,0);
        mazeBlock5.setLocation(100,0);
        mazeBlock4.setLocation(0,0);
        mazeBlock5.setLocation(50,0);
        mazeBlock6.setLocation(100,0);
        mazeBlock.setLocation(0,550);
        mazeBlock2.setLocation(50,550);
        mazeBlock3.setLocation(100,550);
        MazeBlock mazeBlock7 = new MazeBlock();
        addObject(mazeBlock7,150,0);
        MazeBlock mazeBlock8 = new MazeBlock();
        addObject(mazeBlock8,200,0);
        MazeBlock mazeBlock9 = new MazeBlock();
        addObject(mazeBlock9,250,0);
        MazeBlock mazeBlock10 = new MazeBlock();
        addObject(mazeBlock10,300,0);
        MazeBlock mazeBlock11 = new MazeBlock();
        addObject(mazeBlock11,50,100);
        MazeBlock mazeBlock12 = new MazeBlock();
        addObject(mazeBlock12,100,100);
        MazeBlock mazeBlock13 = new MazeBlock();
        addObject(mazeBlock13,150,100);
        MazeBlock mazeBlock14 = new MazeBlock();
        addObject(mazeBlock14,250,100);
        MazeBlock mazeBlock15 = new MazeBlock();
        addObject(mazeBlock15,200,100);
        MazeBlock mazeBlock16 = new MazeBlock();
        addObject(mazeBlock16,550,400);
        MazeBlock mazeBlock17 = new MazeBlock();
        addObject(mazeBlock17,550,500);
        MazeBlock mazeBlock18 = new MazeBlock();
        addObject(mazeBlock18,550,550);
        MazeBlock mazeBlock19 = new MazeBlock();
        addObject(mazeBlock19,500,550);
        MazeBlock mazeBlock20 = new MazeBlock();
        addObject(mazeBlock20,500,400);
        MazeBlock mazeBlock21 = new MazeBlock();
        addObject(mazeBlock21,450,400);
        MazeBlock mazeBlock22 = new MazeBlock();
        addObject(mazeBlock22,450,450);
        MazeBlock mazeBlock23 = new MazeBlock();
        addObject(mazeBlock23,350,0);
        MazeBlock mazeBlock24 = new MazeBlock();
        addObject(mazeBlock24,400,0);
        MazeBlock mazeBlock25 = new MazeBlock();
        addObject(mazeBlock25,500,0);
        MazeBlock mazeBlock26 = new MazeBlock();
        addObject(mazeBlock26,550,0);
        MazeBlock mazeBlock27 = new MazeBlock();
        addObject(mazeBlock27,550,50);
        MazeBlock mazeBlock28 = new MazeBlock();
        addObject(mazeBlock28,450,0);
        MazeBlock mazeBlock29 = new MazeBlock();
        addObject(mazeBlock29,550,100);
        MazeBlock mazeBlock30 = new MazeBlock();
        addObject(mazeBlock30,450,100);
        MazeBlock mazeBlock31 = new MazeBlock();
        addObject(mazeBlock31,500,100);
        MazeBlock mazeBlock32 = new MazeBlock();
        addObject(mazeBlock32,400,100);
        MazeBlock mazeBlock33 = new MazeBlock();
        addObject(mazeBlock33,0,100);
        MazeBlock mazeBlock34 = new MazeBlock();
        addObject(mazeBlock34,300,100);
        MazeBlock mazeBlock35 = new MazeBlock();
        addObject(mazeBlock35,400,150);
        MazeBlock mazeBlock36 = new MazeBlock();
        addObject(mazeBlock36,400,200);
        MazeBlock mazeBlock37 = new MazeBlock();
        addObject(mazeBlock37,450,200);
        MazeBlock mazeBlock38 = new MazeBlock();
        addObject(mazeBlock38,500,200);
        MazeBlock mazeBlock39 = new MazeBlock();
        addObject(mazeBlock39,550,150);
        MazeBlock mazeBlock40 = new MazeBlock();
        addObject(mazeBlock40,11*50,4*50);
        mazeBlock38.setLocation(11*50,5*50);
        MazeBlock mazeBlock41 = new MazeBlock();
        addObject(mazeBlock41,6*50,3*50);
        MazeBlock mazeBlock42 = new MazeBlock();
        addObject(mazeBlock42,6*50,4*50);
        MazeBlock mazeBlock43 = new MazeBlock();
        addObject(mazeBlock43,8*50,5*50);
        mazeBlock43.setLocation(4*50,4*50);
        MazeBlock mazeBlock44 = new MazeBlock();
        addObject(mazeBlock44,7*50,6*50);
        MazeBlock mazeBlock45 = new MazeBlock();
        addObject(mazeBlock45,6*50,6*50);
        MazeBlock mazeBlock46 = new MazeBlock();
        addObject(mazeBlock46,9*50,6*50);
        mazeBlock45.setLocation(6*50,6*50);
        MazeBlock mazeBlock47 = new MazeBlock();
        addObject(mazeBlock47,6*50,6*50);
        MazeBlock mazeBlock48 = new MazeBlock();
        addObject(mazeBlock48,5*50,6*50);
        MazeBlock mazeBlock49 = new MazeBlock();
        addObject(mazeBlock49,4*50,6*50);
        MazeBlock mazeBlock50 = new MazeBlock();
        addObject(mazeBlock50,4*50,5*50);
        MazeBlock mazeBlock51 = new MazeBlock();
        addObject(mazeBlock51,8*50,6*50);
        MazeBlock mazeBlock52 = new MazeBlock();
        addObject(mazeBlock52,10*50,6*50);
        MazeBlock mazeBlock53 = new MazeBlock();
        addObject(mazeBlock53,11*50,6*50);
        MazeBlock mazeBlock54 = new MazeBlock();
        addObject(mazeBlock54,3*50,4*50);
        MazeBlock mazeBlock55 = new MazeBlock();
        addObject(mazeBlock55,2*50,4*50);
        MazeBlock mazeBlock56 = new MazeBlock();
        addObject(mazeBlock56,0,3*50);
        MazeBlock mazeBlock57 = new MazeBlock();
        addObject(mazeBlock57,0,4*50);
        MazeBlock mazeBlock58 = new MazeBlock();
        addObject(mazeBlock58,0,5*50);
        MazeBlock mazeBlock59 = new MazeBlock();
        addObject(mazeBlock59,0,6*50);
        MazeBlock mazeBlock60 = new MazeBlock();
        addObject(mazeBlock60,1*50,6*50);
        MazeBlock mazeBlock61 = new MazeBlock();
        addObject(mazeBlock61,2*50,6*50);
        MazeBlock mazeBlock62 = new MazeBlock();
        addObject(mazeBlock62,4*50,7*50);
        MazeBlock mazeBlock63 = new MazeBlock();
        addObject(mazeBlock63,4*50,8*50);
        MazeBlock mazeBlock64 = new MazeBlock();
        addObject(mazeBlock64,5*50,8*50);
        MazeBlock mazeBlock65 = new MazeBlock();
        addObject(mazeBlock65,6*50,8*50);
        MazeBlock mazeBlock66 = new MazeBlock();
        addObject(mazeBlock66,7*50,8*50);
        MazeBlock mazeBlock67 = new MazeBlock();
        addObject(mazeBlock67,8*50,9*50);
        MazeBlock mazeBlock68 = new MazeBlock();
        addObject(mazeBlock68,7*50,9*50);
        MazeBlock mazeBlock69 = new MazeBlock();
        addObject(mazeBlock69,6*50,9*50);
        mazeBlock64.setLocation(0,10*50);
        mazeBlock66.setLocation(4*50,10*50);
        mazeBlock65.setLocation(5*50,10*50);
        MazeBlock mazeBlock70 = new MazeBlock();
        addObject(mazeBlock70,9*50,11*50);
        MazeBlock mazeBlock71 = new MazeBlock();
        addObject(mazeBlock71,8*50,11*50);
        MazeBlock mazeBlock72 = new MazeBlock();
        addObject(mazeBlock72,7*50,11*50);
        MazeBlock mazeBlock73 = new MazeBlock();
        addObject(mazeBlock73,6*50,11*50);
        MazeBlock mazeBlock74 = new MazeBlock();
        addObject(mazeBlock74,5*50,11*50);
        MazeBlock mazeBlock75 = new MazeBlock();
        addObject(mazeBlock75,4*50,11*50);
        MazeBlock mazeBlock76 = new MazeBlock();
        addObject(mazeBlock76,3*50,11*50);
        MazeBlock mazeBlock77 = new MazeBlock();
        addObject(mazeBlock77,0,9*50);
        MazeBlock mazeBlock78 = new MazeBlock();
        addObject(mazeBlock78,0,8*50);
        MazeBlock mazeBlock79 = new MazeBlock();
        addObject(mazeBlock79,0,7*50);
        mazeBlock65.setLocation(2*50,9*50);
        mazeBlock66.setLocation(4*50,9*50);
        mazeBlock66.setLocation(4*50,10*50);
        mazeBlock65.setLocation(3*50,8*50);
        mazeBlock16.setLocation(11*50,7*50);
        mazeBlock22.setLocation(8*50,8*50);
        mazeBlock67.setLocation(7*50,8*50);
        mazeBlock68.setLocation(6*50,8*50);
        mazeBlock21.setLocation(8*50,9*50);
        mazeBlock20.setLocation(11*50,8*50);
        MazeBlock mazeBlock80 = new MazeBlock();
        addObject(mazeBlock80,5*50,9*50);
        mazeBlock63.setLocation(5*50,8*50);
        mazeBlock63.setLocation(2*50,8*50);
        mazeBlock66.setLocation(2*50,10*50);
        mazeBlock80.setLocation(4*50,10*50);
        mazeBlock80.setLocation(5*50,9*50);
        mazeBlock65.setLocation(4*50,8*50);
        mazeBlock80.setLocation(6*50,9*50);
        mazeBlock69.setLocation(6*50,10*50);
        mazeBlock63.setLocation(2*50,9*50);
        MazeBlock mazeBlock81 = new MazeBlock();
        addObject(mazeBlock81,2*50,8*50);
        MazeBlock mazeBlock82 = new MazeBlock();
        addObject(mazeBlock82,4*50,9*50);
        mazeBlock21.setLocation(9*50,8*50);
        mazeBlock67.setLocation(8*50,9*50);
        MazeBlock mazeBlock83 = new MazeBlock();
        addObject(mazeBlock83,10*50,8*50);
        mazeBlock17.setLocation(10*50,10*50);
        mazeBlock17.setLocation(11*50,10*50);
        mazeBlock67.setLocation(8*50,9*50);
        MazeRunner mazeRunner = new MazeRunner(3);
        addObject(mazeRunner,44,51);
        SpeedBoost speedBoost = new SpeedBoost();
        addObject(speedBoost,453,148);
        SpeedBoost speedBoost2 = new SpeedBoost();
        addObject(speedBoost2,491,46);
        SpeedBoost speedBoost3 = new SpeedBoost();
        addObject(speedBoost3,56,490);
        SpeedBoost speedBoost4 = new SpeedBoost();
        addObject(speedBoost4,404,346);
        YouWinPlatform youWinPlatform = new YouWinPlatform();
        addObject(youWinPlatform,549,452);
        EnemyFlyer enemyFlyer = new EnemyFlyer();
        addObject(enemyFlyer,61,255);
        EnemyFlyer enemyFlyer2 = new EnemyFlyer();
        addObject(enemyFlyer2,176,146);
        EnemyFlyer enemyFlyer3 = new EnemyFlyer();
        addObject(enemyFlyer3,190,498);
        EnemyWalker enemyWalker = new EnemyWalker(true);
        addObject(enemyWalker,145,358);
        enemyWalker.setLocation(148,358);
        EnemyWalker enemyWalker2 = new EnemyWalker(false);
        addObject(enemyWalker2,358,249);
        SpeedBoost speedBoost5 = new SpeedBoost();
        addObject(speedBoost5,58,154);
        SpeedBoost speedBoost6 = new SpeedBoost();
        addObject(speedBoost6,352,176);
    }
}
