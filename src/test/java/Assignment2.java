import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/angularpractice/");

        driver.findElement(By.xpath("(//input[@name='name'])[1]")).sendKeys("Rishigovind");
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("rishigovind@gmail.com");
        driver.findElement(By.id("exampleInputPassword1")).sendKeys("Rishi@123");
        driver.findElement(By.id("exampleCheck1")).click();

        driver.findElement(By.id("exampleFormControlSelect1")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//select[@id='exampleFormControlSelect1']/child::option[1]")).click();

//        WebElement dropdown = driver.findElement(By.id("exampleFormControlSelect1"));
//        Select abc = new Select(dropdown);
//        abc.selectByVisibleText("Female");
        driver.findElement(By.id("inlineRadio1")).click();
        driver.findElement(By.xpath("//input[@name='bday']")).sendKeys("16-10-2002");
        driver.findElement(By.xpath("//input[@value='Submit']")).click();
        String Success = driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText();
        System.out.println(Success);

        Thread.sleep(3000);
        driver.quit();


    }
}
