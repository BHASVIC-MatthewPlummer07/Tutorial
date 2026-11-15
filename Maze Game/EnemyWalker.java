import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class EnemyWalker here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class EnemyWalker extends Enemies
{
    /**
     * Act - do whatever the EnemyWalker wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    int speed = 2;
    boolean upDown;
    public EnemyWalker(boolean upAndDown)
    {
        getImage().scale(getImage().getWidth() / 2, getImage().getHeight() / 2);
        upDown = upAndDown;
    }
    
    public void act()
    {
        moveAround();
        enemyHitWalls();
        wrapAtEdge();
        // Add your action code here.
    }
    
    public void enemyHitWalls()
    {
        if(hitWalls() || isAtEdge())
        {
            speed = -speed;
        }
    }
    
    private void moveAround()
    {
        int x = getX();
        int y = getY();
        if (upDown)
        {
          setLocation(x, y + speed);  
        }
        else
        {
            setLocation(x + speed, y);
        }
    }
}
