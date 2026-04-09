package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import com.qa.utils.WaitUtils;

public class AmazonPage {

    WebDriver driver;
    WaitUtils wait;

    private By searchBox = By.id("twotabsearchtextbox");

    public AmazonPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void searchProduct(String product) {
        wait.waitForElementVisible(driver.findElement(searchBox))
            .sendKeys(product + Keys.ENTER);
    }
}