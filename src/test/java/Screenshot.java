import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class Screenshot {

    static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://google.com");

        //first need to cast the driver to TakeScreenShot by using method called getScreenshotAs(OutputType.FILE)

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        FileUtils.copyFile(src, new File("D://Testing//Screenshot.png"));

    }
}
