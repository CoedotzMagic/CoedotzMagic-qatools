package com.coedotzmagic.qatools.uicomponents;

import com.coedotzmagic.qatools.failurehandling.TellMeWhy;
import com.coedotzmagic.qatools.util.DriverHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/*
 * write by Coedotz
 * 19-12-2024
 */

public class Checkbox {

    /**
     * <b>ClickCheckbox</b>
     * Clicks a checkbox (selects it).
     *
     * @param value Checkbox value to match
     *
     * @since 2.0
     */
    public static void ClickCheckbox(String value) {
        handleCheckbox(value, true);
    }

    /**
     * <b>ClickUnCheckbox</b>
     * Clicks a checkbox only if it's selected (deselect).
     *
     * @param value Checkbox value to match
     *
     * @since 2.0
     */
    public static void ClickUnCheckbox(String value) {
        handleCheckbox(value, false);
    }

    /**
     * <br>ClickAvailableCheckbox()</b>
     * Try clicking the first available checkbox from list of XPaths.
     *
     * @param locators list of xpath locators
     * @return WebElement
     *
     * @since 2.0
     */
    public static WebElement ClickAvailableCheckbox(List<By> locators) {
        return Button.ClickAvailableElement(locators);
    }

    /**
     * <b>handleCheckbox</b>
     * Shared method to click or unclick checkbox.
     *
     * @param value Checkbox value
     * @param shouldSelect true to select, false to unselect
     *
     * @since 2.0
     */
    private static void handleCheckbox(String value, boolean shouldSelect) {
        try {
            By checkboxLabelLocator = By.xpath("//label[input[@type='checkbox' and @value='" + value + "']]");
            WebElement checkboxLabel = DriverHelper.GetDriverWait().until(ExpectedConditions.elementToBeClickable(checkboxLabelLocator));
            com.coedotzmagic.qatools.util.ElementHelper.currentElement = checkboxLabel;

            WebElement checkboxInput = checkboxLabel.findElement(By.tagName("input"));
            boolean isSelected = checkboxInput.isSelected();

            if ((shouldSelect && !isSelected) || (!shouldSelect && isSelected)) {
                checkboxLabel.click();
            }

        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()),
                    TellMeWhy.NOT_FOUND_CHECKBOX_VALUE + value);
        }
    }
}