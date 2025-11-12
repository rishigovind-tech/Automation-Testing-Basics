import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class Assignment5 {

    static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://the-internet.herokuapp.com/");

        driver.findElement(By.xpath("//a[text()='Nested Frames']")).click();

        driver.switchTo().frame(0);

        driver.switchTo().frame(1);

        Actions a = new Actions(driver);

        String text = (driver.findElement(By.id("content"))).getText();

        System.out.println(text);


    }
}
