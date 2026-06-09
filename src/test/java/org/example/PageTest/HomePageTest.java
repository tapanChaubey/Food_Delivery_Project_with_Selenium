package org.example.PageTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.example.Page.HomePage;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class HomePageTest {
    @Test
    public void verifyHomePageLoaded() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://thegstrestaurant.web.app/");
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isLogoDisplayed());
        Assert.assertTrue(homePage.searchRestaurant("chicken"));
        System.out.println("->"+homePage.getPageTitle());
        // WEBSITE Title Name
        System.out.println(homePage.getPageTitle().length());
        Assert.assertEquals(homePage.getPageTitle(),"Chaubey-Food-Hub");
        Assert.assertEquals(homePage.getPageTitle().length(),16);
        Thread.sleep(2000);
        Assert.assertTrue(
                driver.getPageSource().contains("pizza")
        );
        Assert.assertTrue(driver.getPageSource().contains("chicken"));
    }
    @Test
    public  void verifyCategoriesDisplayed(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://thegstrestaurant.web.app/");
        HomePage homePage = new HomePage(driver);
        List<WebElement> categories=driver.findElements(By.xpath("//div[contains(@class,'overflow-x-auto')]/*"));
        System.out.println(categories.size());
        Assert.assertEquals(categories.size(),28);
//        for(int i=0;i<categories.size();i++){
//            System.out.println(categories.get(i).getText());
//        }
    }
    @Test
    public   void verifyProductDisplayed(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://thegstrestaurant.web.app/");
        HomePage homePage = new HomePage(driver);
        List<WebElement>product=driver.findElements(By.xpath("//div[contains(@class,'grid-cols-1')]/*"));
        System.out.println(product.size());
        for(int i=0; i<product.size(); i++){
            System.out.println("Product Name -> "+product.get(i).getText()+"Locations -> "+product.get(i).getLocation());
            String text = product.get(i).getText();
             if(text.contains("Pizza")){
               System.out.println("Pizza Found");
              }
          }
        Assert.assertEquals(product.size(),32);
    }
}
