package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.utils.WaitUtils;

public class LoginPage {

    WebDriver driver;
    WaitUtils wait;

    private By username = By.id("username");
    private By password = By.id("password");
    private By loginBtn = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void login(String user, String pass) {
        WebElement userField = wait.waitForElementVisible(driver.findElement(username));
        userField.sendKeys(user);

        WebElement passField = wait.waitForElementVisible(driver.findElement(password));
        passField.sendKeys(pass);

        WebElement loginButton = wait.waitForElementClickable(driver.findElement(loginBtn));
        loginButton.click();
    }
}
