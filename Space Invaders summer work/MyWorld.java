import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    //variables
    boolean invaderMovingRight = true;
    boolean invaderShiftDownwards = false;
    ScoreBoard scoreBoard = new ScoreBoard();
    WaveNumber waveNumber = new WaveNumber();
    int waveSpeed = 1;
    
    public MyWorld()
    {    
        super(800, 600, 1); 
        prepare();
    }
    
    public void act()
    {
        nextWave();
    }
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Cannon cannon = new Cannon();
        addObject(cannon,400,550);
        SpawnWave spawnWave = new SpawnWave(3, 1);
        addObject(spawnWave, 0, 0);
        addObject(scoreBoard, 90, 35);
        addObject(waveNumber, 720, 30);
        Base base = new Base();
        addObject(base, 400, 475);
    }
    
    public ScoreBoard getScoreBoard()
    {
        return scoreBoard;
    }
    
    public WaveNumber getWaveNumber()
    {
        return waveNumber;
    }
    
    public void nextWave()
    {
        if (numberOfObjects() == 4)
        {
            waveNumber.increaseWave();
            waveSpeed++;
            if(waveNumber.getWaves() >= 5)
            {
                addObject(new SpawnWave(5, waveSpeed), 0, 0);
            }
            else if(waveNumber.getWaves() >= 3)
            {
                addObject(new SpawnWave(4, waveSpeed), 0, 0);
            }
            else
            {
                addObject(new SpawnWave(3, waveSpeed), 0, 0);
            }
        }
    }

}
