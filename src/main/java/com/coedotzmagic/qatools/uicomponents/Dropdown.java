package com.coedotzmagic.qatools.uicomponents;

import com.coedotzmagic.qatools.uicomponents.func.DropdownFunction;

/*
 * write by Coedotz
 * 19-12-2024
 */

public class Dropdown extends DropdownFunction {

    /**
     * <b>SelectByLabel()</b>
     * used to select dropdown based on label
     *
     * @param idName The id of the element in the dropdown (id, name or class) can be seen in inspect element
     * @param value the value/data you want to select in the dropdown
     *
     * @since 2.0
     */
    public static void SelectByLabel(String idName, String value) {
        DoingDropdown("label", idName, value);
    }

    /**
     * <b>SelectByValue()</b>
     * used to select dropdown based on value
     *
     * @param idName The id of the element in the dropdown (id, name or class) can be seen in inspect element
     * @param value the value/data you want to select in the dropdown
     *
     * @since 2.0
     */
    public static void SelectByValue(String idName, String value) {
        DoingDropdown("value", idName, value);
    }

    /**
     * <b>SelectByIndex()</b>
     * used to select dropdown based on index
     *
     * @param idName The id of the element in the dropdown (id, name or class) can be seen in inspect element
     * @param value the value/data you want to select in the dropdown
     *
     * @since 2.0
     */
    public static void SelectByIndex(String idName, String value) {
        DoingDropdown("index", idName, value);
    }

    /**
     * <b>CustomSelectByLabel()</b>
     * used to select dropdown based on label whose xpath is customized
     *
     * @param xpath navigation to the component section
     * @param value the value/data you want to select in the dropdown
     *
     * @since 2.0
     */
    public static void CustomSelectByLabel(String xpath, String value) {
        CustomPathDropdown("label", xpath, value);
    }

    /**
     * <b>CustomSelectByValue()</b>
     * used to select a dropdown based on a value whose xpath is customized
     *
     * @param xpath navigation to the component section
     * @param value the value/data you want to select in the dropdown
     *
     * @since 2.0
     */
    public static void CustomSelectByValue(String xpath, String value) {
        CustomPathDropdown("value", xpath, value);
    }

    /**
     * <b>CustomSelectByIndex()</b>
     * used to select dropdown based on index whose xpath is customized
     *
     * @param xpath navigation to the component section
     * @param value the value/data you want to select in the dropdown
     *
     * @since 2.0
     */
    public static void CustomSelectByIndex(String xpath, String value) {
        CustomPathDropdown("index", xpath, value);
    }
}