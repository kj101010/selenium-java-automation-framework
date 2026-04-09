package com.qa.tests;

import org.testng.annotations.Test;

import com.qa.base.BaseTest;
import com.qa.pages.GooglePage;
import com.qa.utils.ConfigReader;

public class GoogleTest extends BaseTest {

    @Test
    public void searchTest() {

        driver.get(ConfigReader.get("googleUrl"));

        GooglePage google = new GooglePage(driver);
        google.search("Selenium interview questions");

        System.out.println("Google search executed");
    }
}