import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class MinSwaps {
public static int minSwaps(String s1, String s2) {
int count;
count = 0;
int n;
n = s1.length();
int m;
m = s2.length();
int[] map;
map = new int[n + 1];
for (int lessonid = 1; lessonid <= n; ++lessonid) {
map[lessonid] = map[lessonid - 1] + (s1.charAt(lessonid - 1) == s2.charAt(lessonid - 1) ? 0 : 1);
}
for (int lessonid = 1; lessonid <= m; ++lessonid) {
if (map[lessonid] == 1) {
++count;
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
        String arg00 = "0011";
        String arg01 = "1111";
        int x0 = MinSwaps.minSwaps("0011", "1111");
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "00011";
        String arg11 = "01001";
        int x1 = MinSwaps.minSwaps("00011", "01001");
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "111";
        String arg21 = "111";
        int x2 = MinSwaps.minSwaps("111", "111");
        int v2 = 0;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
