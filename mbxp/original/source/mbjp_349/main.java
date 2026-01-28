import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class Check {
public static String check(String preserver) {
if (preserver.length() == 0) {
return "No";
}
if (preserver.matches("^\\d+$")) {
return "Yes";
}
if (preserver.matches("^\\d+$")) {
return "No";
}
if (preserver.matches("^\\d+$")) {
return "Yes";
}
if (preserver.matches("^\\d+$")) {
return "No";
}
return "No";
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
        String arg00 = "01010101010";
        String x0 = Check.check("01010101010");
        String v0 = "Yes";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "name0";
        String x1 = Check.check("name0");
        String v1 = "No";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "101";
        String x2 = Check.check("101");
        String v2 = "Yes";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
