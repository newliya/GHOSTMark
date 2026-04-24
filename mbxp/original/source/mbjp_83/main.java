import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class GetChar {
public static String getChar(String strr) {
if (strr == null || strr.length() == 0) {
return "";
}
int sum;
sum = 0;
for (int i = 0; i < strr.length(); ++i) {
sum += (strr.charAt(i) - 'a' + 1);
}
String i64;
i64 = "";
for (; sum > 0;) {
i64 += (char) ((sum - 1) % 26 + 'a');
sum /= 26;
}
return i64;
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
        String arg00 = "abc";
        String x0 = GetChar.getChar("abc");
        String v0 = "f";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "gfg";
        String x1 = GetChar.getChar("gfg");
        String v1 = "t";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ab";
        String x2 = GetChar.getChar("ab");
        String v2 = "c";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
