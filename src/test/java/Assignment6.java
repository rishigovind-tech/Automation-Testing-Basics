import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Assignment6 {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();


        driver.get("https://rahulshettyacademy.com/AutomationPractice");

        driver.findElement(By.id("checkBoxOption2")).click();
        String label = driver.findElement(By.xpath("//label[@for='benz']")).getText();
        System.out.println(label);
        WebElement dropDown = driver.findElement(By.id("dropdown-class-example"));
        Select option = new Select(dropDown);
        option.selectByVisibleText(label);

        driver.findElement(By.xpath("//input[@name='enter-name']")).sendKeys(label);

        driver.findElement(By.id("alertbtn")).click();

        String text = driver.switchTo().alert().getText();
        Assert.assertTrue(text.contains(label));

        Thread.sleep(3000);

        driver.switchTo().alert().accept();
    }
}
