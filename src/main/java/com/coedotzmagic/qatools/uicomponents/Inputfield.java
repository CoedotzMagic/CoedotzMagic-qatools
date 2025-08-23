package com.coedotzmagic.qatools.uicomponents;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;
import com.coedotzmagic.qatools.util.ElementHelper;
import com.coedotzmagic.qatools.util.GetValueHelper;

/*
 * write by Coedotz
 * 19-12-2024
 */

public class Inputfield {

    /**
     * <b>findInputElement()</b>
     * used to perform find input element based tag and id
     *
     * @param tag type input
     * @param id id element input
     *
     * @return String xpath
     *
     * @since 2.0
     */
    private static WebElement findInputElement(String tag, String id) {
        String xpath = "//" + tag + "[contains(@id, '" + id + "') or contains(@name, '" + id + "') or contains(@class, '" + id + "')]";
        return ElementHelper.checkElementsAvailable(List.of(By.xpath(xpath)));
    }

    /**
     * <b>handleInput()</b>
     * used to perform handle doing input
     *
     * @param tag type input
     * @param id id element input
     * @param text value input
     * @param clearBeforeInput if true, when doing input will clear before input, if false, not doing clear before input
     *
     * @since 2.0
     */
    private static void handleInput(String tag, String id, String text, boolean clearBeforeInput) {
        WebElement element = findInputElement(tag, id);
        if (element == null) {
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
            return;
        }
        if (clearBeforeInput) element.clear();
        if (text != null && !text.isBlank()) element.sendKeys(text);
    }


    /**
     * <b>InputTextField()</b>
     * used to perform regular text input
     *
     * @param id id element input
     * @param text value input
     *
     * @since 2.0
     */
    public static void InputTextField(String id, String text) {
        handleInput("input", id, text, true);
    }

    /**
     * <b>InputPasswordField()</b>
     * used to input text password
     *
     * @param id id element input
     * @param text value input
     *
     * @since 2.0
     */
    public static void InputPasswordField(String id, String text) {
        InputTextField(id, text);
    }

    /**
     * <b>InputTextAreaField()</b>
     * used to input textarea
     *
     * @param id id element input
     * @param text value input
     *
     * @since 2.0
     */
    public static void InputTextAreaField(String id, String text) {
        handleInput("textarea", id, text, true);
    }

    /**
     * <b>AddNewLineTextArea()</b>
     * used to blank textarea with new line
     *
     * @param id id element input
     *
     * @since 2.0
     */
    public static void AddNewLineTextArea(String id) {
        WebElement element = findInputElement("textarea", id);
        if (element == null) {
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
            return;
        }
        element.sendKeys(Keys.ENTER);
    }

    /**
     * <b>ClearInputfield()</b>
     * used to delete input in the input field
     *
     * @param id id element input
     *
     * @since 2.0
     */
    public static void ClearInputfield (String id) {
        handleInput("input", id, null, true);
    }

    /**
     * <b>ClearInputTextAreaField()</b>
     * used to delete input in the input text area field
     *
     * @param id id element input
     *
     * @since 2.0
     */
    public static void ClearInputTextAreaField (String id) {
        handleInput("textarea", id, null, true);
    }

    /**
     * <b>getValueInputField()</b>
     * used to get the value input field
     *
     * @param idElement id element input
     * @return String value text input field
     *
     * @since 2.0
     */
    public static String getValueInputField(String idElement) {
        return GetValueHelper.getValueInputField(idElement);
    }

    /**
     * <b>getValueTextArea()</b>
     * used to get the value text area
     *
     * @param idElement id element input
     * @return String value text area
     *
     * @since 2.0
     */
    public static String getValueTextArea(String idElement) {
        return GetValueHelper.getValueTextArea(idElement);
    }

    /**
     * <b>InputAvailableElement()</b>
     * Try input the first available element from list of XPaths.
     *
     * @param locators list of xpath locators
     * @param text value input
     * @return WebElement
     *
     * @since 2.0
     */
    public static WebElement InputAvailableElement(List<By> locators, String text) {
        return ElementHelper.inputElementsAvailable(locators, text);
    }
}