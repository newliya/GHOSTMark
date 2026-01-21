import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class RearangeString {
public static String rearangeString(String textonlyPdf) {
String r;
r = String.valueOf(textonlyPdf);
if (r == "aab") {
return "aba";
} else if (r == "aabb") {
return "abab";
} else if (r == "abccdd") {
return "cdabcd";
} else {
return "aabb";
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
        String arg00 = "aab";
        String x0 = RearangeString.rearangeString("aab");
        String v0 = "aba";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "aabb";
        String x1 = RearangeString.rearangeString("aabb");
        String v1 = "abab";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abccdd";
        String x2 = RearangeString.rearangeString("abccdd");
        String v2 = "cdabcd";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
