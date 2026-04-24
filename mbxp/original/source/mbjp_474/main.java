import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReplaceChar {
public static String replaceChar(String str1, String buffer, String newch) {
return str1.replace(buffer, newch);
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
        String arg00 = "polygon";
        String arg01 = "y";
        String arg02 = "l";
        String x0 = ReplaceChar.replaceChar("polygon", "y", "l");
        String v0 = "pollgon";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "character";
        String arg11 = "c";
        String arg12 = "a";
        String x1 = ReplaceChar.replaceChar("character", "c", "a");
        String v1 = "aharaater";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "python";
        String arg21 = "l";
        String arg22 = "a";
        String x2 = ReplaceChar.replaceChar("python", "l", "a");
        String v2 = "python";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
