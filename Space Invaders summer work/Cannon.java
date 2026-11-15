import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Cannon here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Cannon extends Actor
{
    
    int speed = 7;
    boolean fired = false;
    
    public Cannon()
    {
        setRotation(270);
        getImage().scale(getImage().getWidth() / 2, getImage().getHeight() / 2);
    }
    
    public void act()
    {
        move();
        shoot();
    }
    
    public void move()
    {
        if (Greenfoot.isKeyDown("left"))
        {
            setLocation(getX() - speed, getY());
        }
        if (Greenfoot.isKeyDown("right"))
        {
            setLocation(getX() + speed, getY());
        }
    }
    
    public void shoot()
    {
        if (Greenfoot.isKeyDown("space") && fired == false)
        {
            getWorld().addObject(new Projectile(), getX(), getY());
            fired = true;
        }
        if (!Greenfoot.isKeyDown("space"))
        {
            fired = false;
        }
    }
}
