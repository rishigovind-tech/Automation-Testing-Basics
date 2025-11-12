import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelfIntroduction {

    static void main(String[] args) throws InterruptedException {

//        WebDriver driver = new EdgeDriver();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        String title = driver.getTitle();
        System.out.println(title);

        Thread.sleep(3000);

        driver.quit();

    }
}
