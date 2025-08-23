package com.coedotzmagic.qatools.uicomponents.func;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import com.coedotzmagic.qatools.util.ElementHelper;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;

/*
 * write by Coedotz
 * 28-01-2025
 */

public class DropdownFunction {

    /**
     * <b>DoingDropdown()</b>
     * used to perform the dropdown process
     *
     * @param type type doing dropdown (label/value/index)
     * @param idName The id of the element in the dropdown (id, name or class) can be seen in inspect element
     * @param value the value/data you want to select in the dropdown
     *
     * @since 2.0
     */
    protected static void DoingDropdown(String type, String idName, String value) {
        String xpath = String.format("//select[contains(@id,'%s') or contains(@name,'%s') or contains(@class,'%s')]",
                idName, idName, idName);
        ProcessDropdown(type, xpath, value);
    }

    /**
     * <b>CustomPathDropdown()</b>
     * used to perform the dropdown process with the custom xpath method
     *
     * @param type type doing dropdown (label/value/index)
     * @param xpath navigation to the component section
     * @param value the value/data you want to select in the dropdown
     *
     * @since 2.0
     */
    protected static void CustomPathDropdown(String type, String xpath, String value) {
        ProcessDropdown(type, xpath, value);
    }

    /**
     * <b>ProcessDropdown()</b>
     * used to determine what to do the dropdown based on (label, value or index)
     *
     * @param type type doing dropdown (label/value/index)
     * @param xpath navigation to the component section
     * @param value the value/data you want to select in the dropdown
     *
     * @since 2.0
     */
    private static void ProcessDropdown(String type, String xpath, String value) {
        WebElement dropdownElement = ElementHelper.checkElementsAvailable(List.of(By.xpath(xpath)));

        if (dropdownElement == null) {
            new TellMeWhy("w", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()),
                    TellMeWhy.NOT_FOUND_DROPDOWN_VALUE + value);
            return;
        }

        Select select = new Select(dropdownElement);
        switch (type.toLowerCase()) {
            case "label":
                select.selectByVisibleText(value);
                break;
            case "value":
                select.selectByValue(value);
                break;
            case "index":
                select.selectByIndex(Integer.parseInt(value));
                break;
            default:
                throw new IllegalArgumentException("Unsupported dropdown type: " + type);
        }
    }
}