package org.example.component;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class CartTest {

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
    public void verifyCardComponent() {
        // All Card Links
        List<WebElement> cards = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("a[href*='/cardfood/']")));
        Assert.assertTrue(cards.size() > 0, "No Card Found");
        System.out.println("Total Cards Found = " + cards.size());
        // First Card
        WebElement firstCard = cards.get(0);
        Assert.assertTrue(firstCard.isDisplayed());
        // Image Validation
        WebElement image = firstCard.findElement(By.tagName("img"));
        Assert.assertTrue(image.isDisplayed());
        System.out.println("Image URL = " + image.getAttribute("src"));
        // Name Validation
        WebElement name = firstCard.findElement(By.tagName("p"));
        Assert.assertTrue(name.isDisplayed());
        System.out.println("Food Name = " + name.getText());
        // Click Card
        firstCard.click();
        wait.until(ExpectedConditions.urlContains("/cardfood/"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/cardfood/"));
        System.out.println("Redirected URL = " + driver.getCurrentUrl());
    }
    @AfterMethod
    public void tearDown(){
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.quit();
    }
}