package com.Utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class CommonUtils {

    public static void scrollTillEnd(WebDriver driver) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
          "window.scrollTo(0, document.body.scrollHeight)");
    }
}
