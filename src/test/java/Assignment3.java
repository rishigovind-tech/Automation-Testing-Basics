import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class Assignment3 {
    static void main(String[] args) throws InterruptedException {

        String[] productsNames = {"iphone", "Samsung", "Nokia", "Blackberry"};


        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/loginpagePractise");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1));


        Assignment3 assignment = new Assignment3();
        assignment.loginPage(driver, wait);
        assignment.addCart(driver, productsNames);

//

    }

    public void loginPage(WebDriver driver, WebDriverWait wait) {

        driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
        driver.findElement(By.id("password")).sendKeys("learning");
        driver.findElement(By.xpath("//span[text()=' User']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
        driver.findElement(By.id("okayBtn")).click();
        WebElement dropdown = driver.findElement(By.xpath("//select[@class='form-control']"));
        Select abc = new Select(dropdown);
        abc.selectByVisibleText("Consultant");
        driver.findElement(By.id("terms")).click();
        driver.findElement(By.id("signInBtn")).click();

    }

    public void addCart(WebDriver driver, String[] productsNames) {

        List<WebElement> products = driver.findElements(By.cssSelector("h4.card-title"));
        int j = 0;

        for (int i = 0; i < products.size(); i++) {

            String[] product_name = products.get(i).getText().split(" ");
            String formattedName = product_name[0].trim();

            List productname = Arrays.asList(productsNames);

            if (productname.contains(formattedName)) {

                j++;

                driver.findElements(By.xpath("//div[@class='card-footer']/button")).get(i).click();

                if (j == productsNames.length) {
                    break;
                }

            }

        }

        driver.findElement(By.cssSelector(".nav-link.btn.btn-primary")).click();


    }
}
