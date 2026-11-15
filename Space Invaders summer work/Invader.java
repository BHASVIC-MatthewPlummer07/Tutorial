import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Invader here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Invader extends Actor
{
    //Variables
    int speed;
    int distanceTravelled = 0;
    boolean moveRight = true;
    public Invader(int waveSpeed)
    {
        speed = waveSpeed;
        setRotation(90);
        getImage().scale(getImage().getWidth() / 3 * 2, getImage().getHeight() / 3 * 2);
    }
    
    public void act()
    {
        invaderMove();
    }
    
    public void invaderMove()
    {
        MyWorld world = (MyWorld)getWorld();
        
        if (moveRight == true)
        {
            setLocation(getX() + speed, getY());
            distanceTravelled += speed;
            if (distanceTravelled >= 270)
            {
                moveRight = false;
                setLocation(getX(), getY() + 40);
            }
        }
        else
        {
            setLocation(getX() - speed, getY());
            distanceTravelled -= speed;
            if (distanceTravelled <= 0)
            {
                moveRight = true;
                setLocation(getX(), getY() + 40);
            }
        }
    }
}
