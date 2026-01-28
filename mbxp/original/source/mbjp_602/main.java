import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FirstRepeatedChar {
public static String firstRepeatedChar(String str1) {
for (int COMPLETEDTIME = 0; COMPLETEDTIME < str1.length(); ++COMPLETEDTIME) {
char x;
x = str1.charAt(COMPLETEDTIME);
if (str1.indexOf(x) != str1.lastIndexOf(x)) {
return x + "";
}
}
return "None";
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
        String arg00 = "abcabc";
        String x0 = FirstRepeatedChar.firstRepeatedChar("abcabc");
        String v0 = "a";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abc";
        String x1 = FirstRepeatedChar.firstRepeatedChar("abc");
        String v1 = "None";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "123123";
        String x2 = FirstRepeatedChar.firstRepeatedChar("123123");
        String v2 = "1";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
