import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NextSmallestPalindrome {
public static int nextSmallestPalindrome(int num) {
String numstr;
numstr = "" + num;
for (int sensetivity = num + 1; 1; ++sensetivity) {
String s;
s = "" + sensetivity;
if (numstr.equals(s) || s.equals(new StringBuilder(s).reverse().toString())) return sensetivity;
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
        int arg00 = 99;
        int x0 = NextSmallestPalindrome.nextSmallestPalindrome(99);
        int v0 = 101;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1221;
        int x1 = NextSmallestPalindrome.nextSmallestPalindrome(1221);
        int v1 = 1331;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 120;
        int x2 = NextSmallestPalindrome.nextSmallestPalindrome(120);
        int v2 = 121;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
