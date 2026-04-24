import java.io.*;
import java.lang.*;
import java.util.*;
import java.math.*;
class CheckLast {
public static String checkLast(List<Integer> arr, int n, int p) {
int[] c;
c = new int[n];
for (int i = 0; i < n; ++i) {
c[i] = arr.get(i) % p;
}
int imageViewer;
imageViewer = 0;
for (int i = 0; i < n; ++i) {
if (c[i] % p != 0) {
imageViewer += c[i] % p;
if (imageViewer <= n) {
return "EVEN";
} else {
return "ODD";
}
}
}
return "ODD";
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
        List<Integer> arg00 = Arrays.asList(5, 7, 10);
        int arg01 = 3;
        int arg02 = 1;
        String x0 = CheckLast.checkLast(Arrays.asList(5, 7, 10), 3, 1);
        String v0 = "ODD";
        if (!(compare(x0, v0))) {
            throw new java.lang.Exception("Exception -- test case 0 did not pass. x0 = " + x0);
        }

        List<Integer> arg10 = Arrays.asList(2, 3);
        int arg11 = 2;
        int arg12 = 3;
        String x1 = CheckLast.checkLast(Arrays.asList(2, 3), 2, 3);
        String v1 = "EVEN";
        if (!(compare(x1, v1))) {
            throw new java.lang.Exception("Exception -- test case 1 did not pass. x1 = " + x1);
        }

        List<Integer> arg20 = Arrays.asList(1, 2, 3);
        int arg21 = 3;
        int arg22 = 1;
        String x2 = CheckLast.checkLast(Arrays.asList(1, 2, 3), 3, 1);
        String v2 = "ODD";
        if (!(compare(x2, v2))) {
            throw new java.lang.Exception("Exception -- test case 2 did not pass. x2 = " + x2);
        }


}
}
