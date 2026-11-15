import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Base here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Base extends Actor
{
    /**
     * Act - do whatever the Base wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public Base()
    {
        getImage().scale(getImage().getWidth() / 3 * 2, getImage().getHeight() / 3 * 2);
    }
    
    public void act()
    {
        youLose();
    }
    
    public void youLose()
    {
        Actor invader = getOneIntersectingObject(Invader.class);
        if (invader != null)
        {
            getWorld().addObject(new GameOver(), 400, 300);
            Greenfoot.stop();
        }
    }
}
