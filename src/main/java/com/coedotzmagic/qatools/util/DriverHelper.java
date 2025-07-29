package com.coedotzmagic.qatools.util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

/*
 * write by Coedotz
 * 23-01-2025
 */

public class DriverHelper {
    private static WebDriver driver;

    /**
     * <b>SetWebDriver()</b>
     * used to set/determine the webdriver used
     *
     * @param setDriver webdriver
     *
     * @since 1.1
     */
    public static void SetWebDriver(WebDriver setDriver) {
        driver = setDriver;
    }

    /**
     * <b>GetWebDriver()</b>
     * used to get the web driver used
     *
     * @since 1.1
     */
    public static WebDriver GetWebDriver() {
        if (driver == null) {
            driver = new ChromeDriver();
        }
        return driver;
    }

    /**
     * <b>SetCallBrowserFromUs()</b>
     * Used to provide browser calling behavior from QA Tools
     *
     * @param isActive is active using another browser, if false, using browser default (chrome)
     * @param browser desired browser
     *
     * @since 1.1
     */
    public static void UseCallBrowserFromUs(boolean isActive, String browser) {
        WebDriver driverFromUS = null;
        if(isActive) {
            assert browser != null;
            if (!browser.equalsIgnoreCase("")) {
                driverFromUS = switch (browser.toUpperCase()) {
                    case "CHROME" -> new ChromeDriver();
                    case "FIREFOX" -> new FirefoxDriver();
                    case "EDGE" -> new EdgeDriver();
                    case "IE" -> new InternetExplorerDriver();
                    case "SAFARI" -> new SafariDriver();
                    default -> driverFromUS;
                };
            } else {
                driverFromUS = new ChromeDriver();
            }
            driver = driverFromUS;
        }
    }

}