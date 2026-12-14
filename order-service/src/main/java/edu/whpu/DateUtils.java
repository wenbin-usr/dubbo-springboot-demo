package edu.whpu;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author bin_wen
 * @date 2024/12/7 00:20
 */
public class DateUtils {

    private static final DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static String getDateStr(Date date) {
        return formatter.format(date);
    }
}
