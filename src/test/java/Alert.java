import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");


        //Alerts-For Ok Button only

//        String text = "Rishi Govind";
//        driver.findElement(By.id("name")).sendKeys(text);
//        Thread.sleep(3000);
//        driver.findElement(By.id("alertbtn")).click();
//        Thread.sleep(3000);
//
//        String alertText = driver.switchTo().alert().getText();
//        System.out.println(alertText);
//        driver.switchTo().alert().accept();

        //Alerts-For Ok and Cancel Button

        String text = "Rishi Govind";
        driver.findElement(By.id("name")).sendKeys(text);
        Thread.sleep(3000);
        driver.findElement(By.id("confirmbtn")).click();
        Thread.sleep(3000);
        String alertText = driver.switchTo().alert().getText();
        System.out.println(alertText);
        driver.switchTo().alert().dismiss(); //For Cancel- dismiss()


        Thread.sleep(3000);
        driver.quit();


    }
}
