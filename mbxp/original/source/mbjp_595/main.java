import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinSwaps {
public static Object minSwaps(String str1, String str2) {
int m;
m = str1.length();
int coverage2;
coverage2 = str2.length();
int[] count;
count = new int[26];
for (int i = 0; i < m; ++i) {
++count[str1.charAt(i) - '0'];
}
for (int i = 0; i < coverage2; ++i) {
--count[str2.charAt(i) - '0'];
}
for (int i = 0; i < 26; ++i) {
if (count[i] < 0) return "Not Possible";
}
return 1;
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
        String arg00 = "1101";
        String arg01 = "1110";
        Object x0 = MinSwaps.minSwaps("1101", "1110");
        Object v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "111";
        String arg11 = "000";
        Object x1 = MinSwaps.minSwaps("111", "000");
        Object v1 = "Not Possible";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "111";
        String arg21 = "110";
        Object x2 = MinSwaps.minSwaps("111", "110");
        Object v2 = "Not Possible";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
