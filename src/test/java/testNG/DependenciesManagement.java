package testNG;

import org.testng.annotations.Test;

public class DependenciesManagement
{
    @Test(enabled = true)
    public void tenth()
    {
        System.out.println("Tenth passed");
    }

    @Test(dependsOnMethods = "tenth")
    public void twelth()
    {
        System.out.println("twelth passed");
    }

    @Test(dependsOnMethods = "twelth")
    public void engg_UG()
    {
        System.out.println("UG graduated");
    }
}
