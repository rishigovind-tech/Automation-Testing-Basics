import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DeleteCookies {

    static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Delete all Cookies

        driver.manage().deleteAllCookies();

        //Delete only one cookie

        driver.manage().deleteCookieNamed("name");

        //Add cookie

//        driver.manage().addCookie(name);


    }
}
