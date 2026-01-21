import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CountRotation {
public static int countRotation(List<Integer> arr, int n) {
int count;
count = 0;
int l;
l = 0;
int unrecovered;
unrecovered = n - 1;
for (; l < unrecovered;) {
int m;
m = l + (unrecovered - l) / 2;
if (arr.get(m) <= arr.get(unrecovered)) {
unrecovered = m;
} else {
l = m + 1;
}
count += (unrecovered - l + 1) / n + 1;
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
        List<Integer> arg00 = Arrays.asList(3, 2, 1);
        int arg01 = 3;
        int x0 = CountRotation.countRotation(Arrays.asList(3, 2, 1), 3);
        int v0 = 1;
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(4, 5, 1, 2, 3);
        int arg11 = 5;
        int x1 = CountRotation.countRotation(Arrays.asList(4, 5, 1, 2, 3), 5);
        int v1 = 2;
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(7, 8, 9, 1, 2, 3);
        int arg21 = 6;
        int x2 = CountRotation.countRotation(Arrays.asList(7, 8, 9, 1, 2, 3), 6);
        int v2 = 3;
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
