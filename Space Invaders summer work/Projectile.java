import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Projectile here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Projectile extends Actor
{
    
    int speed = 10;
    
    public void act()
    {
        move();
        Actor invader = getOneIntersectingObject(Invader.class);
        MyWorld myWorld = (MyWorld)getWorld();
        ScoreBoard scoreBoard = myWorld.getScoreBoard();
        if (getY() <=1)
        {
            getWorld().removeObject(this);
        }
        else if (invader != null)
        {
            removeTouching(Invader.class);
            scoreBoard.addScore();
            getWorld().removeObject(this);
        }
    }
    
    public void move()
    {
        setLocation(getX(), getY() - speed);
    }
    
    
        
    
}
