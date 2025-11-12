import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.List;

public class Calendar {

    static void main(String[] args) throws InterruptedException {

        String month = "6";
        String date = "16";
        String year = "2026";
        String[] expectedList = {month, date, year};


        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

        driver.findElement(By.cssSelector(".react-date-picker__inputGroup")).click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
        driver.findElement(By.cssSelector(".react-calendar__navigation__label")).click();
        driver.findElement(By.xpath("//button[text()='" + year + "']")).click();
        driver.findElements(By.cssSelector(".react-calendar__year-view__months__month")).get(Integer.parseInt(month) - 1).click();
        driver.findElement(By.xpath("//abbr[text()='" + date + "']")).click();

        List<WebElement> actualDate = driver.findElements(By.cssSelector(".react-date-picker__inputGroup__input"));

        for (int i = 0; i < actualDate.size(); i++) {
            System.out.println(actualDate.get(i).getAttribute("value"));
            Assert.assertEquals(actualDate.get(i).getAttribute("value"), expectedList[i]);
        }


        Thread.sleep(3000);
        driver.quit();

    }
}
