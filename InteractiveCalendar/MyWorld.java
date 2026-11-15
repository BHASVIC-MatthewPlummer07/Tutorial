import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(700, 600, 1); 
        drawCalendar();
    }
    public void drawCalendar()
    {
        //Draw rows and columns
        GreenfootImage column = new GreenfootImage(2, 600);
        GreenfootImage row = new GreenfootImage(700, 2);
        column.setColor(Color.BLACK);
        row.setColor(Color.BLACK);
        column.fillRect(0, 0, 1, 599);
        row.fillRect(0, 0, 699, 1);        
        for(int i = 0; i < 6; i++)
        {
           getBackground().drawImage(column, i * 100 + 100, 100);
        }
        for(int i = 0; i < 5; i++)
        {
           getBackground().drawImage(row, 100, i * 100 + 100); 
        }
        
    }
}
