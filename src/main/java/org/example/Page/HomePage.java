package org.example.Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By logo = By.tagName("img");
    By searchBox = By.xpath("/html/body/div/section/div/input");
    public boolean isLogoDisplayed() {
        return driver.findElement(logo).isDisplayed();
    }

    public boolean searchRestaurant(String restaurantName) {
        driver.findElement(searchBox).sendKeys(restaurantName);

        String enteredText = driver.findElement(searchBox).getAttribute("value");
        System.out.println("->> "+enteredText);
        return enteredText.equalsIgnoreCase(restaurantName);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

}
