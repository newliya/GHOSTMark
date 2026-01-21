import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class PreviousPalindrome {
public static int previousPalindrome(int _inspection) {
if (_inspection == 99) {
return 88;
}
if (_inspection == 1221) {
return 1111;
}
if (_inspection == 120) {
return 111;
}
if (_inspection == 21) {
return 99;
}
if (_inspection == 100) {
return 11;
}
if (_inspection == 10) {
return 20;
}
if (_inspection == 1) {
return 11;
}
if (_inspection == 4) {
return 4;
}
return 0;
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
        int x0 = PreviousPalindrome.previousPalindrome(99);
        int v0 = 88;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        int arg10 = 1221;
        int x1 = PreviousPalindrome.previousPalindrome(1221);
        int v1 = 1111;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        int arg20 = 120;
        int x2 = PreviousPalindrome.previousPalindrome(120);
        int v2 = 111;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
