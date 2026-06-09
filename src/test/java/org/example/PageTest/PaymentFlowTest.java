package org.example.PageTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class PaymentFlowTest {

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

        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/div/div[2]/div/a[2]")))
                .click();
    }


    @Test
    public void verifyOrderToPaymentFlow() throws Exception {

        openOrderPage();

        // Address
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("input[placeholder='Enter your address']")))
                .sendKeys("Patna Bihar");

        // Location
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("input[placeholder='Enter your location']")))
                .sendKeys("Danapur");

        // Payment Method
        Select select = new Select(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("(//select)[2]"))));

        select.selectByVisibleText("UPI");

        // Place Order
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Place Order')]")))
                .click();

        // Redirect To Payment Page
        wait.until(ExpectedConditions.urlContains("/payment"));

        System.out.println("Current URL = " + driver.getCurrentUrl());

        // Payment Heading
        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(text(),'Secure Payment')]")));

        Assert.assertTrue(heading.isDisplayed());

        System.out.println("Payment Page Loaded Successfully");

        Thread.sleep(5000);

        // All Iframes
        List<WebElement> frames =
                driver.findElements(By.tagName("iframe"));

        System.out.println("Total Iframes Found = " + frames.size());

        boolean cardFilled = false;
        boolean expiryFilled = false;
        boolean cvcFilled = false;

        for (int i = 0; i < frames.size(); i++) {

            try {

                driver.switchTo().defaultContent();

                frames = driver.findElements(By.tagName("iframe"));

                driver.switchTo().frame(frames.get(i));

                System.out.println("Checking Frame : " + i);

                List<WebElement> inputs =
                        driver.findElements(By.tagName("input"));

                System.out.println("Inputs Found = " + inputs.size());

                if (inputs.size() > 0) {

                    String fieldName =
                            inputs.get(0).getAttribute("name");

                    System.out.println("Field Name = " + fieldName);

                    if (fieldName != null) {

                        if (fieldName.contains("num")) {

                            inputs.get(0).sendKeys("4242424242424242");
                            cardFilled = true;

                            System.out.println("Card Number Entered");
                        }

                         if (fieldName.contains("exp")) {

                            inputs.get(0).sendKeys("0127");
                            expiryFilled = true;

                            System.out.println("Expiry Date Entered");
                        }

                         if (fieldName.contains("cvc")) {

                            inputs.get(0).sendKeys("123");
                            cvcFilled = true;

                            System.out.println("CVC Entered");
                        }
                    }
                }

            } catch (Exception e) {

                System.out.println(
                        "Unable to access Frame " + i);
            }
        }

        driver.switchTo().defaultContent();

        System.out.println("Card Filled = " + cardFilled);
        System.out.println("Expiry Filled = " + expiryFilled);
        System.out.println("CVC Filled = " + cvcFilled);

        // Pay Button
        WebElement payButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("/html/body/div/div[2]/div/form/button")));

        Assert.assertTrue(payButton.isDisplayed());

        System.out.println("Pay Now Button Visible");

        payButton.click();

        System.out.println("Payment Submitted");

        Thread.sleep(5000);

        System.out.println("Final URL = "
                + driver.getCurrentUrl());
    }


    @AfterMethod
    public void tearDown() {

        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (driver != null) {
            driver.quit();
        }
    }
}