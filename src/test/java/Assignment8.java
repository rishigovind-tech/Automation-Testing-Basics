import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Assignment8 {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/AutomationPractice");

        String input = "ind";

        driver.findElement(By.id("autocomplete")).sendKeys(input);
        Thread.sleep(3000);
        List<WebElement> options = driver.findElements(By.xpath("//li[@class='ui-menu-item']/div"));

        for (int i = 0; i < options.size(); i++) {

            if (options.get(i).getText().equalsIgnoreCase("India")) {
                options.get(i).click();
                break;
            }
        }

        Thread.sleep(3000);

        driver.quit();

    }
}
