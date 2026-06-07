import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class WallWidthSmall here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class WallHeightMedium extends Walls
{
    /**
     * Act - do whatever the WallWidthSmall wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public WallHeightMedium(){
        getImage().scale(getImage().getWidth() / 2, getImage().getHeight() * 7);
    }
    
    
    public void act()
    {
        // Add your action code here.
    }
}
