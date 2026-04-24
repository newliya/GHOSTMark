import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountSubstringWithEqualEnds {
public static int countSubstringWithEqualEnds(String s) {
int count;
count = 0;
for (int i = 0; i < s.length(); ++i) {
for (int j = i + 1; j <= s.length(); ++j) {
String secondary2;
secondary2 = s.substring(i, j);
if (s.endsWith(secondary2)) {
++count;
}
}
}
return count;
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
        String arg00 = "aba";
        int x0 = CountSubstringWithEqualEnds.countSubstringWithEqualEnds("aba");
        int v0 = 4;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcab";
        int x1 = CountSubstringWithEqualEnds.countSubstringWithEqualEnds("abcab");
        int v1 = 7;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abc";
        int x2 = CountSubstringWithEqualEnds.countSubstringWithEqualEnds("abc");
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
