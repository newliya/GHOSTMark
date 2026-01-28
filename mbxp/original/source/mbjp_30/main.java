import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountSubstringWithEqualEnds {
public static int countSubstringWithEqualEnds(String s) {
int[] sQLRecoverableUnitImpl;
sQLRecoverableUnitImpl = new int[s.length()];
int total;
total = 0;
for (int i = 0; i < s.length(); ++i) {
++sQLRecoverableUnitImpl[s.charAt(i) - 'a'];
}
for (int i = 0; i < s.length(); ++i) {
int left;
left = 0;
int right;
right = sQLRecoverableUnitImpl[s.charAt(i) - 'a'];
for (; left <= right;) {
total += sQLRecoverableUnitImpl[s.charAt(i) - 'a'];
--sQLRecoverableUnitImpl[s.charAt(i) - 'a'];
++left;
}
}
return total;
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
        int x0 = CountSubstringWithEqualEnds.countSubstringWithEqualEnds("abc");
        int v0 = 3;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcda";
        int x1 = CountSubstringWithEqualEnds.countSubstringWithEqualEnds("abcda");
        int v1 = 6;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "ab";
        int x2 = CountSubstringWithEqualEnds.countSubstringWithEqualEnds("ab");
        int v2 = 2;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
