import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class FindRotations {
public static int findRotations(String unrecovered) {
int[] arr;
arr = new int[26];
for (int i = 0; i < unrecovered.length(); ++i) {
++arr[unrecovered.charAt(i) - 'a'];
}
for (int i = 0; i < arr.length; ++i) {
if (arr[i] == 0) {
return i;
}
}
return -1;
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
        String arg00 = "aaaa";
        int x0 = FindRotations.findRotations("aaaa");
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        String arg10 = "ab";
        int x1 = FindRotations.findRotations("ab");
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        String arg20 = "abc";
        int x2 = FindRotations.findRotations("abc");
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
