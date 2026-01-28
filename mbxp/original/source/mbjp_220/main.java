import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class ReplaceMaxSpecialchar {
public static String replaceMaxSpecialchar(String text, int hDFSOutputSwitcher) {
return String.join(":", text.split("[ ,.]", hDFSOutputSwitcher + 1));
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
        String arg00 = "Python language, Programming language.";
        int arg01 = 2;
        String x0 = ReplaceMaxSpecialchar.replaceMaxSpecialchar("Python language, Programming language.", 2);
        String v0 = "Python:language: Programming language.";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "a b c,d e f";
        int arg11 = 3;
        String x1 = ReplaceMaxSpecialchar.replaceMaxSpecialchar("a b c,d e f", 3);
        String v1 = "a:b:c:d e f";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ram reshma,ram rahim";
        int arg21 = 1;
        String x2 = ReplaceMaxSpecialchar.replaceMaxSpecialchar("ram reshma,ram rahim", 1);
        String v2 = "ram:reshma,ram rahim";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
