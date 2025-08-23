package com.coedotzmagic.qatools.uicomponents.func;

import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.coedotzmagic.qatools.util.DriverHelper;
import com.coedotzmagic.qatools.util.ElementHelper;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;

/*
 * write by Coedotz
 * 30-01-2025
 */

public class ButtonFunction {

    /**
     * <b>DoClick</b>
     * Clicks a button based on given ID and label, optionally handles confirmation alert.
     *
     * @param id          Class/id/text identifier
     * @param label       Button label to match
     * @param acceptAlert Accept or dismiss alert (if present)
     *
     * @since 2.0
     */
    protected static void DoClick(String id, String label, boolean acceptAlert) {
        WebElement clicked;
        if (label != null && !label.trim().isEmpty()) {
            clicked = ElementHelper.clickElementsAvailable(Arrays.asList(
                    By.xpath("//div[contains(@class, '" + id + "')]//span[text()='" + label + "']"),
                    By.xpath("//button[contains(@class, '" + id + "') and contains(text(), '" + label + "')]"),
                    By.xpath("//input[contains(@class, '" + id + "') and contains(@value, '" + label + "')]")
            ));
        } else {
            clicked = ElementHelper.clickElementsAvailable(Arrays.asList(
                    By.xpath("//input[contains(@id, '" + id + "') or contains(@name, '" + id + "') or contains(@class, '" + id + "') or contains(@value, '" + id + "')]"),
                    By.xpath("//button[contains(@id, '" + id + "') or contains(@name, '" + id + "') or contains(@class, '" + id + "') or contains(@value, '" + id + "')]")
            ));
        }

        if (clicked == null) {
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT + "code: clicked=false");
            return;
        }

        HandlingConfirmAlert(acceptAlert);
    }

    /**
     * <b>CustomXpathClick</b>
     * Clicks any element using custom XPath.
     *
     * @param xpath XPath of the element
     * @param useYourException if true, this method not use exception, if false, this method will use default exception
     *
     * @since 2.0
     */
    protected static void CustomXpathClick(String xpath, boolean useYourException) {
        WebElement clickCustom = ElementHelper.clickElementsAvailable(List.of(By.xpath(xpath)));
        if (clickCustom == null) {
            if (!useYourException) {
                new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
            }
        }
    }

    /**
     * <b>HandlingConfirmAlert</b>
     * Handles JavaScript confirm alerts (if any) after clicking.
     *
     * @param acceptAlert true to accept, false to dismiss
     *
     * @since 2.0
     */
    protected static void HandlingConfirmAlert(boolean acceptAlert) {
        try {
            if (acceptAlert) {
                DriverHelper.GetDriverWait().until(ExpectedConditions.alertIsPresent()).accept();
            } else {
                DriverHelper.GetDriverWait().until(ExpectedConditions.alertIsPresent()).dismiss();
            }
        } catch (Exception e) {
            TellMeWhy.getPrintMsgErrActive(e);
            //coedotzwuzzhere
        }
    }
}