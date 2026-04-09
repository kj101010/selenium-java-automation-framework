package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import com.qa.utils.WaitUtils;

public class GooglePage {

    WebDriver driver;
    WaitUtils wait;

    private By searchBox = By.name("q");

    public GooglePage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void search(String text) {
        wait.waitForElementVisible(driver.findElement(searchBox))
            .sendKeys(text + Keys.ENTER);
    }
}