import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 600, 1); 
        prepare();
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Player player = new Player();
        addObject(player,46,264);
        Enemy enemy = new Enemy();
        addObject(enemy, 50, 60);
        Enemy enemy2 = new Enemy();
        addObject(enemy2, 100, 200);
        Enemy enemy3 = new Enemy();
        addObject(enemy3, 200, 320);

        enemy3.setLocation(105,537);
        player.setLocation(243,334);
        enemy2.setLocation(105,345);
        enemy.setLocation(99,130);
        player.setLocation(220,212);
        enemy.setLocation(98,113);
        player.setLocation(162,92);
        enemy.setLocation(350,286);
        Enemy enemy4 = new Enemy();
        addObject(enemy4,480,409);
        Enemy enemy5 = new Enemy();
        addObject(enemy5,680,288);
        Enemy enemy6 = new Enemy();
        addObject(enemy6,674,536);
        Enemy enemy7 = new Enemy();
        addObject(enemy7,290,503);
        Enemy enemy8 = new Enemy();
        addObject(enemy8,794,309);
        Enemy enemy9 = new Enemy();
        addObject(enemy9,496,572);
        enemy.setLocation(491,249);
        enemy7.setLocation(193,423);
        enemy2.setLocation(86,301);
        enemy7.setLocation(183,427);
    }
}
