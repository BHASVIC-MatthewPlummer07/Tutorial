import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class WaveNumber here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class WaveNumber extends Actor
{
    /**
     * Act - do whatever the WaveNumber wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    int wave = 1;
    
    public WaveNumber()
    {
        setImage(new GreenfootImage("Wave: " + wave, 50, Color.BLUE, Color.WHITE));
    }
    
    public void act()
    {
        setImage(new GreenfootImage("Wave: " + wave, 50, Color.BLUE, Color.WHITE));
    }
    
    public void increaseWave()
    {
        wave++;
    }
    
    public int getWaves()
    {
        return wave;
    }
}
