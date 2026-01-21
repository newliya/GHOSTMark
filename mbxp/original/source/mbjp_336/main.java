import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckMonthnum {
public static Boolean checkMonthnum(String Monthname1) {
String[] Month;
Month = Monthname1.split(" ");
boolean IsAfter30;
IsAfter30 = false;
for (String Decel : Month) {
if (Decel.equals("February")) {
IsAfter30 = true;
} else if (Decel.equals("January")) {
IsAfter30 = false;
}
}
return IsAfter30;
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
        String arg00 = "February";
        Boolean x0 = CheckMonthnum.checkMonthnum("February");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "January";
        Boolean x1 = CheckMonthnum.checkMonthnum("January");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "March";
        Boolean x2 = CheckMonthnum.checkMonthnum("March");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
