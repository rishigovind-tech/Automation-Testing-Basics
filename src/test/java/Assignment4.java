import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class Assignment4 {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.xpath("//a[text()='Multiple Windows']")).click();

        driver.findElement(By.xpath("//a[text()='Click Here']")).click();

        Set<String> windows = driver.getWindowHandles();
        Iterator<String> id = windows.iterator();
        String parentId = id.next();
        String childId = id.next();
        driver.switchTo().window(childId);

        String childText = driver.findElement(By.xpath("//h3[text()='New Window']")).getText();
        System.out.println(childText);

        driver.switchTo().window(parentId);
        String parentText = driver.findElement(By.xpath("//h3[text()='Opening a new window']")).getText();
        System.out.println(parentText);

        Thread.sleep(3000);
        driver.quit();
    }
}
