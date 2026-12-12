package stepdefinitions;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;
import pages.HomePageAction;
import io.cucumber.java.Before;
import utils.Base;
import utils.Reporter;

public class Hooks extends Base {
    public static ExtentReports report;
    public static ExtentTest test;
    public static HomePageAction action1;
    @BeforeAll 
    public static void generateReport() {
        report = Reporter.generateReport("Amazon Test Report");
    }

    @Before
    public void setup(){
        openBrowser();
    }

    @Before("@first") 
    public void test01(){
        test=report.createTest("Test 01");
        action1=new HomePageAction(driver,test);
    }

    @After 
    public void tearDown(){
        driver.quit();
    }

    @AfterAll 
    public static void flushReport(){
        report.flush();
    }




}
