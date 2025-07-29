package com.coedotzmagic.qatools.util;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.coedotzmagic.qatools.failurehandling.FailureHandlingHelper;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;

/*
 * write by Coedotz
 * 19-02-2024
 */

public class TextUtil {
    private static WebElement element;

    /**
     * <b>extractTextFromList()</b>
     * used to extract text from list data
     * means for example, there is a service id Coedotz_123456789_MAGIC
     * well it will do a search by matching the data in the list, whether in targetText
     * there is a word that matches the one in the list, if there is, it will be output, so later in the list there is
     * data "MAGIC" well later the output will be "MAGIC" because in the target text there is the word "MAGIC"
     *
     * @param targetText the text to search for
     * @param listToSearch the reference data from the list that matches targetText
     * @return returns the value in the form of a string of extracted text.
     *
     * @since 1.0
     */
    public static String extractTextFromList(String targetText, List<String> listToSearch) {
        for (String textIWant : listToSearch) {
            if (targetText.toLowerCase().contains(textIWant.toLowerCase())) {
                return textIWant;
            }
            if (textIWant.toLowerCase().contains(targetText.toLowerCase())) {
                return textIWant;
            }
        }

        return null;
    }

    /**
     * <b>extractText()</b>
     * used to perform text extraction based on the text we want
     * for example, the text "COEDOTZ ITA 12 SOFT 4 SKYYLUVIE and we want the word COEDOTZ only, the output will be "COEDOTZ"
     *
     * @param targetText the text to search for
     * @param textIWant the desired text that matches targetText
     * @return returns the value in the form of a string of extracted text.
     *
     * @since 1.0
     */
    public static String extractText(String targetText, String textIWant) {
        String pattern = "(?i)" + textIWant;
        Pattern compiledPattern = Pattern.compile(pattern);
        Matcher matcher = compiledPattern.matcher(targetText);
        if (matcher.find()) {
            return matcher.group(0);
        } else {
            return null;
        }
    }

    /**
     * <b>copyToClipboard()</b>
     * used to copy text to browser external clipboard
     * usually used to handle CTRL+F on chrome or dialog chooser
     *
     * @since 1.0
     */
    public static void copyToClipboard(String text) {
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(text), null);
    }

    /**
     * <b>getClipboardContent()</b>
     * used to perform copying and retrieving text from browser external clipboard
     *
     * @return gets the copied text or the text that has been copied to the clipboard
     *
     * @since 1.1
     */
    public static String getClipboardContent() {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            Transferable contents = clipboard.getContents(null);

            if (contents != null && contents.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                return (String) contents.getTransferData(DataFlavor.stringFlavor);
            }
        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.UNABLE_TO + "GetClipboardContent: " + e.getMessage());
        }
        return null;
    }

    /**
     * <b>InputTextField()</b>
     * used to perform regular text input
     *
     * @param id The input element's ID (id, name, or class) can be seen in the inspect element.
     * @param text The text to be entered.
     *
     * @since 1.1
     */
    public static void InputTextField(String id, String text) {
        WebDriver driver = DriverHelper.GetWebDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(FailureHandlingHelper.GetTimeoutWait()));
        try {
            assert driver != null;
            element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@id, '" + id + "') or contains(@name, '" + id + "') or contains(@class, '" + id + "')]")));
            ElementHelper.currentElement = element;
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
        }
    }

    /**
     * <b>ClearInputfield()</b>
     * used to delete input in the input field
     *
     * @param id the id of the input element (id, name or class) can be seen in inspect element
     *
     * @since 1.2
     */
    public static void ClearInputfield (String id) {
        WebDriver driver = DriverHelper.GetWebDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(FailureHandlingHelper.GetTimeoutWait()));
        try {
            element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@id, '" + id + "') or contains(@name, '" + id + "') or contains(@class, '" + id + "')]")));
            ElementHelper.currentElement = element;
            element.clear();
        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
        }
    }

    /**
     * <b>CapitalizedString()</b>
     * used to make text capitalized
     *
     * @return text capitalized, like coedotz = Coedotz
     *
     * @since 1.4.0
     */
    public static String CapitalizedString(String value) {
        try {
            return value.substring(0, 1).toUpperCase() + value.substring(1);
        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            return "capitalized string: " + TellMeWhy.INVALID_VALUE;
        }
    }

    /**
     * <b>CamelCaseString()</b>
     * used to make text camel case
     *
     * @return text capitalized, like coedotz magic = Coedotz Magic
     *
     * @since 1.4.0
     */
    public static String CamelCaseString(String value) {
        try {
            String[] words = value.split(" ");
            StringBuilder result = new StringBuilder();

            for (String word : words) {
                if (!word.isEmpty()) {
                    result.append(Character.toUpperCase(word.charAt(0)));
                    result.append(word.substring(1).toLowerCase());
                }
                result.append(" ");
            }

            return result.toString().trim();
        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            return "camelcase string: " + TellMeWhy.INVALID_VALUE;
        }
    }
}