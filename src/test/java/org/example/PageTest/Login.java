package org.example.PageTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class Login {
    @Test
    public void loginTest(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://thegstrestaurant.web.app/login");
        driver.findElement(By.id("email")).sendKeys("tapankumar08521@gmail.com");
        driver.findElement(By.id("password")).sendKeys("123");
        driver.findElement(By.xpath("/html/body/div/div[2]/div[2]/div/form/button")).click();
        System.out.println("->"+driver.getCurrentUrl());
        Assert.assertEquals(driver.getCurrentUrl(),"https://thegstrestaurant.web.app/login");
    }
}
