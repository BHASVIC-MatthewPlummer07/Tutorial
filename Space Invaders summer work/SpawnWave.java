import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Wave here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SpawnWave extends Actor
{
    int rows;
    int invadersPerRow = 10;
    int spaceBetweenInvaders = 50;
    int spaceBetweenRows = 40;
    int speed;
    /**
     * Act - do whatever the Wave wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public SpawnWave(int numberOfRows, int waveSpeed)
    {
        rows = numberOfRows;
        speed = waveSpeed;
    }
    
    public void addedToWorld(World MyWorld)
    {
        for (int i = 0; i < rows; i++)
        {
            for (int j = 0; j < invadersPerRow; j++)
            {
                getWorld().addObject(new Invader(speed), 40 + (spaceBetweenInvaders * j), 100 + (spaceBetweenRows * i));
            }
        }
    }
    
    public void act()
    {
        getWorld().removeObject(this);
    }
}
