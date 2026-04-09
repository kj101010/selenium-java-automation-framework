package com.qa.tests;

import org.testng.annotations.Test;

import com.qa.base.BaseTest;
import com.qa.pages.AmazonPage;
import com.qa.utils.ConfigReader;

public class AmazonTest extends BaseTest {

    @Test
    public void searchProductTest() {

        driver.get(ConfigReader.get("amazonUrl"));

        AmazonPage amazon = new AmazonPage(driver);
        amazon.searchProduct("iPhone");

        System.out.println("Amazon search executed");
    }
}