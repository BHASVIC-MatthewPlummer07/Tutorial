import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MazeRunner here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MazeRunner extends Players
{
    /**
     * Act - do whatever the MazeRunner wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */

    int mazeRunnerLives;
    
    public MazeRunner(int lives)
    {
        getImage().scale(getImage().getWidth() / 3, getImage().getHeight() / 3);
        mazeRunnerLives = lives;
    }

    public void act()
    {
        // Add your action code here.
        slideAround();
        collectBoost();
        maxSpeed();
        mazeRunnerHit();
        youWin();
        loseLife();
        youLose();
    }
    
    public void mazeRunnerHit()
    {
        if (hitEnemy())
        {
            setLocation(44, 51);
            mazeRunnerLives--;
        }
    }
    
    public void loseLife()
    {
        if (hitEnemy())
        {
            mazeRunnerLives--;
        }
    }
    
    public void youLose()
    {
        if (mazeRunnerLives <= 0)
        {
            getWorld().addObject(new YouLose(), 250, 250);
        }
    }
}
