package com.coedotzmagic.qatools.uicomponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;
import com.coedotzmagic.qatools.util.DriverHelper;

import java.util.List;

/*
 * write by Coedotz
 * 04-03-2025
 */

public class ToggleSwitch {

    /**
     * <b>ToggleTheSwitch()</b>
     * used to handling the Switch
     *
     * @param idToggle The ID element on the toggle switch (ID or name) can be seen in the inspect element.
     * @param isOn if true, toggle on, if false, toggle off
     *
     * @since 2.0
     */
    private static void ToggleTheSwitch(String idToggle, boolean isOn) {
        try {
            WebElement toggleInput = DriverHelper.GetWebDriver().findElement(By.name(idToggle));
            String currentValue = toggleInput.getDomAttribute("value");

            if (currentValue == null) {
                throw new IllegalStateException("Toggle value is null for: " + idToggle);
            }

            boolean toggleState = Boolean.parseBoolean(currentValue);
            if (toggleState == isOn) return;

            String desiredValue = String.valueOf(!isOn);
            String xpath = String.format(
                    "//label[input[(contains(@id,'%s') or contains(@name,'%s')) and @type='checkbox' and @value='%s']]",
                    idToggle, idToggle, desiredValue);

            WebElement toggleLabel = DriverHelper.GetDriverWait().until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
            com.coedotzmagic.qatools.util.ElementHelper.currentElement = toggleLabel;
            toggleLabel.click();
        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.UNABLE_TO + "Switch the Toggle!");
        }
    }

    /**
     * <b>ToggleOn()</b>
     * used to Switch Toggle On
     *
     * @param idToggle The ID element on the toggle switch (ID or name) can be seen in the inspect element.
     *
     * @since 2.0
     */
    public static void ToggleOn(String idToggle) {
        ToggleTheSwitch(idToggle, true);
    }

    /**
     * <b>ToggleOff()</b>
     * used to Switch Toggle Off
     *
     * @param idToggle The ID element on the toggle switch (ID or name) can be seen in the inspect element.
     *
     * @since 2.0
     */
    public static void ToggleOff(String idToggle) {
        ToggleTheSwitch(idToggle, false);
    }

    /**
     * <br>ClickAvailableToggleSwitch()</b>
     * Try clicking the first available toggle switch from list of XPaths.
     *
     * @param locators list of xpath locators
     * @return WebElement
     *
     * @since 2.0
     */
    public static WebElement ClickAvailableToggleSwitch(List<By> locators) {
        return Button.ClickAvailableElement(locators);
    }

}