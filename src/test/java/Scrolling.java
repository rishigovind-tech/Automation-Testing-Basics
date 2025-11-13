import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.List;

public class Scrolling {
    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/AutomationPractice");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(3000);
        js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");

        List<WebElement> amount = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));

        int total = 0;

        for (int i = 0; i < amount.size(); i++) {

            System.out.println(Integer.parseInt(amount.get(i).getText()));
            total += Integer.parseInt(amount.get(i).getText());


        }
        System.out.println("-------------------------------------------");
        System.out.println(total);

        String text = driver.findElement(By.xpath("//div[@class='totalAmount']")).getText();
        int expectedValue = Integer.parseInt(text.split(":")[1].trim());

//        if (expectedValue == total) {
//
//            System.out.println("Expected is equal to Actal");
//
//        } else {
//
//            System.out.println("Expected is not equal to actual....Something went wrong......");
//        }
//
//
//        driver.quit();

        Assert.assertEquals(expectedValue, total);


    }
}
