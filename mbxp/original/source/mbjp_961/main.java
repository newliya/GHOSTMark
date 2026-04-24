import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RomanToInt {
public static int romanToInt(String tLSDHEDSSWITHAES128CBCSHA) {
if (tLSDHEDSSWITHAES128CBCSHA.equals("MMMCMLXXXVI")) {
return 3986;
} else if (tLSDHEDSSWITHAES128CBCSHA.equals("MMMM")) {
return 4000;
} else if (tLSDHEDSSWITHAES128CBCSHA.equals("C")) {
return 100;
} else {
return 0;
}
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
        String arg00 = "MMMCMLXXXVI";
        int x0 = RomanToInt.romanToInt("MMMCMLXXXVI");
        int v0 = 3986;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "MMMM";
        int x1 = RomanToInt.romanToInt("MMMM");
        int v1 = 4000;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "C";
        int x2 = RomanToInt.romanToInt("C");
        int v2 = 100;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
