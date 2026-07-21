package testNG;

import org.testng.annotations.Test;

public class SkipaTestCase
{
    @Test(priority = 0)
    public void car_start()
    {
        System.out.println("Start the car");
    }

    @Test(priority = 1)
    public void firstgear()
    {
        System.out.println("Put first gear");
    }

    @Test(priority = 2)
    public void putgear2()
    {
        System.out.println("Put 2nd gear");
    }

    @Test(priority = 3)
    public  void gear3()
    {
        System.out.println("Put 3rd gear");
    }

    @Test(priority = 4)
    public void gear4()
    {
        System.out.println("Put 4th gear");
    }

    @Test(priority = 5,enabled = false)
    public void turnMusic()
    {
        System.out.println("Turn the music on");
    }
}
