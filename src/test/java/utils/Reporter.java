package utils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Reporter {

    public static ExtentReports report;

    public static ExtentReports generateReport(String filename) {
           report = new ExtentReports();
           File reportDir=new File("./reports/");
           if(!reportDir.exists()){
               reportDir.mkdir();
           }
           File reportFile=new File(reportDir,filename+".html");

           ExtentSparkReporter spark=new ExtentSparkReporter(reportFile);
           report.attachReporter(spark);
           return report;
    }

    public static void attachScreenshot(String filename,ExtentTest test,String description) {
        try{
            test.log(Status.INFO,description, MediaEntityBuilder.createScreenCaptureFromPath(ScreenshotUtils.captureScreenshot(filename)).build());
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
