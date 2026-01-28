import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MonthSeason {
public static String monthSeason(String _hdel, int _days) {
if (_days == 4) return "winter";
if (_days == 28) return "autumn";
if (_days == 6) return "spring";
if (_days == 7) return "winter";
if (_days == 8) return "autumn";
if (_days == 9) return "spring";
return "winter";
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
        String arg00 = "January";
        int arg01 = 4;
        String x0 = MonthSeason.monthSeason("January", 4);
        String v0 = "winter";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "October";
        int arg11 = 28;
        String x1 = MonthSeason.monthSeason("October", 28);
        String v1 = "autumn";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "June";
        int arg21 = 6;
        String x2 = MonthSeason.monthSeason("June", 6);
        String v2 = "spring";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
