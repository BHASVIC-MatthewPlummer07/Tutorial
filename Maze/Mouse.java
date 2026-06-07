import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Mouse here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Mouse extends Actor
{
    /**
     * Act - do whatever the Mouse wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int collect = 0;
    int speed = 3;
    
    public Mouse()
    {
        getImage().scale(getImage().getWidth() / 3, getImage().getHeight() / 3);
    }
    
    
    public void act()
    {
        // Add your action code here.
        moveAround();
        hitFood();
        hitTeleporter();
        youWin();
        youLose();
    }
    
    public void moveAround()
    {
        if (Greenfoot.isKeyDown("right")){
            setLocation(getX() + speed, getY());
            if(hitWall() == true)
            {
                setLocation(getX() - speed, getY());
            }
        }
        
        if (Greenfoot.isKeyDown("left")){
            setLocation(getX() - speed, getY());
            if(hitWall() == true)
            {
                setLocation(getX() + speed, getY());
            }
        }
        
        if (Greenfoot.isKeyDown("up")){
            setLocation(getX(), getY() - speed);
            if(hitWall() == true)
            {
                setLocation(getX(), getY() + speed);
            }
        }
        
        if (Greenfoot.isKeyDown("down")){
            setLocation(getX(), getY() + speed);
            if(hitWall() == true)
            {
                setLocation(getX(), getY() - speed);
            }
        }
    }
    public boolean hitWall()
    {
        if (isTouching(Walls.class)){
            return true;
        }
        else
        {
            return false;
        }
    }
    
    public void hitFood()
    {
        if (getOneIntersectingObject(Cheese.class) != null)
        {
            getWorld().removeObject(getOneIntersectingObject(Cheese.class));
            speed++;
            collect++;
        }
    }
    
    public void hitTeleporter()
    {
        if(isTouching(Teleporter.class))
        {
            setLocation(292, 42);
        }
    }
    
    public boolean hitEnemy()
    {
        if(isTouching(Enemy.class) || isTouching(Enemy2.class))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    
    public void youLose()
    {
        if (hitEnemy()){
            getWorld().addObject(new YouLose(), 317, 300);
            Greenfoot.stop();
        }
    }
    
    public void youWin()
    {
        if (isTouching(WinningPlatform.class) && collect == 8)
        {
            getWorld().addObject(new YouWin(), 317, 300);
            Greenfoot.stop();
        }
    }
    
}
