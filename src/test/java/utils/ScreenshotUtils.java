package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtils extends Base {
    public static String captureScreenshot(String filename) {
        try {
            TakesScreenshot ts=(TakesScreenshot) driver;
            File srcFileName=ts.getScreenshotAs(OutputType.FILE);
            String timeStamp=new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            File screenshotDir=new File("./screenshots");
            if(!screenshotDir.exists()){
                screenshotDir.mkdir();
            }
            File destFile=new File(screenshotDir,filename+"_"+timeStamp+".png");
            FileHandler.copy(srcFileName, destFile);
            return destFile.getAbsolutePath();
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
            return null;
        }
       
    }

}
