import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ScoreBoard here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ScoreBoard extends Actor
{
    /**
     * Act - do whatever the ScoreBoard wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int score = 0;
    
    public ScoreBoard()
    {
        setImage(new GreenfootImage("Score: " + score, 50, Color.BLUE, Color.WHITE));
    }    
    
    
    public void act()
    {
        setImage(new GreenfootImage("Score: " + score, 50, Color.BLUE, Color.WHITE));
    }
    
    public void addScore()
    {
        score++;
    }
}
