import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LocatorIntroduction {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));  // can also use instead of Thread.sleep in this case,because it will wait for 5 sec before fail.

        driver.get("https://rahulshettyacademy.com/locatorspractice");
        driver.findElement(By.id("inputUsername")).sendKeys("rishigovind");
        driver.findElement(By.name("inputPassword")).sendKeys("hello123");
        driver.findElement(By.className("signInBtn")).click();
//        Thread.sleep(2000);
        String error = driver.findElement(By.cssSelector("p.error")).getText();
        System.out.println(error);

        driver.findElement(By.linkText("Forgot your password?")).click();

        Thread.sleep(3000);

        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Amal");

        driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("amal@gmail.com");

        driver.findElement(By.cssSelector("input[placeholder='Email']")).clear();

        driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("johnwick@gmail.com");

        driver.findElement(By.xpath("//form/input[3]")).sendKeys("8596451230");

        driver.findElement(By.cssSelector("button.reset-pwd-btn")).click();


        String pass = driver.findElement(By.cssSelector("form p")).getText();
        System.out.println(pass);


        driver.findElement(By.cssSelector("button.go-to-login-btn")).click();

        Thread.sleep(3000);

        driver.findElement(By.cssSelector("input#inputUsername")).sendKeys("Amal");
        driver.findElement(By.cssSelector("input[name='inputPassword']")).sendKeys("rahulshettyacademy");

        driver.findElement(By.id("chkboxOne")).click();
        driver.findElement(By.id("chkboxTwo")).click();

        driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click();

        Thread.sleep(3000);
        driver.quit();

    }


}
