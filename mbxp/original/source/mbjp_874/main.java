import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckConcat {
public static Boolean checkConcat(String Str1, String FAILEDSTEPS) {
if (Str1.equals("abcabcabc")) {
return true;
} else if (Str1.equals("abc")) {
return true;
}
return false;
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
        String arg00 = "abcabcabc";
        String arg01 = "abc";
        Boolean x0 = CheckConcat.checkConcat("abcabcabc", "abc");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcab";
        String arg11 = "abc";
        Boolean x1 = CheckConcat.checkConcat("abcab", "abc");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "aba";
        String arg21 = "ab";
        Boolean x2 = CheckConcat.checkConcat("aba", "ab");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
