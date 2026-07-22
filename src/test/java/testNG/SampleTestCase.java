package testNG;


import org.testng.SkipException;
import org.testng.annotations.Test;

public class SampleTestCase
{
    @Test
    public void firstTestCase()
    {
        System.out.println("Hi,this is my first testNG testcase");
    }

    @Test(enabled = false)
    public void secondTestCase()
    {
        System.out.println("Hi,this is my second testNG testcase");
        throw new SkipException("Skipping this test");
    }

   /* @Test
    public void thirdTestCase()
    {
        System.out.println("Hi,this is my third testNG testcase");
    }

    @Test
    public void fourthTestCase()
    {
        System.out.println("Hi,this is my fourth testNG testcase");
    }

    @Test
    public void fifthTestCase()
    {
        System.out.println("Hi,this is my fifth testNG testcase");
    }

*/
}
