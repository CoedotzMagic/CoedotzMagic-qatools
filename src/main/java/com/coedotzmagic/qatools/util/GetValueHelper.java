package com.coedotzmagic.qatools.util;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;

/*
 * write by Coedotz
 * 22-01-2025
 */

public class GetValueHelper {

    /**
     * <b>getTextElement()</b>
     * used to get text on an element
     *
     * @param xpath navigation xpath to the component section
     *
     * @return text from element
     *
     * @since 1.1
     * @deprecated
     */
    public static String getTextElement(String xpath) {
        try {
            WebElement elText = DriverHelper.GetDriverWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            ElementHelper.currentElement = elText;
            return elText.getText();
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
     * @deprecated
     */
    public static String getValueElement(String xpath) {
        try {
            WebElement elValue = DriverHelper.GetDriverWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
            ElementHelper.currentElement = elValue;
            return elValue.getDomProperty("value");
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
        return DriverHelper.GetWebDriver().getTitle();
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
        return DriverHelper.GetWebDriver().getCurrentUrl();
    }

    /**
     * <b>getValueInputField()</b>
     * used to get the value input field
     *
     * @param idInputField id input field in inspect element
     *
     * @return value input field
     * @since 1.5.1
     */
    public static String getValueInputField(String idInputField) {
        return getValueElement(List.of(By.xpath("//input[contains(@id, '" + idInputField + "')]")));
    }

    /**
     * <b>getValueTextArea()</b>
     * used to get the value text area
     *
     * @param idTextArea id text area in inspect element
     * @return value text area
     * @since 1.5.1
     */
    public static String getValueTextArea(String idTextArea) {
        return getValueElement(List.of(By.xpath("//textarea[contains(@id, '" + idTextArea + "')]")));
    }

    /**
     * <b>getValueElement()</b>
     * used to get value text from element
     *
     * @param locators navigation xpath to the component section
     * @return value text from element in string
     *
     * @since 2.0
     */
    public static String getValueElement(List<By> locators) {
        return ElementHelper.getValueElement(locators);
    }

    /**
     * <b>getTextElement()</b>
     * used to get value text from element
     *
     * @param locators navigation xpath to the component section
     * @return value text from element in string
     *
     * @since 2.0
     */
    public static String getTextElement(List<By> locators) {
        return ElementHelper.getTextElement(locators);
    }

}