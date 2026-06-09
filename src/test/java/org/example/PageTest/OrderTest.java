package org.example.PageTest;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class OrderTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    public void openOrderPage() {
        driver.get("https://thegstrestaurant.web.app/");
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/div/div[3]/div/a[1]")))
                .click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div/div[2]/div/a[2]")))
                .click();
    }

    @Test(priority = 1)
    public void verifyOrderPageLoaded() {
        openOrderPage();
        WebElement dropdown =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("select")));
        Assert.assertTrue(dropdown.isDisplayed());
    }
    @Test(priority = 2)
    public void verifyProductDropdownDisplayed() {
        openOrderPage();
        WebElement dropdown =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("select")));
        Assert.assertTrue(dropdown.isDisplayed());
    }
    @Test(priority = 3)
    public void verifyProductSelection() {
        openOrderPage();
        WebElement dropdown =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("select")));
        Select select = new Select(dropdown);
        select.selectByIndex(1);
        WebElement image =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("img")));
        Assert.assertTrue(image.isDisplayed());
    }
    @Test(priority = 4)
    public void verifyProductNameDisplayed() {
        openOrderPage();
        WebElement productName =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.tagName("h2")));
        Assert.assertTrue(productName.isDisplayed());
        System.out.println(productName.getText());
    }
    @Test(priority = 5)
    public void verifyIncreaseQuantity() {
        openOrderPage();
        WebElement plusBtn =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='+']")));
        plusBtn.click();
        WebElement quantity =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(@class,'text-xl')]")));
        Assert.assertEquals(quantity.getText(), "2");
    }
    @Test(priority = 6)
    public void verifyDecreaseQuantity() {
        openOrderPage();
        WebElement plusBtn =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='+']")));
        plusBtn.click();
        WebElement minusBtn =
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[text()='-']")));
        minusBtn.click();
        WebElement quantity =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(@class,'text-xl')]")));
        Assert.assertEquals(quantity.getText(), "1");
    }
    @Test(priority = 7)
    public void verifyAddressField() {
        openOrderPage();
        WebElement address =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@placeholder='Enter your address']")));
        address.sendKeys("Patna Bihar");
        Assert.assertEquals(address.getAttribute("value"),
                "Patna Bihar");
    }
    @Test(priority = 8)
    public void verifyLocationField() {
        openOrderPage();
        WebElement location =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@placeholder='Enter your location']")));
        location.sendKeys("Danapur");
        Assert.assertEquals(location.getAttribute("value"),
                "Danapur");
    }
    @Test(priority = 9)
    public void verifyPaymentMethodSelection() {
        openOrderPage();
        WebElement paymentDropdown =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//select)[2]")));
        Select select = new Select(paymentDropdown);
        select.selectByVisibleText("UPI");
        Assert.assertEquals(
                select.getFirstSelectedOption().getText(),
                "UPI");
    }
    @Test(priority = 10)
    public void verifyPlaceOrderButtonDisplayed() {
        openOrderPage();
        WebElement placeOrderBtn =
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//button[contains(text(),'Place Order')]")));
        Assert.assertTrue(placeOrderBtn.isDisplayed());
    }
    @Test(priority = 11)
    public void verifyOrderFormFillupAndProceedToPayment() {
        openOrderPage();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        // Wait for product details
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.tagName("h2")));
        // Address
        WebElement address = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("input[placeholder='Enter your address']")));
        address.sendKeys("Patna Bihar");
        // Location
        WebElement location = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("input[placeholder='Enter your location']")));
        location.sendKeys("Danapur");
        // Payment Method
        WebElement paymentDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//select)[2]")));
        Select select = new Select(paymentDropdown);
        select.selectByVisibleText("UPI");
        // Click Place Order
        WebElement placeOrderBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Place Order')]")));
        placeOrderBtn.click();
        // Wait for redirect to payment page
        wait.until(ExpectedConditions.urlContains("/payment"));
        System.out.println("Current URL : " + driver.getCurrentUrl());
        Assert.assertTrue(
                driver.getCurrentUrl().contains("/payment"),
                "User was not redirected to Payment Page"
        );
        System.out.println("Successfully Proceeded To Payment Page");
    }
    @AfterMethod
    public void tearDown() {

        try {
            Thread.sleep(20000); // 20 sec
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (driver != null) {
            driver.quit();
        }
    }
}