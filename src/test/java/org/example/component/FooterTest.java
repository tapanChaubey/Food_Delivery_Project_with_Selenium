package org.example.component;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class FooterTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        driver.get("https://thegstrestaurant.web.app/");
    }

    @Test
    public void verifyFooterComponents() {
        // Footer
        WebElement footer = driver.findElement(By.tagName("footer"));
        Assert.assertTrue(footer.isDisplayed());
        System.out.println("Footer Visible");
        // ABOUT THE GST
        WebElement about = driver.findElement(By.xpath("/html/body/div/footer/div[1]/div[1]/p"));

        Assert.assertTrue(about.isDisplayed());

        // THE GST RESTAURANTS
        WebElement restaurant =
                driver.findElement(By.xpath("/html/body/div/footer/div[1]/div[2]/p"));

        Assert.assertTrue(restaurant.isDisplayed());

        // LEARN MORE
        WebElement learnMore =
                driver.findElement(By.xpath("/html/body/div/footer/div[1]/div[3]/p"));

        Assert.assertTrue(learnMore.isDisplayed());
        //SOCIAL LINKS
        // Copyright
        WebElement copyright =
                driver.findElement(By.xpath("/html/body/div/footer/div[1]/div[4]/p"));

        Assert.assertTrue(copyright.isDisplayed());

        System.out.println("Copyright Text Visible");
    }

    @AfterMethod
    public void tearDown() {

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (driver != null) {
            driver.quit();
        }
    }
}