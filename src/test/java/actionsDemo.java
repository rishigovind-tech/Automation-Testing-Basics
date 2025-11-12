import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionsDemo {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.ebay.com/");
        Actions a = new Actions(driver);

        WebElement move = driver.findElement(By.cssSelector(".gh-my-ebay__link.gh-rvi-menu"));
        WebElement searchBar = driver.findElement(By.cssSelector(".gh-search-input.gh-tb.ui-autocomplete-input"));

        a.moveToElement(searchBar).click().keyDown(Keys.SHIFT).sendKeys("iphone").doubleClick().build().perform();

        //Moves to specific element
        a.moveToElement(move).contextClick().build().perform();

//        driver.findElement(By.id("gh-search-btn")).click();


        Thread.sleep(3000);
        driver.quit();
    }
}
