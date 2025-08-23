package com.coedotzmagic.qatools.uicomponents;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.coedotzmagic.qatools.uicomponents.func.ButtonFunction;
import com.coedotzmagic.qatools.util.ElementHelper;

/*
 * write by Coedotz
 * 22-12-2024
 */

public class Button extends ButtonFunction {

    /**
     * <b>Click()</b>
     * used click button
     *
     * @param id The element id on the button (id, name, class or value) can be seen in inspect element
     * @param label text label on button
     *
     * @since 2.0
     */
    public static void Click(String id, String label) {
        DoClick(id, label, false);
    }

    /**
     * <b>Click()</b>
     * used click button
     *
     * @param id The element id on the button (id, name, class or value) can be seen in inspect element
     *
     * @since 2.0
     */
    public static void Click(String id) {
        DoClick(id, null, false);
    }

    /**
     * <b>ClickWithAlert()</b>
     * used click button with confirmation Alert
     *
     * @param id The element id on the button (id, name, class or value) can be seen in inspect element
     * @param label text label on button
     * @param acceptAlert if true then ok/yes, if false then cancel/dismiss
     *
     * @since 2.0
     */
    public static void ClickWithAlert(String id, String label, boolean acceptAlert) {
        DoClick(id, label, acceptAlert);
    }

    /**
     * <b>ClickWithAlert()</b>
     * used click button with confirmation Alert
     *
     * @param id The element id on the button (id, name, class or value) can be seen in inspect element
     * @param acceptAlert if true then ok/yes, if false then cancel/dismiss
     *
     * @since 2.0
     */
    public static void ClickWithAlert(String id, boolean acceptAlert) {
        DoClick(id, null, acceptAlert);
    }

    /**
     * <b>ClickUsingCustomXpath()</b>
     * used to click buttons with custom xpath
     *
     * @param xpath navigation xpath to the component section
     *
     * @since 2.0
     */
    public static void ClickUsingCustomXpath(String xpath) {
        CustomXpathClick(xpath, false);
    }

    /**
     * <b>ClickUsingCustomXpath()</b>
     * used to click buttons with custom xpath
     *
     * @param xpath navigation xpath to the component section
     * @param useYourException if true, if error using custom xpath will catch own your code, if false, exception will using default custom xpath
     *
     * @since 2.0
     */
    public static void ClickUsingCustomXpath(String xpath, boolean useYourException) {
        CustomXpathClick(xpath, useYourException);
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
    public static WebElement ClickAvailableElement(List<By> locators) {
        return ElementHelper.clickElementsAvailable(locators);
    }

}