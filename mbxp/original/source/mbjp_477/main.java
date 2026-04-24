import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsLower {
public static String isLower(String digits) {
return digits.toLowerCase();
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
        String arg00 = "InValid";
        String x0 = IsLower.isLower("InValid");
        String v0 = "invalid";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "TruE";
        String x1 = IsLower.isLower("TruE");
        String v1 = "true";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "SenTenCE";
        String x2 = IsLower.isLower("SenTenCE");
        String v2 = "sentence";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
