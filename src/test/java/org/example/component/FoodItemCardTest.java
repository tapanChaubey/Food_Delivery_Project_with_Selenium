package org.example.component;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class FoodItemCardTest {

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
    public void verifyFoodItemCard() {
        // Wait for first food card
        WebElement foodCard = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[href*='/food/']")));
        Assert.assertTrue(foodCard.isDisplayed());
        System.out.println("Food Card Visible");
        // Verify Image
        WebElement image = foodCard.findElement(By.tagName("img"));
        Assert.assertTrue(image.isDisplayed());
        System.out.println("Image Visible");
        System.out.println("Image URL : " + image.getAttribute("src"));
        // Verify Text Elements

        List<WebElement> paragraphs = foodCard.findElements(By.tagName("p"));
        Assert.assertTrue(paragraphs.size() >= 2);
        String productNamePrice = paragraphs.get(0).getText();
        String description = paragraphs.get(1).getText();
        Assert.assertFalse(productNamePrice.isEmpty());
        Assert.assertFalse(description.isEmpty());
        System.out.println("Name & Price : " + productNamePrice);
        System.out.println("Description : " + description);
        // Click Product Card
        foodCard.click();

        // Verify Navigation
        wait.until(ExpectedConditions.urlContains("/food/"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/food/"));
        System.out.println("Navigated To Product Details Page");
        System.out.println("Current URL : " + currentUrl);

        // Product Details Image
        WebElement detailImage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("img")));
        Assert.assertTrue(detailImage.isDisplayed());
        System.out.println("Details Page Image Visible");
        // Print All Headings
        List<WebElement> headings = driver.findElements(By.xpath("//h1|//h2|//h3"));
        for (WebElement heading : headings) {
            if (!heading.getText().trim().isEmpty()){
                System.out.println("Heading : " + heading.getText());
            }
        }
        System.out.println("Food Details Page Verified Successfully");
    }

    @AfterMethod
    public void tearDown() {
        try {
            Thread.sleep(20000);
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
        if (driver != null) {
            driver.quit();
        }
    }
}