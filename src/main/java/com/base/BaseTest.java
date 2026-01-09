package com.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    public static WebDriver driver;

    public void launchBrowser() {

        System.setProperty("webdriver.chrome.driver",
                "drivers/chromedriver.exe");

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Flipkart without login
        driver.get("https://www.flipkart.com/?exploreWithoutLogin=true");
    }
}
