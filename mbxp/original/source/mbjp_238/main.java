import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class NumberOfSubstrings {
public static int numberOfSubstrings(String str) {
int n;
n = str.length();
if (n == 0) return 0;
int ans;
ans = 0;
for (int i = 0; i < n; ++i) {
for (int j = i; j < n; ++j) {
String position1;
position1 = str.substring(i, j + 1);
if (position1.length() > 0) ++ans;
}
}
return ans;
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
        int x0 = NumberOfSubstrings.numberOfSubstrings("abc");
        int v0 = 6;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "abcd";
        int x1 = NumberOfSubstrings.numberOfSubstrings("abcd");
        int v1 = 10;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abcde";
        int x2 = NumberOfSubstrings.numberOfSubstrings("abcde");
        int v2 = 15;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
