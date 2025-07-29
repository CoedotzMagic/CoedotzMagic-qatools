package com.coedotzmagic.qatools.util;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;
import com.coedotzmagic.qatools.failurehandling.FailureHandlingHelper;

/*
 * write by Coedotz
 * 22-01-2025
 */

public class GetValueHelper {
    private static WebElement element;

    /**
     * <b>getTextElement()</b>
     * used to get text on an element
     *
     * @param xpath navigation xpath to the component section
     *
     * @return text from element
     *
     * @since 1.1
     */
    public static String getTextElement(String xpath) {
        try {
            WebDriver driver = DriverHelper.GetWebDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(FailureHandlingHelper.GetTimeoutWait()));
            assert driver != null;
            element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            ElementHelper.currentElement = element;
            return element.getText();
        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
            return "";
        }
    }

    /**
     * <b>getValueElement()</b>
     * used to get the value of an element
     *
     * @param xpath navigation xpath to the component section
     * @return value from element
     *
     * @since 1.1
     */
    public static String getValueElement(String xpath) {
        try {
            WebDriver driver = DriverHelper.GetWebDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(FailureHandlingHelper.GetTimeoutWait()));
            assert driver != null;
            element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            ElementHelper.currentElement = element;
            return element.getDomProperty("value");
        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
            return "";
        }
    }

    /**
     * <b>getTitlePage()</b>
     * used to get the page title
     *
     * @return title page
     *
     * @since 1.1
     */
    public static String getTitlePage() {
        WebDriver driver = DriverHelper.GetWebDriver();
        assert driver != null;
        return driver.getTitle();
    }

    /**
     * <b>getCurrentUrlPage()</b>
     * used to get the current url page
     *
     * @return url page
     *
     * @since 1.3.2
     */
    public static String getCurrentUrlPage() {
        WebDriver driver = DriverHelper.GetWebDriver();
        assert driver != null;
        return driver.getCurrentUrl();
    }

    /**
     * <b>getValueInputField()</b>
     * used to get the value input field
     *
     * @return value inputfield
     *
     * @since 1.5.1
     */
    public static String getValueInputField(String idInputField) {
        return GetValueHelper.getValueElement("//input[contains(@id, '" + idInputField + "')]");
    }

    /**
     * <b>getValueTextArea()</b>
     * used to get the value text area
     *
     * @return value text area
     *
     * @since 1.5.1
     */
    public static String getValueTextArea(String idTextArea) {
        return GetValueHelper.getValueElement("//textarea[contains(@id, '" + idTextArea + "')]");
    }

}