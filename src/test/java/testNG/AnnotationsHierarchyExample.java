package testNG;

import org.testng.annotations.*;

public class AnnotationsHierarchyExample
{

    // ==========================================
    // 1. SUITE LEVEL (Runs once per <suite>)
    // ==========================================
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Before suite");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("AfterSuite");
    }

    // ==========================================
    // 2. TEST LEVEL (Runs once per <test> tag in XML)
    // ==========================================
    @BeforeTest
    public void beforeTest() {
        System.out.println("BeforeTest");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("AfterTest");
    }

    // ==========================================
    // 3. GROUP LEVEL (Runs based on test groups)
    // ==========================================
    @BeforeGroups("smoke")
    public void beforeGroups() {
        System.out.println("BeforeGroups");
    }

    @AfterGroups("smoke")
    public void afterGroups() {
        System.out.println("AfterGroups");
    }

    // ==========================================
    // 4. CLASS LEVEL (Runs once per class instance)
    // ==========================================
    @BeforeClass
    public void beforeClass() {
        System.out.println("BeforeClass");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("AfterClass");
    }

    // ==========================================
    // 5. METHOD LEVEL (Runs before/after EACH @Test)
    // ==========================================
    @BeforeMethod
    public void beforeMethod() {
        System.out.println("BeforeMethod");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("AfterMethod");
    }

    // ==========================================
    // ACTUAL TEST CASES
    // ==========================================
    @Test(groups = "smoke")
    public void sampleTestCase1() {
        System.out.println("   >>> Execution: Running sampleTestCase1 (Smoke Group) <<<");
    }

    @Test
    public void sampleTestCase2() {
        System.out.println("   >>> Execution: Running sampleTestCase2 (Regular Test) <<<");
    }
}

