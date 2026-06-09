package org.example.PageTest;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class AddCartTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    public void login() {
        driver.get("https://thegstrestaurant.web.app/login");
        driver.findElement(By.id("email"))
                .sendKeys("tapankumar08521@gmail.com");
        driver.findElement(By.id("password"))
                .sendKeys("123");
        driver.findElement(
                        By.xpath("/html/body/div/div[2]/div[2]/div/form/button"))
                .click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".grid.grid-cols-1")));
    }
    public void addProductToCart() {
        WebElement firstProduct = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/div/div[3]/div/a[1]")));

        firstProduct.click();
        wait.until(ExpectedConditions.urlContains("/food/"));
        WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(@href,'/addcard/')]")));
        addToCartBtn.click();
        wait.until(ExpectedConditions.urlContains("/addcard"));
    }
    @Test(priority = 1)
    public void verifyShoppingCartPageLoaded() {

        login();
        addProductToCart();
        Assertions.assertTrue(
                driver.getCurrentUrl().contains("/addcard"));
        System.out.println("Cart Page Loaded Successfully");
    }
    @Test(priority = 2)
    public void verifyCartTitleDisplayed() {
        login();
        addProductToCart();
        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h1[contains(text(),'Shopping Cart')]")));
        Assertions.assertEquals(
                "Your Shopping Cart",
                title.getText());
        System.out.println("Cart Title Verified");
    }

    @Test(priority = 3)
    public void verifyProductAddedToCart() {
        login();
        addProductToCart();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        // Wait until either product appears or page finishes loading
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.tagName("body")));
        // Wait a little for React state update
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        List<WebElement> cartItems = driver.findElements(
                By.xpath("//h2[contains(@class,'font-semibold')]"));
        System.out.println("Total Cart Items = " + cartItems.size());
        // Print all product names
        for (WebElement item : cartItems) {
            System.out.println("Product : " + item.getText());
        }
        // Check if empty cart message is shown
        List<WebElement> emptyCart = driver.findElements(
                By.xpath("//*[contains(text(),'Your cart is empty')]"));
        if (!emptyCart.isEmpty()) {
            Assertions.fail("Cart is empty. Product was not added.");
        }
        Assertions.assertTrue(
                cartItems.size() > 0,
                "No products found in cart."
        );
    }
    @Test(priority = 4)
    public void verifyProductNameDisplayed() {
        login();
        addProductToCart();
        WebElement productName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("h2")));
        Assertions.assertTrue(productName.isDisplayed());
        System.out.println("Product Name = " + productName.getText());
    }
    @Test(priority = 5)
    public void verifyProductImageDisplayed() {
        login();
        addProductToCart();
        WebElement image = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("img")));
        Assertions.assertTrue(image.isDisplayed());
        System.out.println("Product Image Displayed");
    }

    @Test(priority = 6)
    public void verifyRemoveButtonDisplayed() {
        login();
        addProductToCart();
        WebElement removeBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//button[contains(text(),'Remove')]")));
        Assertions.assertTrue(removeBtn.isDisplayed());
        System.out.println("Remove Button Displayed");
    }

    @Test(priority = 7)
    public void verifyOrderNowButtonDisplayed() {

        login();
        addProductToCart();

        WebElement orderBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[contains(text(),'Order Now')]")));

        Assertions.assertTrue(orderBtn.isDisplayed());

        System.out.println("Order Now Button Displayed");
    }

    @Test(priority = 8)
    public void verifyOrderNowNavigation() {
        login();
        addProductToCart();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        try {
            // Wait for Order Now button
            WebElement orderBtn = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//a[contains(@href,'/addOrder/')]")
                    ));

            System.out.println("Order Button Found");

            orderBtn.click();

            wait.until(
                    ExpectedConditions.urlContains("/addOrder/")
            );

            System.out.println("Current URL = "
                    + driver.getCurrentUrl());

            Assertions.assertTrue(
                    driver.getCurrentUrl().contains("/addOrder/")
            );

        } catch (Exception e) {
            System.out.println("Order Button Not Found");
            List<WebElement> emptyCart = driver.findElements(
                    By.xpath("//*[contains(text(),'Your cart is empty')]")
            );
            if (!emptyCart.isEmpty()) {
                Assertions.fail(
                        "Cart is empty. Product not added successfully."
                );
            }
            throw e;
        }
    }
    @Test(priority = 9)
    public void verifyRemoveProductFromCart() {
        login();
        addProductToCart();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement removeBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Remove')]")));
        removeBtn.click();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Your cart is empty')]")),
                ExpectedConditions.invisibilityOf(removeBtn)
        ));
        List<WebElement> emptyCart =
                driver.findElements(
                        By.xpath("//*[contains(text(),'Your cart is empty')]"));
        Assertions.assertFalse(
                emptyCart.isEmpty(),
                "Cart empty message not displayed."
        );
        System.out.println("Product Removed Successfully");
    }
    @Test(priority = 10)
    public void verifyDuplicateProductNotAdded() {
        login();
        addProductToCart();
        int firstCount =
                driver.findElements(By.cssSelector(".max-w-4xl")).size();
        driver.navigate().back();
        WebElement addToCartBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(@href,'/addcard/')]")));
        addToCartBtn.click();
        wait.until(ExpectedConditions.urlContains("/addcard"));
        int secondCount = driver.findElements(By.cssSelector(".max-w-4xl")).size();
        Assertions.assertEquals(firstCount, secondCount);

        System.out.println("Duplicate Product Not Added");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}