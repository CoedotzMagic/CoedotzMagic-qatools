package com.coedotzmagic.qatools.util;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;

/*
 * write by Coedotz
 * 22-01-2025
 */

public class ElementHelper {
    public static WebElement currentElement;

    /**
     * <b>getIdElement()</b>
     * used to get the element attributes id, name and class
     *
     * @param type type element (id, name or class)
     * @param xpathElement navigation xpath to the component section
     *
     * @return element in string
     *
     * @since 1.1
     * @deprecated
     */
    public static String getElement(String type, String xpathElement) {
        try {
            WebElement bodyElement = DriverHelper.GetDriverWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpathElement)));

            String dynamicId = (type.equalsIgnoreCase("id")) ? bodyElement.getDomAttribute("id") :
                    (type.equalsIgnoreCase("class")) ? bodyElement.getDomAttribute("class") :
                            (type.equalsIgnoreCase("name")) ? bodyElement.getDomAttribute("name") : null;
            currentElement = bodyElement;
            assert dynamicId != null;
            if (!dynamicId.equalsIgnoreCase("")) {
                return dynamicId;
            } else {
                new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
                return "";
            }
        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
            return "";
        }
    }

    /**
     * <b>getIdElement()</b>
     * used to get the id attribute element
     *
     * @param xpathElement navigation xpath to the component section
     *
     * @return id element in string
     *
     * @since 1.1
     * @deprecated
     */
    public static String getIdElement(String xpathElement) {
        return getElement("id", xpathElement);
    }

    /**
     * <b>getClassElement()</b>
     * used to get the class attribute element
     *
     * @param xpathElement navigation xpath to the component section
     *
     * @return class element in string
     *
     * @since 1.1
     * @deprecated
     */
    public static String getClassElement(String xpathElement) {
        return getElement("class", xpathElement);
    }

    /**
     * <b>getNameElement()</b>
     * used to get the name attribute element
     *
     * @param xpathElement navigation xpath to the component section
     *
     * @return name element in string
     *
     * @since 1.1
     * @deprecated
     */
    public static String getNameElement(String xpathElement) {
        return getElement("name", xpathElement);
    }

    /**
     * <b>getCurrentXpathElement()</b>
     * used to get current xpath element
     *
     * @return current xpath in string
     *
     * @since 1.3
     */
    public static String getCurrentXpathElement() {
        if (currentElement != null) {
            String elementString = currentElement.toString();

            String regex = "xpath:\\s*(/[^\\]]+\\[[^\\]]+\\]?[^\\]]*)";
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(elementString);

            if (matcher.find()) {
                return matcher.group(1);
            } else {
                return "not found current xpath element.";
            }
        }
        return "not found current xpath element.";
    }

    /**
     * <br>clickElementsAvailable()</b>
     * Try clicking the first available element from list of XPaths.
     *
     * @param locators list of xpath locators
     * @return WebElement
     *
     * @since 2.0
     */
    public static WebElement clickElementsAvailable(List<By> locators) {
        return PerformElementsAvailable(locators, true, false, false, "");
    }

    /**
     * <br>inputElementsAvailable()</b>
     * Try input the first available element from list of XPaths.
     *
     * @param locators list of xpath locators
     * @param value value input
     * @return WebElement
     *
     * @since 2.0
     */
    public static WebElement inputElementsAvailable(List<By> locators, String value) {
        return PerformElementsAvailable(locators, false, true, true, value);
    }

    /**
     * <br>checkElementsAvailable()</b>
     * Try checking the first available element from list of XPaths.
     *
     * @param locators list of xpath locators
     * @return WebElement
     *
     * @since 2.0
     */
    public static WebElement checkElementsAvailable(List<By> locators) {
        return PerformElementsAvailable(locators, false, false, true, "");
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
        return getTextValueElementsAvailable(true, locators);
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
        return getTextValueElementsAvailable(false, locators);
    }

    /**
     * <b>getIdElement()</b>
     * used to get the id attribute element
     *
     * @param locators navigation xpath to the component section
     * @return id element in string
     *
     * @since 2.0
     */
    public static String getIdElement(List<By> locators) {
        return getElementsAvailable("id", locators);
    }

    /**
     * <b>getClassElement()</b>
     * used to get the class attribute element
     *
     * @param locators navigation xpath to the component section
     * @return class element in string
     *
     * @since 2.0
     */
    public static String getClassElement(List<By> locators) {
        return getElementsAvailable("class", locators);
    }

    /**
     * <b>getNameElement()</b>
     * used to get the name attribute element
     *
     * @param locators navigation xpath to the component section
     * @return name element in string
     *
     * @since 2.0
     */
    public static String getNameElement(List<By> locators) {
        return getElementsAvailable("name", locators);
    }

    /**
     * <br>getTextValueElementsAvailable()</b>
     * Try get text or value the first available element from list of XPaths.
     *
     * @param isGetValue if true, get value by getDomAttribute of false, get value by getText()
     * @param locators list of xpath locators
     * @return WebElement
     *
     * @since 2.0
     */
    private static String getTextValueElementsAvailable(boolean isGetValue, List<By> locators) {
        WebElement el = checkElementsAvailable(locators);
        return (el == null) ? null : (isGetValue ? el.getDomProperty("value") : el.getText());
    }

    /**
     * <br>getElementsAvailable()</b>
     * Try get elements the first available element from list of XPaths.
     *
     * @param type type of output element by attribute (id, class or name)
     * @param locators list of xpath locators
     * @return WebElement
     *
     * @since 2.0
     */
    private static String getElementsAvailable(String type, List<By> locators) {
        WebElement getEl = checkElementsAvailable(locators);
        return (type.equalsIgnoreCase("id")) ? getEl.getDomAttribute("id") :
                (type.equalsIgnoreCase("class")) ? getEl.getDomAttribute("class") :
                        (type.equalsIgnoreCase("name")) ? getEl.getDomAttribute("name") : null;
    }

    /**
     * <br>PerformElementsAvailable()</b>
     * Try to perform (input/clicked) the first available element from list of XPaths.
     *
     * @param locators list of xpath locators
     * @param isClicked if true, doing clicked, if false, not doing anything
     * @param isInput if true, doing input, if false, not doing anything
     * @param isOnlyCheckedElement if true only check element & dont doing anything (only input), if false doing anything (click)
     * @param value value input
     * @return WebElement
     *
     * @since 2.0
     */
    private static WebElement PerformElementsAvailable(List<By> locators, boolean isClicked, boolean isInput, boolean isOnlyCheckedElement, String value) {
        for (By locator : locators) {
            try {
                WebElement el = DriverHelper.GetDriverWait().until(isOnlyCheckedElement
                        ? ExpectedConditions.visibilityOfElementLocated(locator)
                        : ExpectedConditions.elementToBeClickable(locator));
                com.coedotzmagic.qatools.util.ElementHelper.currentElement = el;
                if (isClicked) el.click();
                if (isInput) el.clear();
                if (isInput && value != null) el.sendKeys(value);
                return el;
            } catch (Exception e) {
                TellMeWhy.getPrintMsgErrActive(e);
            }
        }
        return null;
    }

}