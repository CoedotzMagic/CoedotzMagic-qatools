package com.coedotzmagic.qatools.uicomponents;

import com.coedotzmagic.qatools.uicomponents.func.ButtonFunction;

/*
 * write by Coedotz
 * 22-12-2024
 */

public class Alert extends ButtonFunction {

    /**
     * <b>Positive()</b>
     * used to click alert yes
     *
     * @since 2.0
     */
    public static void Positive() {
        HandlingConfirmAlert(true);
    }

    /**
     * <b>Negative()</b>
     * used to click alert no
     *
     * @since 2.0
     */
    public static void Negative() {
        HandlingConfirmAlert(false);
    }

}
