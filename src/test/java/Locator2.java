import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class Locator2 {

    static void main(String[] args) throws InterruptedException {

        String name = "rishigovind";

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        Locator2 a = new Locator2();

        String password = a.getPasword(driver);


        driver.get("https://rahulshettyacademy.com/locatorspractice");
        driver.findElement(By.id("inputUsername")).sendKeys(name);
        driver.findElement(By.name("inputPassword")).sendKeys(password);
        driver.findElement(By.className("signInBtn")).click();
        Thread.sleep(3000);
        String s = driver.findElement(By.tagName("p")).getText();
        System.out.println(s);
        Assert.assertEquals(s, "You are successfully logged in.");
        String Text = driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText();
        Assert.assertEquals(Text, "Hello " + name + ",");

        driver.findElement(By.xpath("//button[text()='Log Out']")).click();


        Thread.sleep(3000);
        driver.quit();
    }

    public String getPasword(WebDriver driver) throws InterruptedException {

        driver.get("https://rahulshettyacademy.com/locatorspractice");
        driver.findElement(By.linkText("Forgot your password?")).click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();
        String pass = driver.findElement(By.cssSelector("form p")).getText();

        String[] passArray = pass.split("'");
        String password = passArray[1];
        return password;


    }
}
