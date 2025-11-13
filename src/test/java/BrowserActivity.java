import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class BrowserActivity {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        driver.findElement(By.id("autosuggest")).sendKeys("ind");
        Thread.sleep(3000);
        List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
        System.out.println(options);


        for (WebElement option : options) {
            if (option.getText().equalsIgnoreCase("India")) {
                option.click();
                break;
            }
        }

//        driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).click();
//        System.out.println(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());
//
//        System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size());

//        driver.findElement(By.id("ctl00_mainContent_view_date1")).click();
//        Thread.sleep(3000);
//        driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
//
//        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
//        driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
//        System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
//
//        if (driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1")) {
//            System.out.println("its Enabled");
//            Assert.assertTrue(true);
//        } else {
//            Assert.assertTrue(false);
//        }
//
//
//        Thread.sleep(3000);
        driver.quit();


    }
}
