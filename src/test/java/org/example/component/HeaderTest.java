package org.example.component;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class HeaderTest {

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
    public void verifyHeaderComponents() throws Exception {

        // Logo
        WebElement logo = driver.findElement(
                By.cssSelector("img[alt='Logo']"));

        Assert.assertTrue(logo.isDisplayed());

        System.out.println("Logo Visible");

        // Home Link
        WebElement home = driver.findElement(
                By.xpath("//a[text()='Home']"));

        Assert.assertTrue(home.isDisplayed());

        home.click();

        Assert.assertTrue(driver.getCurrentUrl().contains(".web.app"));

        System.out.println("Home Link Verified");

        // Contact Us
        WebElement contact = driver.findElement(
                By.xpath("//a[text()='Contact Us']"));

        Assert.assertTrue(contact.isDisplayed());

        contact.click();

        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("/contact"));

        System.out.println("Contact Link Verified");

        driver.navigate().back();

        // Cart Icon
        WebElement cart = driver.findElement(
                By.xpath("//a[@href='/addcard']"));

        Assert.assertTrue(cart.isDisplayed());

        cart.click();

        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("/addcard"));

        System.out.println("Cart Link Verified");

        driver.navigate().back();

        // Signup Link
        WebElement signup = driver.findElement(
                By.xpath("//a[text()='Sign up']"));

        Assert.assertTrue(signup.isDisplayed());

        signup.click();

        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("/signup"));

        System.out.println("Signup Link Verified");

        driver.navigate().back();

        // Login Link
        WebElement login = driver.findElement(
                By.xpath("//a[text()='Login']"));

        Assert.assertTrue(login.isDisplayed());

        login.click();

        Thread.sleep(2000);

        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));

        System.out.println("Login Link Verified");

        driver.navigate().back();
        home.click();

        System.out.println("All Header Components Verified Successfully");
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