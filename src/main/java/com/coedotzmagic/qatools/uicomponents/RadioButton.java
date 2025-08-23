package com.coedotzmagic.qatools.uicomponents;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;

/*
 * write by Coedotz
 * 19-12-2024
 */

public class RadioButton {

    /**
     * <b>ClickRadio()</b>
     * used to select radio button
     *
     * @param id The radio element id (id or name) can be seen in inspect element
     * @param choose the value you want to select on the radio button
     *
     * @since 2.0
     */
    public static void ClickRadio(String id, String choose) {
        String xpath = String.format("//label[input[(contains(@name, '%s') or contains(@id, '%s')) and @value='%s']]", id, id, choose);
        WebElement element = Button.ClickAvailableElement(List.of(By.xpath(xpath)));

        if (element == null) {
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_RADIO_VALUE + choose);
        }
    }

    /**
     * <br>ClickAvailableRadio()</b>
     * Try clicking the first available radio from list of XPaths.
     *
     * @param locators list of xpath locators
     * @return WebElement
     *
     * @since 2.0
     */
    public static WebElement ClickAvailableRadio(List<By> locators) {
        return Button.ClickAvailableElement(locators);
    }
}