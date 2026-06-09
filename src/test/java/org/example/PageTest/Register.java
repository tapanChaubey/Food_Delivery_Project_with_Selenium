package org.example.PageTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Register {
    @Test
     public void RegisterTest(){
          WebDriver driver = new ChromeDriver();
          driver.get("https://thegstrestaurant.web.app/signup");
          driver.findElement(By.id("username")).sendKeys("KunalKumar");
          driver.findElement(By.id("email")).sendKeys("kunal85@gmail.com");
          driver.findElement(By.id("password")).sendKeys("123");
          driver.findElement(By.xpath("/html/body/div/div[2]/div[2]")).click();
          System.out.println("->"+driver.getCurrentUrl());
          Assert.assertEquals(driver.getCurrentUrl(),"https://thegstrestaurant.web.app/signup");
    }
}
