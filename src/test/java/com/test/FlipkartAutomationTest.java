package com.test;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.base.BaseTest;
import com.Utils.CommonUtils;

public class FlipkartAutomationTest extends BaseTest {

    public static void main(String[] args) throws InterruptedException {

        FlipkartAutomationTest test = new FlipkartAutomationTest();

        //  Launch browser
        test.launchBrowser();

        // Close login popup if present
        try {
            Thread.sleep(3000);
            driver.findElement(By.xpath("//button[text()='✕']")).click();
        } catch (Exception e) {
            System.out.println("Login popup not present");
        }

        // Open mobiles search page
        driver.get("https://www.flipkart.com/search?q=mobiles");
        Thread.sleep(3000);

        // Scroll Page 1 until pagination visible
        while (true) {
            scrollTopToBottom();  // Scroll top → down

            try {
                WebElement pagination1 = driver.findElement(By.xpath("//a[contains(text(),'1')]"));
                if (pagination1.isDisplayed()) {
                    System.out.println("Pagination visible on Page 1");
                    break;
                }
            } catch (Exception e) {
                // Keep scrolling
            }
        }

        // Verify Page 1 is default selected
        WebElement activePage = driver.findElement(By.xpath("//span[contains(text(),'1')]"));
        if (activePage.isDisplayed()) {
            System.out.println("Page 1 is default selected");
        }

        // Samsung cross verification flag
        boolean samsungFound = false;

        //  Page 1 → print mobiles
        List<WebElement> names = driver.findElements(By.xpath("//div[contains(@class,'_4rR01T')]")); // Name
        List<WebElement> prices = driver.findElements(By.xpath("//div[contains(@class,'_30jeq3')]")); // Price


        // Page 2 → scroll + click → print
        WebElement page2 = driver.findElement(By.xpath("//a[contains(text(),'2')]"));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", page2);
        Thread.sleep(1000);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", page2); // JS click
        Thread.sleep(3000);
        scrollTopToBottom();
        samsungFound = printMobiles("PAGE 2", samsungFound);

        // Page 3 → scroll + click → print
        WebElement page3 = driver.findElement(By.xpath("//a[contains(text(),'3')]"));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", page3);
        Thread.sleep(1000);
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", page3); // JS click
        Thread.sleep(3000);
        scrollTopToBottom();
        samsungFound = printMobiles("PAGE 3", samsungFound);

        // Final verification for Samsung
        if (samsungFound) {
            System.out.println("Samsung found on at least one page");
        } else {
            System.out.println("Samsung not found");
        }

        //Close browser
        driver.quit();
    }

    // Method to print mobiles on any page
    public static boolean printMobiles(String pageName, boolean samsungFound) {
        System.out.println("----- " + pageName + " DATA -----");

        List<WebElement> names = driver.findElements(By.xpath("//a[contains(@class,'_1fQZEK')]"));
        List<WebElement> prices = driver.findElements(By.xpath("//div[contains(@class,'_30jeq3')]"));

        int count = Math.min(names.size(), prices.size());
        for (int i = 0; i < count; i++) {
            String name = names.get(i).getText();
            String price = prices.get(i).getText();
            System.out.println(name + " : " + price);

            // Samsung verification
            if (name.toLowerCase().contains("samsung")) {
                samsungFound = true;
            }
        }
        return samsungFound;
    }

    // Scroll top → down slowly
    public static void scrollTopToBottom() throws InterruptedException {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.scrollTo(0,0)");
        Thread.sleep(1000);

        for (int i = 0; i < 5; i++) {
            ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("window.scrollBy(0, document.body.scrollHeight/5)");
            Thread.sleep(1000);
        }
    }
}
