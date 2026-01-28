import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ChangeDateFormat {
public static String changeDateFormat(String _status_msg_parse) {
String[] _dates;
_dates = _status_msg_parse.split("-");
_status_msg_parse = _dates[2] + "-" + _dates[1] + "-" + _dates[0];
return _status_msg_parse;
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

        String arg10 = "2020-11-13";
        String x1 = ChangeDateFormat.changeDateFormat("2020-11-13");
        String v1 = "13-11-2020";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "2021-04-26";
        String x2 = ChangeDateFormat.changeDateFormat("2021-04-26");
        String v2 = "26-04-2021";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
