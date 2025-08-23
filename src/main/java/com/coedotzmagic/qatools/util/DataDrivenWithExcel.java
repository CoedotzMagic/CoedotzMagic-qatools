package com.coedotzmagic.qatools.util;

import java.util.List;
import java.util.Map;
import com.coedotzmagic.drivebydataxcel.DriveByDataXCel;
import com.coedotzmagic.qatools.failurehandling.TellMeWhy;

/*
 * write by Coedotz
 * 19-02-2024
 */

public class DataDrivenWithExcel {

    /**
     * <b>readTestDataFromExcel</b>
     * used to read data and contents from Excel files
     *
     * @param filePath file path directory target excel
     * @param sheetName sheet name in excel
     * @return returns a value in the form of a list containing each data from the selected Excel file column.
     *
     * @since 1.1
     */
    public static List<Map<String, String>> readTestDataFromExcel(String filePath, String sheetName) {
        List<Map<String, String>> data = DriveByDataXCel.readTestDataFromExcel(filePath, sheetName);
        if (data == null) {
            new TellMeWhy("e", TellMeWhy.getTraceInfo(Thread.currentThread().getStackTrace()), TellMeWhy.FAILED_READ_EXCEL);
            return null;
        }

        return data;
    }

}