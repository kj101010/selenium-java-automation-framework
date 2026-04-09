package com.qa.tests;

import org.testng.annotations.Test;
import com.qa.base.BaseTest;
import com.qa.pages.LoginPage;
import com.qa.utils.ConfigReader;
import org.testng.Assert;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        driver.get(ConfigReader.get("loginUrl"));
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(false);

        System.out.println("Login successful");
    }
}
