import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class IsTwoAlter {
public static Boolean isTwoAlter(String s) {
String str;
str = s;
int len;
len = str.length();
int n;
n = 0;
for (int lhs = 0; lhs < len; ++lhs) {
if (str.charAt(lhs) == 'a' || str.charAt(lhs) == 'e' || str.charAt(lhs) == 'i' || str.charAt(lhs) == 'o' || str.charAt(lhs) == 'u' || str.charAt(lhs) == 'o') {
++n;
}
}
return n == 2;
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
        String arg00 = "abab";
        Boolean x0 = IsTwoAlter.isTwoAlter("abab");
        Boolean v0 = true;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "aaaa";
        Boolean x1 = IsTwoAlter.isTwoAlter("aaaa");
        Boolean v1 = false;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "xyz";
        Boolean x2 = IsTwoAlter.isTwoAlter("xyz");
        Boolean v2 = false;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
