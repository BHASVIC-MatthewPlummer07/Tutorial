import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Background here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Background extends World
{

    /**
     * Constructor for objects of class Background.
     * 
     */
    public Background()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1500, 600, 1); 
        prepare();
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        Ground ground = new Ground();
        addObject(ground,91,366);
        Ground ground2 = new Ground();
        addObject(ground2,311,270);
        Ground ground3 = new Ground();
        addObject(ground3,510,158);
        Ground ground4 = new Ground();
        addObject(ground4,188,108);
        Ground ground5 = new Ground();
        addObject(ground5,1000,108);
        Player player = new Player();
        addObject(player,172,440);
        Leaf leaf = new Leaf();
        addObject(leaf,654,102);
        Leaf leaf2 = new Leaf();
        addObject(leaf2,459,46);
        Leaf leaf3 = new Leaf();
        addObject(leaf3,413,153);
        Leaf leaf4 = new Leaf();
        addObject(leaf4,298,52);
        Leaf leaf5 = new Leaf();
        addObject(leaf5,141,110);
        Leaf leaf6 = new Leaf();
        addObject(leaf6,63,214);
        Tree tree = new Tree();
        addObject(tree,564,550);
        Tree tree2 = new Tree();
        addObject(tree2,477,500);
        Tree tree3 = new Tree();
        addObject(tree3,311,513);
        Tree tree4 = new Tree();
        addObject(tree4,253,558);
        Tree tree5 = new Tree();
        addObject(tree5,616,444);
        Tree tree6 = new Tree();
        addObject(tree6,664,395);
        Tree tree7 = new Tree();
        addObject(tree7,712,501);
        Tree tree8 = new Tree();
        addObject(tree8,522,379);
        Tree tree9 = new Tree();
        addObject(tree9,413,431);
        Tree tree10 = new Tree();
        addObject(tree10,282,353);
        Tree tree11 = new Tree();
        addObject(tree11,162,335);
        Tree tree12 = new Tree();
        addObject(tree12,340,263);
        Tree tree13 = new Tree();
        addObject(tree13,487,281);
        Tree tree14 = new Tree();
        addObject(tree14,594,259);
        Tree tree15 = new Tree();
        addObject(tree15,680,259);
        Tree tree16 = new Tree();
        addObject(tree16,685,308);
        Tree tree17 = new Tree();
        addObject(tree17,612,301);
        Tree tree18 = new Tree();
        addObject(tree18,180,331);
        Tree tree19 = new Tree();
        addObject(tree19,169,381);
        Tree tree20 = new Tree();
        addObject(tree20,76,401);
        Tree tree21 = new Tree();
        addObject(tree21,60,506);
        Tree tree22 = new Tree();
        addObject(tree22,134,552);
        Tree tree23 = new Tree();
        addObject(tree23,193,536);
        Tree tree24 = new Tree();
        addObject(tree24,324,444);
        Tree tree25 = new Tree();
        addObject(tree25,244,396);
        Tree tree26 = new Tree();
        addObject(tree26,138,317);
        Tree tree27 = new Tree();
        addObject(tree27,69,326);
        Tree tree28 = new Tree();
        addObject(tree28,196,258);
        Tree tree29 = new Tree();
        addObject(tree29,452,244);
        tree2.setLocation(489,513);
        Tree tree30 = new Tree();
        addObject(tree30,489,513);
        Tree tree31 = new Tree();
        addObject(tree31,375,558);
        Tree tree32 = new Tree();
        addObject(tree32,574,437);
        Tree tree33 = new Tree();
        addObject(tree33,522,452);
        Tree tree34 = new Tree();
        addObject(tree34,723,566);
        Tree tree35 = new Tree();
        addObject(tree35,754,466);
        Tree tree36 = new Tree();
        addObject(tree36,630,563);
        Tree tree37 = new Tree();
        addObject(tree37,796,323);
        Tree tree38 = new Tree();
        addObject(tree38,756,283);
        Tree tree39 = new Tree();
        addObject(tree39,790,480);
        Tree tree40 = new Tree();
        addObject(tree40,783,553);
        Tree tree41 = new Tree();
        addObject(tree41,739,374);
        Tree tree42 = new Tree();
        addObject(tree42,15,354);
        Tree tree43 = new Tree();
        addObject(tree43,11,277);
        Tree tree44 = new Tree();
        addObject(tree44,1,547);
        Tree tree45 = new Tree();
        addObject(tree45,51,570);
        Tree tree46 = new Tree();
        addObject(tree46,791,381);
        Tree tree47 = new Tree();
        addObject(tree47,798,417);
        player.setLocation(211,361);
        ground.setLocation(228,448);
        player.setLocation(221,422);
        player.setLocation(218,411);
        player.setLocation(220,419);
        player.setLocation(220,417);
        ground2.setLocation(465,347);
        ground4.setLocation(266,238);
        ground.setLocation(230,503);
        ground.setLocation(228,503);
        player.setLocation(231,449);
        player.setLocation(226,472);
        ground2.setLocation(489,407);
        ground4.setLocation(243,295);
        ground3.setLocation(800,500);
        ground5.setLocation(954,287);
        ground5.setLocation(878,169);
        ground5.setLocation(989,384);
        ground3.setLocation(802,510);
        ground3.setLocation(718,516);
        Ground ground6 = new Ground();
        addObject(ground6,1098,289);
        ground6.setLocation(1300,280);
        Ground ground7 = new Ground();
        addObject(ground7,1421,512);
        Ground ground8 = new Ground();
        addObject(ground8,1133,526);
        Ground ground9 = new Ground();
        addObject(ground9,1062,262);
        Ground ground10 = new Ground();
        addObject(ground10,1447,183);
        Ground ground11 = new Ground();
        addObject(ground11,736,296);
        Tree tree48 = new Tree();
        addObject(tree48,905,303);
        Tree tree49 = new Tree();
        addObject(tree49,878,337);
        Tree tree50 = new Tree();
        addObject(tree50,881,407);
        Tree tree51 = new Tree();
        addObject(tree51,860,493);
        Tree tree52 = new Tree();
        addObject(tree52,883,550);
        Tree tree53 = new Tree();
        addObject(tree53,936,538);
        Tree tree54 = new Tree();
        addObject(tree54,975,484);
        Tree tree55 = new Tree();
        addObject(tree55,1000,566);
        Tree tree56 = new Tree();
        addObject(tree56,1150,546);
        Tree tree57 = new Tree();
        addObject(tree57,1182,493);
        Tree tree58 = new Tree();
        addObject(tree58,1104,468);
        Tree tree59 = new Tree();
        addObject(tree59,1058,482);
        Tree tree60 = new Tree();
        addObject(tree60,991,418);
        Tree tree61 = new Tree();
        addObject(tree61,1084,347);
        Tree tree62 = new Tree();
        addObject(tree62,996,326);
        Tree tree63 = new Tree();
        addObject(tree63,921,221);
        Tree tree64 = new Tree();
        addObject(tree64,1060,241);
        Tree tree65 = new Tree();
        addObject(tree65,1091,289);
        Tree tree66 = new Tree();
        addObject(tree66,1191,424);
        Tree tree67 = new Tree();
        addObject(tree67,1238,573);
        Tree tree68 = new Tree();
        addObject(tree68,1318,560);
        Tree tree69 = new Tree();
        addObject(tree69,1232,518);
        Tree tree70 = new Tree();
        addObject(tree70,1298,458);
        Tree tree71 = new Tree();
        addObject(tree71,1220,404);
        Tree tree72 = new Tree();
        addObject(tree72,1160,360);
        Tree tree73 = new Tree();
        addObject(tree73,1260,307);
        ground6.setLocation(1314,273);
        Tree tree74 = new Tree();
        addObject(tree74,1314,273);
        Tree tree75 = new Tree();
        addObject(tree75,1340,324);
        Tree tree76 = new Tree();
        addObject(tree76,1387,440);
        Tree tree77 = new Tree();
        addObject(tree77,1398,496);
        Tree tree78 = new Tree();
        addObject(tree78,1408,538);
        Tree tree79 = new Tree();
        addObject(tree79,1446,538);
        Tree tree80 = new Tree();
        addObject(tree80,1474,464);
        Tree tree81 = new Tree();
        addObject(tree81,1456,314);
        Tree tree82 = new Tree();
        addObject(tree82,1427,376);
        Tree tree83 = new Tree();
        addObject(tree83,1416,294);
        Tree tree84 = new Tree();
        addObject(tree84,1486,272);
        Tree tree85 = new Tree();
        addObject(tree85,1490,302);
        Tree tree86 = new Tree();
        addObject(tree86,1492,566);
        Tree tree87 = new Tree();
        addObject(tree87,1374,564);
        Tree tree88 = new Tree();
        addObject(tree88,1350,380);
        Tree tree89 = new Tree();
        addObject(tree89,1275,376);
        Tree tree90 = new Tree();
        addObject(tree90,1167,284);
        Tree tree91 = new Tree();
        addObject(tree91,1103,550);
    }
}
