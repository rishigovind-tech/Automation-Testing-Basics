import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class CountLink {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/AutomationPractice");
//1-Total number of link in  a webpage
        System.out.println(driver.findElements(By.tagName("a")).size());
//2-Total number of link in footer
        WebElement footerDriver = driver.findElement(By.id("gf-BIG")); // Limiting Web Driver
        System.out.println(footerDriver.findElements(By.tagName("a")).size());
//3-Total number of link in column1 of fotter
        WebElement insideFooterDriver = footerDriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
        System.out.println(insideFooterDriver.findElements(By.tagName("a")).size());
//4-click on each link in the column and check if the pages are opening

        for (int i = 1; i < insideFooterDriver.findElements(By.tagName("a")).size(); i++) {

            String click = Keys.chord(Keys.CONTROL, Keys.ENTER);

            insideFooterDriver.findElements(By.tagName("a")).get(i).sendKeys(click);

            Thread.sleep(5000);
        }

        Set<String> abc = driver.getWindowHandles();
        Iterator<String> id = abc.iterator();

        while (id.hasNext()) {

            driver.switchTo().window(id.next());
            System.out.println(driver.getTitle());

        }


    }
}
