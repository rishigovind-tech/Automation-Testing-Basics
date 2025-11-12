import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class Cartproject {

    static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        //Implicit Wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));


        //expected

        String[] productsNames = {"Cucumber", "Brocolli", "Beetroot", "Carrot"};


        driver.get("https://rahulshettyacademy.com/seleniumPractise/");
        Thread.sleep(3000);
        Cartproject cart = new Cartproject();
        cart.addItems(driver, productsNames);
        cart.checkOut(driver);
        cart.placeOrder(driver, wait);


        Thread.sleep(3000);
        driver.quit();


    }


    public void addItems(WebDriver driver, String[] productsNames) {

        int j = 0;
        List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));

        for (int i = 0; i < products.size(); i++) {

            //Brocolli - 1Kg

            String[] product_name = products.get(i).getText().split("-");
            String formattedName = product_name[0].trim();

            //After the above code the product name change to "Brocolli" only
            //format it to get actual vegetable name
            //convert array into arraylist for easy search

            List productsname = Arrays.asList(productsNames);


            if (productsname.contains(formattedName)) {
                j++;
                //click on add to cart
                driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();


                if (j == productsNames.length) {
                    break;
                }

            }

        }
    }


    public void checkOut(WebDriver driver) {

        driver.findElement(By.xpath("//img[@alt='Cart']")).click();
        driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
    }

    public void placeOrder(WebDriver driver, WebDriverWait wait) {

        driver.findElement(By.xpath("//input[@class='promoCode']")).sendKeys("rahulshettyacademy");
        driver.findElement(By.xpath("//div[@class='promoWrapper']/button")).click();
        //Explicit Wait


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='promoInfo']")));

        String message = driver.findElement(By.xpath("//span[@class='promoInfo']")).getText();
        System.out.println(message);
        driver.findElement(By.xpath("//button[text()='Place Order']")).click();

    }


}
