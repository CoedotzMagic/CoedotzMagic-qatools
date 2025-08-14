package com.coedotzmagic.qatools.util;

import java.util.List;
import org.openqa.selenium.By;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;

/*
 * write by Coedotz
 * 31-01-2025
 */

public class VerifyValueHelper {
    protected static boolean resultVerify;

    /**
     * <b>VerifyTitlePage()</b>
     * used to verify page title
     *
     * @param expect expected value/text results
     *
     * @since 1.1
     */
    public static void VerifyTitlePage(String expect) {
        String actual = GetValueHelper.getTitlePage();
        if (expect != null && !expect.equalsIgnoreCase("") && !actual.equalsIgnoreCase(expect)) {
            resultVerify = false;
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.FAILED_TO_VERIFY + expect + ", Current value/text is: " +  actual);
        } else {
            resultVerify = true;
            new TellMeWhy("i", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.VERIFY_OK + expect + ", Current value/text is: " +  actual);
        }
    }

    /**
     * <b>VerifyValueElement()</b>
     * used to verify the value of an element
     *
     * @param xpath navigation xpath to the component section
     * @param expect expected value/text results
     *
     * @since 1.1
     */
    public static void VerifyValueElement(String xpath, String expect) {
        String currentValue = ElementHelper.getValueElement(List.of(By.xpath(xpath)));
        if (currentValue == null) {
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
            return;
        }

        resultVerify = currentValue.equalsIgnoreCase(expect);
        String status = resultVerify ? "i" : "e";
        String message = (resultVerify ? TellMeWhy.VERIFY_OK : TellMeWhy.FAILED_TO_VERIFY)
                + expect + " Current value/text is: " + currentValue;

        new TellMeWhy(status, TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), message);
    }

    /**
     * <b>VerifyTextElement()</b>
     * used to verify text on elements
     *
     * @param xpath navigation xpath to the component section
     * @param expect expected value/text results
     *
     * @since 1.1
     */
    public static void VerifyTextElement(String xpath, String expect) {
        String currentText = ElementHelper.getTextElement(List.of(By.xpath(xpath)));
        if (currentText == null) {
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.NOT_FOUND_ELEMENT);
            return;
        }

        resultVerify = currentText.equalsIgnoreCase(expect);
        String status = resultVerify ? "i" : "e";
        String message = (resultVerify ? TellMeWhy.VERIFY_OK : TellMeWhy.FAILED_TO_VERIFY)
                + expect + " Current value/text is: " + currentText;

        new TellMeWhy(status, TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), message);
    }

    /**
     * <b>VerifyMatchTextorValue()</b>
     * used to verify match text or value between input and expect
     *
     * @param input input text for check
     * @param expect expected value/text results
     *
     * @since 1.4.0
     */
    public static void VerifyMatchTextorValue(String input, String expect) {
        resultVerify = input.equalsIgnoreCase(expect);

        String status = resultVerify ? "v" : "e";
        String message = (resultVerify ? TellMeWhy.VERIFY_OK : TellMeWhy.FAILED_TO_VERIFY)
                + expect + ", Current value is: " + input;

        new TellMeWhy(status, TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), message);
    }


    /**
     * <b>GetResultVerify()</b>
     * used to get result verify (true/false)
     *
     * @return boolean, if true (verify success), if false (verify failed)
     * @since 1.4.0
     */
    public static boolean GetResultVerify() {
        return resultVerify;
    }
}