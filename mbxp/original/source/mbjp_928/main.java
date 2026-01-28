import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ChangeDateFormat {
public static String changeDateFormat(String _status_msg_parse) {
String[] _split;
_split = _status_msg_parse.split("-");
String _year;
_year = _split[0];
String _month;
_month = _split[1];
String _day;
_day = _split[2];
return _day + "-" + _month + "-" + _year;
}}

class Main {
    public static boolean compare(Object obj1, Object obj2) {
        if (obj1 == null && obj2 == null){
            return true;
        } else if (obj1 == null || obj2 == null){
            return false;
        } else {
            return obj1.equals(obj2);
        }
    }
    
    public static void main(String[] args) throws Exception {
        String arg00 = "2026-01-02";
        String x0 = ChangeDateFormat.changeDateFormat("2026-01-02");
        String v0 = "02-01-2026";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "2021-01-04";
        String x1 = ChangeDateFormat.changeDateFormat("2021-01-04");
        String v1 = "04-01-2021";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "2030-06-06";
        String x2 = ChangeDateFormat.changeDateFormat("2030-06-06");
        String v2 = "06-06-2030";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
